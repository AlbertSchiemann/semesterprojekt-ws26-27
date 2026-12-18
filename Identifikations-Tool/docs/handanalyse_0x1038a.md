# Handanalyse: Block `0x1038a`–`0x103ba` (`aha-mont64`)

Gebraucht werden nur `profile/gcc1610/ergebnisse/aha-mont64/programm.objdump` und `pc_histogramm.csv`.

## Schritt 1: Block ansehen
```bash
sed -n '/^ *1038a:/,/^ *103ba:/p' profile/gcc1610/ergebnisse/aha-mont64/programm.objdump
```
17 Befehle, 30.272-mal ausgeführt. Schreibweise: `srli a3,a1,0x1f` = "a3 = a1 >> 31".
Links steht immer das **Ziel**, rechts die **Quellen**. `0x1f` ist hexadezimal für 31.

## Schritt 2: je Befehl notieren, woher seine Werte kommen
Von oben nach unten. Für jedes gelesene Register: Welcher Befehl **darüber** hat es zuletzt
geschrieben? Keiner → Wert kommt von außen (**Ein**).

| # | Befehl | in C | liest von |
|---|---|---|---|
| 1 | `srli a3,a1,31` | a3 = a1 >> 31 | a1 Ein |
| 2 | `srai a6,a5,31` | a6 = (int)a5 >> 31 | a5 Ein |
| 3 | `slli a4,a5,1` | a4 = a5 << 1 | a5 Ein |
| 4 | `slli a1,a1,1` | a1 = a1 << 1 | a1 Ein |
| 5 | `srli a5,a2,31` | a5 = a2 >> 31 | a2 Ein |
| 6 | `add a4,a4,a3` | a4 = a4 + a3 | #3, #1 |
| 7 | `or a1,a1,a5` | a1 = a1 \| a5 | #4, #5 |
| 8 | `slli a3,a2,1` | a3 = a2 << 1 | a2 Ein |
| 9 | `srli a5,a0,31` | a5 = a0 >> 31 | a0 Ein |
| 10 | `add a3,a3,a5` | a3 = a3 + a5 | #8, #9 |
| 11 | `or a7,a6,a4` | a7 = a6 \| a4 | #2, #6 |
| 12 | `mv a5,a4` | a5 = a4 | #6 |
| 13 | `addi t1,t1,1` | t1++ (Zähler) | t1 Ein |
| 14 | `slli a0,a0,1` | a0 = a0 << 1 | a0 Ein |
| 15 | `or a6,a6,a1` | a6 = a6 \| a1 | #2, #7 |
| 16 | `mv a2,a3` | a2 = a3 | #10 |
| 17 | `bltu a7,s0,…` | wenn a7 < s0: springen | #11, s0 Ein |

## Schritt 3: Graph zeichnen
Jeder Pfeil heißt "das Ergebnis wird dort gelesen". `(a1)` in Klammern ist ein Wert von außen.
Zur Übersicht ist der Graph in drei Teile gezeichnet. A und B treffen sich nur in `#15`.

### Teil A: obere Hälfte von x (`a4`) und das Vorzeichen (`a6`)

```
      (a5)                    (a1)                              (a5)
        │                       │                                 │
        ▼                       ▼                                 ▼
 #3  slli a4,a5,1        #1  srli a3,a1,31                 #2  srai a6,a5,31
        │                       │                                 │
        └───────────┬───────────┘                                 │
                    ▼                                             │
            #6  add a4,a4,a3                                      │
               │          │                                       │
               │          └───────────┐               ┌───────────┤
               │                      │               │           │
               ▼                      ▼               ▼           ▼
       #12 mv a5,a4                  #11 or a7,a6,a4          #15 or a6,a6,a1
                                              │             (a1 kommt aus Teil B)
                                              ▼
                                      #17 bltu a7,s0
```

### Teil B: untere Hälfte von x (`a1`)

```
   (a1)                  (a2)
     │                     │
     ▼                     ▼
 #4  slli a1,a1,1      #5  srli a5,a2,31
     │                     │
     └──────────┬──────────┘
                ▼
        #7  or a1,a1,a5
                │
                ▼
        #15 or a6,a6,a1          (zweiter Eingang kommt von #2 aus Teil A)
```

