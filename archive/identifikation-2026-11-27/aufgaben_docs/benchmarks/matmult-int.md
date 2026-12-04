# matmult-int

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 2.780.994 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 709.015 | 354.310 | 25,50 % | 25,50 % |
| `lw` | Load | 673.262 | 21.152 | 24,21 % | 49,70 % |
| `sw` | Store | 371.445 | 20.350 | 13,36 % | 63,06 % |
| `bne` | Sprung | 346.223 | 0 | 12,45 % | 75,51 % |
| `add` | Integer | 323.206 | 321.605 | 11,62 % | 87,13 % |
| `mul` | Integer | 320.800 | 0 | 11,54 % | 98,67 % |
| `mv` | Integer | 16.216 | 16.213 | 0,58 % | 99,25 % |
| `li` | Integer | 16.148 | 16.101 | 0,58 % | 99,83 % |
| `slli` | Integer | 1.603 | 801 | 0,06 % | 99,89 % |
| `sub` | Integer | 805 | 2 | 0,03 % | 99,92 % |
| `mulhu` | Integer | 800 | 0 | 0,03 % | 99,95 % |
| `srli` | Integer | 800 | 800 | 0,03 % | 99,98 % |
| `bltu` | Sprung | 471 | 0 | 0,02 % | 99,99 % |
| `ret` | Sprung | 58 | 58 | 0,00 % | 99,99 % |
| `jal` | Sprung | 55 | 55 | 0,00 % | 100,00 % |
| `lui` | Integer | 28 | 26 | 0,00 % | 100,00 % |
| `beqz` | Sprung | 17 | 15 | 0,00 % | 100,00 % |
| `j` | Sprung | 6 | 6 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `bnez` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `andi` | Integer | 4 | 1 | 0,00 % | 100,00 % |
| `beq` | Sprung | 3 | 0 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 2 | 0 | 0,00 % | 100,00 % |
| `seqz` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `lbu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 1.389.437 | 49,96 % |
| Load | 673.263 | 24,21 % |
| Store | 371.446 | 13,36 % |
| Sprung | 346.848 | 12,47 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `Multiply` | 2.676.160 | 96,23 % |
| `benchmark_body.isra.0` | 88.604 | 3,19 % |

## 3. Hot Blocks (5 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `Multiply` | `0x101b8`–`0x101d0` | 8 | 320.000 | 92,05 % | 92,05 % | 4 / 8 |
| 2 | `Multiply` | `0x101ac`–`0x101b6` | 4 | 16.000 | 2,30 % | 94,35 % | 3 / 4 |
| 3 | `Multiply` | `0x101d4`–`0x101da` | 3 | 16.000 | 1,73 % | 96,08 % | 2 / 3 |
| 4 | `benchmark_body.isra.0` | `0x10232`–`0x1024e` | 11 | 4.000 | 1,58 % | 97,66 % | 2 / 11 |
| 5 | `benchmark_body.isra.0` | `0x10258`–`0x10270` | 11 | 4.000 | 1,58 % | 99,25 % | 2 / 11 |

### Block 1: `Multiply` (92,05 %)

320.000 Ausführungen × 8 Befehle = 2.560.000. Quelle: matmult-int.c:153–154

```asm
 101b8:  lw       a4,0(a6)                         # Load
 101bc:  lw       a7,0(a5)                         # Load
 101c0:  addi     a5,a5,80                         # Integer
 101c4:  addi     a6,a6,4                          # Integer
 101c6:  mul      a4,a4,a7                         # Integer
 101ca:  add      a3,a3,a4                         # Integer
 101cc:  sw       a3,0(t3)                         # Store
 101d0:  bne      a5,t1,101b8 <Multiply+0x22>      # Sprung
```

### Block 2: `Multiply` (2,30 %)

16.000 Ausführungen × 4 Befehle = 64.000. Quelle: matmult-int.c:152–153

```asm
 101ac:  sw       zero,0(t3)                       # Store
 101b0:  mv       a6,t4                            # Integer
 101b2:  addi     a5,t1,-1600 # fb4c <exit-0x568>  # Integer
 101b6:  li       a3,0                             # Integer
```

### Block 3: `Multiply` (1,73 %)

16.000 Ausführungen × 3 Befehle = 48.000. Quelle: matmult-int.c:150

```asm
 101d4:  addi     t1,a5,4                          # Integer
 101d8:  addi     t3,t3,4                          # Integer
 101da:  bne      t5,t1,101ac <Multiply+0x16>      # Sprung
```

### Block 4: `benchmark_body.isra.0` (1,58 %)

4.000 Ausführungen × 11 Befehle = 44.000. Quelle: matmult-int.c:100

```asm
 10232:  lw       a7,0(a5)                         # Load
 10236:  lw       a6,4(a5)                         # Load
 1023a:  lw       a2,8(a5)                         # Load
 1023c:  lw       a3,12(a5)                        # Load
 1023e:  sw       a7,0(a4)                         # Store
 10242:  sw       a6,4(a4)                         # Store
 10246:  sw       a2,8(a4)                         # Store
 10248:  sw       a3,12(a4)                        # Store
 1024a:  addi     a5,a5,16                         # Integer
 1024c:  addi     a4,a4,16                         # Integer
 1024e:  bne      a5,s4,10232 <benchmark_body.isra.0+0x4a> # Sprung
```

### Block 5: `benchmark_body.isra.0` (1,58 %)

4.000 Ausführungen × 11 Befehle = 44.000. Quelle: matmult-int.c:102

```asm
 10258:  lw       a6,0(a5)                         # Load
 1025c:  lw       a0,4(a5)                         # Load
 1025e:  lw       a2,8(a5)                         # Load
 10260:  lw       a3,12(a5)                        # Load
 10262:  sw       a6,0(a4)                         # Store
 10266:  sw       a0,4(a4)                         # Store
 10268:  sw       a2,8(a4)                         # Store
 1026a:  sw       a3,12(a4)                        # Store
 1026c:  addi     a5,a5,16                         # Integer
 1026e:  addi     a4,a4,16                         # Integer
 10270:  bne      a5,s8,10258 <benchmark_body.isra.0+0x70> # Sprung
```
