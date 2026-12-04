# tarfind

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 1.110.370 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 179.335 | 58.258 | 16,15 % | 16,15 % |
| `sw` | Store | 143.360 | 57 | 12,91 % | 29,06 % |
| `sub` | Integer | 76.615 | 73.604 | 6,90 % | 35,96 % |
| `lui` | Integer | 72.722 | 36.485 | 6,55 % | 42,51 % |
| `srai` | Integer | 72.382 | 36.190 | 6,52 % | 49,03 % |
| `mul` | Integer | 72.380 | 0 | 6,52 % | 55,55 % |
| `srli` | Integer | 72.380 | 36.190 | 6,52 % | 62,07 % |
| `bne` | Sprung | 52.876 | 0 | 4,76 % | 66,83 % |
| `sb` | Store | 44.510 | 0 | 4,01 % | 70,84 % |
| `add` | Integer | 42.823 | 41.036 | 3,86 % | 74,69 % |
| `ret` | Sprung | 39.214 | 39.214 | 3,53 % | 78,23 % |
| `slli` | Integer | 38.684 | 37.460 | 3,48 % | 81,71 % |
| `jal` | Sprung | 37.989 | 37.989 | 3,42 % | 85,13 % |
| `lw` | Load | 36.534 | 194 | 3,29 % | 88,42 % |
| `mulh` | Integer | 36.190 | 0 | 3,26 % | 91,68 % |
| `lbu` | Load | 20.959 | 0 | 1,89 % | 93,57 % |
| `mv` | Integer | 17.211 | 17.211 | 1,55 % | 95,12 % |
| `bnez` | Sprung | 16.923 | 16.875 | 1,52 % | 96,64 % |
| `beqz` | Sprung | 10.777 | 9.128 | 0,97 % | 97,61 % |
| `andi` | Integer | 6.678 | 1.646 | 0,60 % | 98,21 % |
| `li` | Integer | 5.148 | 3.495 | 0,46 % | 98,68 % |
| `bltu` | Sprung | 3.369 | 0 | 0,30 % | 98,98 % |
| `auipc` | Integer | 3.343 | 0 | 0,30 % | 99,28 % |
| `jalr` | Sprung | 3.342 | 4 | 0,30 % | 99,58 % |
| `bgeu` | Sprung | 2.915 | 0 | 0,26 % | 99,85 % |
| `j` | Sprung | 1.699 | 1.699 | 0,15 % | 100,00 % |
| `seqz` | Integer | 4 | 0 | 0,00 % | 100,00 % |
| `beq` | Sprung | 3 | 0 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 695.897 | 62,67 % |
| Store | 187.870 | 16,92 % |
| Sprung | 169.110 | 15,23 % |
| Load | 57.493 | 5,18 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `benchmark_body` | 508.050 | 45,76 % |
| `rand_beebs` | 434.280 | 39,11 % |
| `memset` | 166.552 | 15,00 % |

## 3. Hot Blocks (8 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `rand_beebs` | `0x102fc`–`0x10320` | 12 | 36.190 | 39,11 % | 39,11 % | 9 / 12 |
| 2 | `benchmark_body` | `0x10212`–`0x1022e` | 10 | 36.190 | 32,59 % | 71,70 % | 8 / 10 |
| 3 | `memset` | `0x10460`–`0x104b8` | 23 | 3.366 | 6,97 % | 78,68 % | 0 / 23 |
| 4 | `benchmark_body` | `0x10270`–`0x10278` | 4 | 10.244 | 3,69 % | 82,37 % | 2 / 4 |
| 5 | `benchmark_body` | `0x10210`–`0x10210` | 1 | 36.190 | 3,26 % | 85,63 % | 0 / 1 |
| 6 | `memset` | `0x104bc`–`0x104d4` | 7 | 3.367 | 2,12 % | 87,75 % | 0 / 7 |
| 7 | `benchmark_body` | `0x1025a`–`0x10262` | 4 | 4.700 | 1,69 % | 89,44 % | 2 / 4 |
| 8 | `benchmark_body` | `0x1026a`–`0x1026e` | 2 | 5.779 | 1,04 % | 90,48 % | 0 / 2 |

### Block 1: `rand_beebs` (39,11 %)

36.190 Ausführungen × 12 Befehle = 434.280. Quelle: beebsc.c:45–47