### Teil C: obere Hälfte von y (`a3`)

```
   (a2)                  (a0)
     │                     │
     ▼                     ▼
 #8  slli a3,a2,1      #9  srli a5,a0,31
     │                     │
     └──────────┬──────────┘
                ▼
        #10 add a3,a3,a5
                │
                ▼
        #16 mv a2,a3
```

Ohne Pfeile zu anderen Befehlen im Block: `#13 addi t1,t1,1` (Zähler) und `#14 slli a0,a0,1`.

Das passt zur Schleife in `mont64.c`: `x = (x << 1) | (y >> 63); y = y << 1;`
Die 64-Bit-Werte x und y liegen auf je zwei Registern.

## Schritt 4: ein Muster wählen und prüfen
Muster {#1, #3, #6}:

| Prüfung | Ergebnis |
|---|---|
| Eingänge von außen | a5, a1 → **2** ✓ |
| Ergebnisse | nur #6 (`a4`) wird außerhalb gelesen ✓ |
| Zwischenwert #1 (`a3`) | nur von #6 gelesen; #8 überschreibt `a3` ✓ |
| Zwischenwert #3 (`a4`) | nur von #6 gelesen; #6 überschreibt `a4` ✓ |
| Load, Store, Sprung | keiner ✓ |

Ergebnis: `fsl1 a4,a5,a1` mit `rd = (rs1 << 1) + (rs2 >> 31);`
Die beiden Teile haben keine gemeinsamen 1-Bits, deshalb ist `+` hier dasselbe wie `|`.

### Die Falle: Wo darf der neue Befehl stehen?
Naheliegend wäre die Stelle von #6. Dort hat aber #4 `a1` schon überschrieben und #5 `a5`.
Ersetzt man nur dieses Muster dort, werden `a4` und `a5` falsch.
**Richtig:** `fsl1` muss **vor** #4 und #5 stehen.

## Schritt 5: Gegenbeispiel
{#4, #5, #7, #15} sieht passend aus, hat aber **zwei** Ergebnisse: #15 (`a6`) und #7 (`a1`),
denn `a1` wird nach dem Block noch gebraucht. → verworfen.

## Schritt 6: alle Muster einsetzen
`fsl1` passt dreimal: {#1,#3,#6}, {#4,#5,#7}, {#8,#9,#10}.

```
srai a6,a5,31          # 2
fsl1 a4,a5,a1          # ersetzt 1, 3, 6
fsl1 a1,a1,a2          # ersetzt 4, 5, 7
fsl1 a3,a2,a0          # ersetzt 8, 9, 10
or   a7,a6,a4          # 11
mv   a5,a4             # 12
addi t1,t1,1           # 13
slli a0,a0,1           # 14
or   a6,a6,a1          # 15
mv   a2,a3             # 16
bltu a7,s0,...         # 17
```
17 → 11 Befehle.

## Schritt 7: Gewinn
- Je Ausführung gespart: 3 Muster × 2 = 6 Befehle.
- Nur dieser Block: 6 × 30.272 = 181.632.
- Speedup = 4.989.818 / (4.989.818 − 181.632) = **1,038** (Annahme: 1 Takt je Befehl).
- Im ganzen Programm kommt `fsl1` 18-mal vor: 544.896 Ausführungen × 2 = 1.089.792 → **1,279**.

## Nachtrag: wählbare Konstante
Spiegelbildlich gibt es `(rs2 >> 1) + (rs1 << 31)`. Beides ist derselbe Befehl mit einer Zahl `k`:
`rd = (rs1 << k) | (rs2 >> (32 - k));` mit k = 1 oder 31.
Gewinn dann 1.185.338 Befehle → Speedup **1,312**. Die Zahlen oben gelten für festes k = 1.

## Mit dem Tool vergleichen
```bash
./identifikation.py graph aha-mont64 0x1038a     # Schritte 2 und 3
./identifikation.py kandidaten aha-mont64        # Schritte 4 bis 7
less profile/gcc1610/ergebnisse/aha-mont64/liste.csv
```
