# xgboost

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 7.013.504 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `add` | Integer | 2.916.446 | 1.245.901 | 41,58 % | 41,58 % |
| `lbu` | Load | 1.670.811 | 0 | 23,82 % | 65,41 % |
| `slli` | Integer | 366.823 | 257 | 5,23 % | 70,64 % |
| `bltu` | Sprung | 366.574 | 0 | 5,23 % | 75,86 % |
| `srai` | Integer | 366.566 | 366.564 | 5,23 % | 81,09 % |
| `addi` | Integer | 219.958 | 210.462 | 3,14 % | 84,23 % |
| `bltz` | Sprung | 206.357 | 0 | 2,94 % | 87,17 % |
| `j` | Sprung | 204.551 | 204.551 | 2,92 % | 90,08 % |
| `bgez` | Sprung | 160.208 | 0 | 2,28 % | 92,37 % |
| `beq` | Sprung | 104.963 | 0 | 1,50 % | 93,87 % |
| `lhu` | Load | 104.960 | 0 | 1,50 % | 95,36 % |
| `andi` | Integer | 104.708 | 1 | 1,49 % | 96,85 % |
| `mv` | Integer | 103.958 | 103.958 | 1,48 % | 98,34 % |
| `sh` | Store | 102.400 | 0 | 1,46 % | 99,80 % |
| `sw` | Store | 2.790 | 2.601 | 0,04 % | 99,84 % |
| `bgeu` | Sprung | 2.561 | 0 | 0,04 % | 99,87 % |
| `bne` | Sprung | 2.309 | 0 | 0,03 % | 99,91 % |
| `lw` | Load | 2.100 | 2.091 | 0,03 % | 99,94 % |
| `li` | Integer | 1.817 | 1.554 | 0,03 % | 99,96 % |
| `lui` | Integer | 1.546 | 1.546 | 0,02 % | 99,98 % |
| `ret` | Sprung | 272 | 272 | 0,00 % | 99,99 % |
| `jal` | Sprung | 269 | 269 | 0,00 % | 99,99 % |
| `sub` | Integer | 261 | 258 | 0,00 % | 100,00 % |
| `seqz` | Integer | 257 | 0 | 0,00 % | 100,00 % |
| `beqz` | Sprung | 16 | 14 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `bnez` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |
| `not` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `srli` | Integer | 1 | 1 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 4.082.350 | 58,21 % |
| Load | 1.777.871 | 25,35 % |
| Sprung | 1.048.092 | 14,94 % |
| Store | 105.191 | 1,50 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `predict` | 7.009.166 | 99,94 % |

## 3. Hot Blocks (14 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `predict` | `0x10272`–`0x10284` | 6 | 206.356 | 17,65 % | 17,65 % | 5 / 6 |
| 2 | `predict` | `0x10296`–`0x1029c` | 3 | 366.564 | 15,68 % | 33,33 % | 2 / 3 |
| 3 | `predict` | `0x102a4`–`0x102b6` | 6 | 160.208 | 13,71 % | 47,04 % | 5 / 6 |
| 4 | `predict` | `0x102ca`–`0x102d8` | 7 | 102.400 | 10,22 % | 57,26 % | 5 / 7 |
| 5 | `predict` | `0x10288`–`0x1028c` | 2 | 264.165 | 7,53 % | 64,79 % | 0 / 2 |
| 6 | `predict` | `0x102dc`–`0x102ec` | 5 | 99.840 | 7,12 % | 71,91 % | 2 / 5 |
| 7 | `predict` | `0x102ba`–`0x102c2` | 4 | 102.400 | 5,84 % | 77,75 % | 3 / 4 |
| 8 | `predict` | `0x10292`–`0x10292` | 1 | 366.565 | 5,23 % | 82,98 % | 0 / 1 |
| 9 | `predict` | `0x10290`–`0x10290` | 1 | 366.564 | 5,23 % | 88,20 % | 1 / 1 |
| 10 | `predict` | `0x1026e`–`0x1026e` | 1 | 206.358 | 2,94 % | 91,15 % | 0 / 1 |
| 11 | `predict` | `0x1026a`–`0x1026c` | 2 | 102.400 | 2,92 % | 94,07 % | 1 / 2 |
| 12 | `predict` | `0x102a0`–`0x102a0` | 1 | 160.209 | 2,28 % | 96,35 % | 0 / 1 |
| 13 | `predict` | `0x10266`–`0x10266` | 1 | 102.402 | 1,46 % | 97,81 % | 0 / 1 |
| 14 | `predict` | `0x102c6`–`0x102c6` | 1 | 102.402 | 1,46 % | 99,27 % | 0 / 1 |

### Block 1: `predict` (17,65 %)