```asm
 102fc:  lw       a0,-2032(gp) # 11870 <seed>      # Load
 10300:  lui      a5,0x41c65                       # Integer
 10304:  addi     a5,a5,-403 # 41c64e6d <__BSS_END__+0x41c50fe9> # Integer
 10308:  mul      a0,a0,a5                         # Integer
 1030c:  lui      a5,0x3                           # Integer
 1030e:  addi     a5,a5,57 # 3039 <exit-0xd07b>    # Integer
 10312:  add      a0,a0,a5                         # Integer
 10314:  slli     a0,a0,0x1                        # Integer
 10316:  srli     a5,a0,0x1                        # Integer
 1031a:  sw       a5,-2032(gp) # 11870 <seed>      # Store
 1031e:  srli     a0,a0,0x11                       # Integer
 10320:  ret                                       # Sprung
```

### Block 2: `benchmark_body` (32,59 %)

36.190 Ausführungen × 10 Befehle = 361.900. Quelle: tarfind.c:83–84

```asm
 10212:  mulh     a5,a0,s1                         # Integer
 10216:  srai     a3,a0,0x1f                       # Integer
 1021a:  addi     s8,s8,1                          # Integer
 1021c:  srai     a5,a5,0x3                        # Integer
 1021e:  sub      a5,a5,a3                         # Integer
 10220:  mul      a5,a5,s2                         # Integer
 10224:  sub      a0,a0,a5                         # Integer
 10226:  addi     a0,a0,65                         # Integer
 1022a:  sb       a0,-1(s8)                        # Store
 1022e:  bne      s8,s0,10210 <benchmark_body+0x7c> # Sprung
```

### Block 3: `memset` (6,97 %)

3.366 Ausführungen × 23 Befehle = 77.418. Quelle: keine Debug-Information

```asm
 10460:  sw       a1,4(a3)                         # Store
 10464:  sw       a1,8(a3)                         # Store
 10468:  sw       a1,12(a3)                        # Store
 1046c:  sw       a1,16(a3)                        # Store
 10470:  sw       a1,20(a3)                        # Store
 10474:  sw       a1,24(a3)                        # Store
 10478:  sw       a1,28(a3)                        # Store
 1047c:  sw       a1,32(a3)                        # Store
 10480:  sw       a1,36(a3)                        # Store
 10484:  sw       a1,40(a3)                        # Store
 10488:  sw       a1,44(a3)                        # Store
 1048c:  sw       a1,48(a3)                        # Store
 10490:  sw       a1,52(a3)                        # Store
 10494:  sw       a1,56(a3)                        # Store
 10498:  sw       a1,60(a3)                        # Store
 1049c:  sw       a1,64(a3)                        # Store
 104a0:  sw       a1,68(a3)                        # Store
 104a4:  sw       a1,72(a3)                        # Store
 104a8:  sw       a1,76(a3)                        # Store
 104ac:  sw       a1,80(a3)                        # Store
 104b0:  sw       a1,84(a3)                        # Store
 104b4:  sw       a1,88(a3)                        # Store
 104b8:  sw       a1,92(a3)                        # Store
```

### Block 4: `benchmark_body` (3,69 %)

10.244 Ausführungen × 4 Befehle = 40.976. Quelle: tarfind.c:102

```asm
 10270:  lbu      a2,0(a5)                         # Load
 10274:  addi     a3,a3,1                          # Integer
 10276:  addi     a5,a5,1                          # Integer
 10278:  bnez     a2,10266 <benchmark_body+0xd2>   # Sprung
```

### Block 5: `benchmark_body` (3,26 %)

36.190 Ausführungen × 1 Befehle = 36.190. Quelle: tarfind.c:84

```asm
 10210:  jal      102fc <rand_beebs>               # Sprung
```

### Block 6: `memset` (2,12 %)

3.367 Ausführungen × 7 Befehle = 23.569. Quelle: keine Debug-Information

```asm
 104bc:  sw       a1,96(a3)                        # Store
 104c0:  sw       a1,100(a3)                       # Store
 104c4:  sw       a1,104(a3)                       # Store
 104c8:  sw       a1,108(a3)                       # Store
 104cc:  sw       a1,112(a3)                       # Store
 104d0:  sw       a1,116(a3)                       # Store
 104d4:  sw       a1,120(a3)                       # Store
```

### Block 7: `benchmark_body` (1,69 %)

4.700 Ausführungen × 4 Befehle = 18.800. Quelle: tarfind.c:102

```asm
 1025a:  lbu      a4,0(a1)                         # Load
 1025e:  mv       a3,a1                            # Integer
 10260:  mv       a5,a0                            # Integer
 10262:  bnez     a4,10270 <benchmark_body+0xdc>   # Sprung
```

### Block 8: `benchmark_body` (1,04 %)

5.779 Ausführungen × 2 Befehle = 11.558. Quelle: tarfind.c:102

```asm
 1026a:  lbu      a4,0(a3)                         # Load
 1026e:  beqz     a4,102c2 <benchmark_body+0x12e>  # Sprung
```
