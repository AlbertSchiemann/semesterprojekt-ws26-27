# nsichneu

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 2.244.648 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `lw` | Load | 1.228.139 | 591.879 | 54,71 % | 54,71 % |
| `blt` | Sprung | 273.727 | 0 | 12,19 % | 66,91 % |
| `j` | Sprung | 236.742 | 5 | 10,55 % | 77,46 % |
| `bge` | Sprung | 192.348 | 0 | 8,57 % | 86,02 % |
| `bne` | Sprung | 157.840 | 0 | 7,03 % | 93,06 % |
| `beq` | Sprung | 147.964 | 0 | 6,59 % | 99,65 % |
| `sw` | Store | 3.946 | 43 | 0,18 % | 99,82 % |
| `addi` | Integer | 2.543 | 2.512 | 0,11 % | 99,94 % |
| `li` | Integer | 1.268 | 1.262 | 0,06 % | 99,99 % |
| `ret` | Sprung | 17 | 17 | 0,00 % | 99,99 % |
| `beqz` | Sprung | 16 | 12 | 0,00 % | 100,00 % |
| `add` | Integer | 15 | 8 | 0,00 % | 100,00 % |
| `jal` | Sprung | 14 | 1 | 0,00 % | 100,00 % |
| `bnez` | Sprung | 10 | 9 | 0,00 % | 100,00 % |
| `bltu` | Sprung | 9 | 0 | 0,00 % | 100,00 % |
| `mv` | Integer | 7 | 7 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `slli` | Integer | 6 | 1 | 0,00 % | 100,00 % |
| `lui` | Integer | 6 | 6 | 0,00 % | 100,00 % |
| `sub` | Integer | 5 | 2 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `andi` | Integer | 4 | 1 | 0,00 % | 100,00 % |
| `seqz` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `lbu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Load | 1.228.140 | 54,71 % |
| Sprung | 1.008.695 | 44,94 % |
| Store | 3.947 | 0,18 % |
| Integer | 3.866 | 0,17 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `benchmark_body.isra.0` | 2.244.100 | 99,98 % |

## 3. Hot Blocks (5 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `benchmark_body.isra.0` | `0x101d4`–`0x101e4` | 5 | 1.233 | 0,27 % | 0,27 % | 0 / 5 |
| 2 | `benchmark_body.isra.0` | `0x101f0`–`0x101f8` | 3 | 1.233 | 0,16 % | 0,44 % | 0 / 3 |
| 3 | `benchmark_body.isra.0` | `0x10210`–`0x10218` | 3 | 1.233 | 0,16 % | 0,60 % | 0 / 3 |
| 4 | `benchmark_body.isra.0` | `0x10230`–`0x10238` | 3 | 1.233 | 0,16 % | 0,77 % | 0 / 3 |
| 5 | `benchmark_body.isra.0` | `0x10250`–`0x10258` | 3 | 1.233 | 0,16 % | 0,93 % | 0 / 3 |

### Block 1: `benchmark_body.isra.0` (0,27 %)

1.233 Ausführungen × 5 Befehle = 6.165. Quelle: libnsichneu.c:101–107

```asm
 101d4:  sw       a2,-1756(gp) # 1543c <P1_is_marked> # Store
 101d8:  sw       t6,-1760(gp) # 15438 <P2_is_marked> # Store
 101dc:  sw       zero,-1748(gp) # 15444 <P3_is_marked> # Store
 101e0:  lw       t5,-1756(gp) # 1543c <P1_is_marked> # Load
 101e4:  bge      t1,t5,10200 <benchmark_body.isra.0+0x52> # Sprung
```

### Block 2: `benchmark_body.isra.0` (0,16 %)

1.233 Ausführungen × 3 Befehle = 3.699. Quelle: libnsichneu.c:108–109

```asm
 101f0:  lw       s0,4(t3)                         # Load
 101f4:  lw       t5,8(t3)                         # Load
 101f8:  bne      s0,t5,10200 <benchmark_body.isra.0+0x52> # Sprung
```

### Block 3: `benchmark_body.isra.0` (0,16 %)

1.233 Ausführungen × 3 Befehle = 3.699. Quelle: libnsichneu.c:141–142

```asm
 10210:  lw       s0,8(t3)                         # Load
 10214:  lw       t5,4(t3)                         # Load
 10218:  bne      s0,t5,10220 <benchmark_body.isra.0+0x72> # Sprung
```

### Block 4: `benchmark_body.isra.0` (0,16 %)

1.233 Ausführungen × 3 Befehle = 3.699. Quelle: libnsichneu.c:175–176

```asm
 10230:  lw       s0,0(t3)                         # Load
 10234:  lw       t5,8(t3)                         # Load
 10238:  bne      s0,t5,10240 <benchmark_body.isra.0+0x92> # Sprung
```

### Block 5: `benchmark_body.isra.0` (0,16 %)

1.233 Ausführungen × 3 Befehle = 3.699. Quelle: libnsichneu.c:209–210

```asm
 10250:  lw       s0,8(t3)                         # Load
 10254:  lw       t5,0(t3)                         # Load
 10258:  bne      s0,t5,10260 <benchmark_body.isra.0+0xb2> # Sprung
```