206.356 Ausführungen × 6 Befehle = 1.238.136. Quelle: xgboost.c:40–42

```asm
 10272:  slli     a4,a3,0x18                       # Integer
 10276:  add      a5,a1,a3                         # Integer
 1027a:  srai     a4,a4,0x18                       # Integer
 1027c:  add      s3,a7,a5                         # Integer
 10280:  add      a2,a6,a5                         # Integer
 10284:  bltz     a4,102ba <predict+0xa6>          # Sprung
```

### Block 2: `predict` (15,68 %)

366.564 Ausführungen × 3 Befehle = 1.099.692. Quelle: xgboost.c:43–46

```asm
 10296:  add      a2,t3,a5                         # Integer
 1029a:  add      a5,a5,t1                         # Integer
 1029c:  bltu     a4,a3,1026e <predict+0x5a>       # Sprung
```

### Block 3: `predict` (13,71 %)

160.208 Ausführungen × 6 Befehle = 961.248. Quelle: xgboost.c:40–42

```asm
 102a4:  slli     a4,a3,0x18                       # Integer
 102a8:  add      a5,a1,a3                         # Integer
 102ac:  srai     a4,a4,0x18                       # Integer
 102ae:  add      s3,a7,a5                         # Integer
 102b2:  add      a2,a6,a5                         # Integer
 102b6:  bgez     a4,10288 <predict+0x74>          # Sprung
```

### Block 4: `predict` (10,22 %)

102.400 Ausführungen × 7 Befehle = 716.800. Quelle: xgboost.c:30–55

```asm
 102ca:  addi     t4,t4,1                          # Integer
 102cc:  addi     t5,t5,1                          # Integer
 102ce:  add      a5,a5,a4                         # Integer
 102d0:  sh       a5,0(t0)                         # Store
 102d4:  add      t4,t4,t6                         # Integer
 102d6:  add      a1,a1,t6                         # Integer
 102d8:  beq      t2,t5,102ee <predict+0xda>       # Sprung
```

### Block 5: `predict` (7,53 %)

264.165 Ausführungen × 2 Befehle = 528.330. Quelle: xgboost.c:41–42

```asm
 10288:  lbu      a4,0(s3)                         # Load
 1028c:  lbu      a3,0(a2)                         # Load
```

### Block 6: `predict` (7,12 %)

99.840 Ausführungen × 5 Befehle = 499.200. Quelle: xgboost.c:41–42

```asm
 102dc:  add      a4,a1,a7                         # Integer
 102e0:  add      a5,a1,a6                         # Integer
 102e4:  lbu      a4,0(a4)                         # Load
 102e8:  lbu      a3,0(a5)                         # Load
 102ec:  j        10266 <predict+0x52>             # Sprung
```

### Block 7: `predict` (5,84 %)

102.400 Ausführungen × 4 Befehle = 409.600. Quelle: xgboost.c:50–51

```asm
 102ba:  andi     a3,a3,127                        # Integer
 102be:  add      a3,a3,t4                         # Integer
 102c0:  add      a3,a3,s0                         # Integer
 102c2:  lhu      a5,0(t0)                         # Load
```

### Block 8: `predict` (5,23 %)

366.565 Ausführungen × 1 Befehle = 366.565. Quelle: xgboost.c:43

```asm
 10292:  lbu      a4,0(a4)                         # Load
```

### Block 9: `predict` (5,23 %)

366.564 Ausführungen × 1 Befehle = 366.564. Quelle: xgboost.c:43

```asm
 10290:  add      a4,a4,a0                         # Integer
```

### Block 10: `predict` (2,94 %)

206.358 Ausführungen × 1 Befehle = 206.358. Quelle: xgboost.c:44

```asm
 1026e:  lbu      a3,0(a5)                         # Load
```

### Block 11: `predict` (2,92 %)

102.400 Ausführungen × 2 Befehle = 204.800. Quelle: xgboost.c:40

```asm
 1026a:  mv       a5,a1                            # Integer
 1026c:  j        10290 <predict+0x7c>             # Sprung
```

### Block 12: `predict` (2,28 %)

160.209 Ausführungen × 1 Befehle = 160.209. Quelle: xgboost.c:46

```asm
 102a0:  lbu      a3,0(a2)                         # Load
```

### Block 13: `predict` (1,46 %)

102.402 Ausführungen × 1 Befehle = 102.402. Quelle: xgboost.c:31

```asm
 10266:  lbu      t6,0(t5)                         # Load
```

### Block 14: `predict` (1,46 %)

102.402 Ausführungen × 1 Befehle = 102.402. Quelle: xgboost.c:51

```asm
 102c6:  lbu      a4,0(a3)                         # Load
```
