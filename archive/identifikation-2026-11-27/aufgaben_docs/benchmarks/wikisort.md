# wikisort

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 1.806.153 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `lw` | Load | 502.179 | 192.328 | 27,80 % | 27,80 % |
| `addi` | Integer | 369.981 | 345.310 | 20,48 % | 48,29 % |
| `sw` | Store | 247.978 | 166.233 | 13,73 % | 62,02 % |
| `mv` | Integer | 154.512 | 154.512 | 8,55 % | 70,57 % |
| `ret` | Sprung | 85.821 | 85.821 | 4,75 % | 75,32 % |
| `jalr` | Sprung | 80.045 | 80.044 | 4,43 % | 79,76 % |
| `bnez` | Sprung | 69.950 | 69.049 | 3,87 % | 83,63 % |
| `slt` | Integer | 69.606 | 0 | 3,85 % | 87,48 % |
| `bne` | Sprung | 46.594 | 0 | 2,58 % | 90,06 % |
| `beq` | Sprung | 40.704 | 0 | 2,25 % | 92,32 % |
| `blt` | Sprung | 18.058 | 0 | 1,00 % | 93,32 % |
| `add` | Integer | 17.644 | 14.249 | 0,98 % | 94,29 % |
| `li` | Integer | 15.187 | 2.355 | 0,84 % | 95,13 % |
| `lui` | Integer | 14.471 | 6.044 | 0,80 % | 95,93 % |
| `srli` | Integer | 14.397 | 7.200 | 0,80 % | 96,73 % |
| `sub` | Integer | 10.112 | 2.594 | 0,56 % | 97,29 % |
| `slli` | Integer | 9.609 | 6.826 | 0,53 % | 97,82 % |
| `mul` | Integer | 8.400 | 0 | 0,47 % | 98,29 % |
| `jal` | Sprung | 5.778 | 483 | 0,32 % | 98,61 % |
| `lbu` | Load | 5.341 | 0 | 0,30 % | 98,90 % |
| `sb` | Store | 5.341 | 0 | 0,30 % | 99,20 % |
| `srai` | Integer | 2.588 | 1.197 | 0,14 % | 99,34 % |
| `j` | Sprung | 2.544 | 1.116 | 0,14 % | 99,48 % |
| `andi` | Integer | 2.365 | 1.588 | 0,13 % | 99,62 % |
| `beqz` | Sprung | 1.577 | 1.215 | 0,09 % | 99,70 % |
| `bltu` | Sprung | 1.310 | 0 | 0,07 % | 99,78 % |
| `bge` | Sprung | 1.119 | 0 | 0,06 % | 99,84 % |
| `bgeu` | Sprung | 662 | 0 | 0,04 % | 99,87 % |
| `seqz` | Integer | 602 | 0 | 0,03 % | 99,91 % |
| `xor` | Integer | 387 | 0 | 0,02 % | 99,93 % |
| `fcvt.d.w` | Sonstige | 216 | 0 | 0,01 % | 99,94 % |
| `and` | Integer | 184 | 184 | 0,01 % | 99,95 % |
| `div` | Integer | 135 | 0 | 0,01 % | 99,96 % |
| `or` | Integer | 135 | 135 | 0,01 % | 99,97 % |
| `csrw` | Sonstige | 108 | 0 | 0,01 % | 99,97 % |
| `fsqrt.d` | Sonstige | 108 | 0 | 0,01 % | 99,98 % |
| `csrr` | Sonstige | 108 | 0 | 0,01 % | 99,98 % |
| `flt.d` | Sonstige | 108 | 0 | 0,01 % | 99,99 % |
| `fcvt.w.d` | Sonstige | 108 | 0 | 0,01 % | 100,00 % |
| `bltz` | Sprung | 46 | 0 | 0,00 % | 100,00 % |
| `rem` | Integer | 27 | 0 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 690.349 | 38,22 % |
| Load | 507.520 | 28,10 % |
| Sprung | 354.209 | 19,61 % |
| Store | 253.319 | 14,03 % |
| Sonstige | 756 | 0,04 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `InsertionSort` | 869.388 | 48,13 % |
| `TestCompare` | 276.960 | 15,33 % |
| `WikiMerge` | 257.166 | 14,24 % |
| `memcpy` | 119.511 | 6,62 % |
| `benchmark_body.isra.0` | 86.806 | 4,81 % |
| `rand_beebs` | 72.000 | 3,99 % |
| `WikiSort` | 33.667 | 1,86 % |
| `TestingMostlyDescending` | 16.800 | 0,93 % |
| `TestingMostlyAscending` | 16.800 | 0,93 % |
| `TestingMostlyEqual` | 14.400 | 0,80 % |
| `TestingJittered` | 12.000 | 0,66 % |
| `TestingPathological` | 11.988 | 0,66 % |

## 3. Hot Blocks (15 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `InsertionSort` | `0x10402`–`0x10414` | 8 | 49.425 | 21,89 % | 21,89 % | 3 / 8 |
| 2 | `TestCompare` | `0x101ae`–`0x101b6` | 4 | 69.240 | 15,33 % | 37,23 % | 3 / 4 |
| 3 | `InsertionSort` | `0x103f2`–`0x103fe` | 5 | 40.656 | 11,25 % | 48,48 % | 0 / 5 |
| 4 | `WikiMerge` | `0x106d2`–`0x106e0` | 6 | 19.050 | 6,33 % | 54,81 % | 1 / 6 |
| 5 | `InsertionSort` | `0x10416`–`0x10418` | 2 | 49.425 | 5,47 % | 60,28 % | 1 / 2 |
| 6 | `memcpy` | `0x11a44`–`0x11a98` | 22 | 3.879 | 4,72 % | 65,01 % | 3 / 22 |
| 7 | `InsertionSort` | `0x103da`–`0x103ec` | 8 | 10.368 | 4,59 % | 69,60 % | 3 / 8 |
| 8 | `rand_beebs` | `0x114b8`–`0x114dc` | 12 | 6.000 | 3,99 % | 73,59 % | 9 / 12 |
| 9 | `InsertionSort` | `0x1041a`–`0x10426` | 7 | 8.769 | 3,40 % | 76,98 % | 2 / 7 |
| 10 | `WikiMerge` | `0x1070a`–`0x1071c` | 6 | 9.573 | 3,18 % | 80,16 % | 1 / 6 |
| 11 | `WikiMerge` | `0x106e4`–`0x106f4` | 6 | 9.477 | 3,15 % | 83,31 % | 1 / 6 |
| 12 | `benchmark_body.isra.0` | `0x113f2`–`0x113fa` | 5 | 10.800 | 2,99 % | 86,30 % | 2 / 5 |
| 13 | `benchmark_body.isra.0` | `0x113ea`–`0x113f0` | 3 | 10.800 | 1,79 % | 88,10 % | 2 / 3 |
| 14 | `memcpy` | `0x11abc`–`0x11ac8` | 5 | 5.340 | 1,48 % | 89,57 % | 2 / 5 |
| 15 | `WikiMerge` | `0x106e2`–`0x106e2` | 1 | 19.050 | 1,05 % | 90,63 % | 0 / 1 |

### Block 1: `InsertionSort` (21,89 %)

49.425 Ausführungen × 8 Befehle = 395.400. Quelle: libwikisort.c:175

```asm
 10402:  mv       s0,s1                            # Integer
 10404:  lw       a0,24(sp)                        # Load
 10406:  lw       a1,28(sp)                        # Load
 10408:  lw       a2,-8(s1)                        # Load
 1040c:  lw       a3,-4(s1)                        # Load
 10410:  addi     s1,s1,-8                         # Integer
 10412:  addi     s2,s2,-1                         # Integer
 10414:  jalr     s4                               # Sprung
```

### Block 2: `TestCompare` (15,33 %)

69.240 Ausführungen × 4 Befehle = 276.960. Quelle: libwikisort.c:67–69

```asm
 101ae:  addi     sp,sp,-16                        # Integer
 101b0:  slt      a0,a0,a2                         # Integer
 101b4:  addi     sp,sp,16                         # Integer
 101b6:  ret                                       # Sprung
```

### Block 3: `InsertionSort` (11,25 %)

40.656 Ausführungen × 5 Befehle = 203.280. Quelle: libwikisort.c:175–176

```asm
 103f2:  lw       a4,-8(s0)                        # Load
 103f6:  lw       a5,-4(s0)                        # Load
 103fa:  sw       a4,0(s0)                         # Store
 103fc:  sw       a5,4(s0)                         # Store
 103fe:  beq      s3,s2,10442 <InsertionSort+0x9e> # Sprung
```

### Block 4: `WikiMerge` (6,33 %)

19.050 Ausführungen × 6 Befehle = 114.300. Quelle: libwikisort.c:271–275

```asm
 106d2:  lw       a2,0(s1)                         # Load
 106d4:  lw       a3,4(s1)                         # Load
 106d6:  lw       a0,0(s4)                         # Load
 106da:  lw       a1,4(s4)                         # Load
 106de:  addi     s3,s3,8                          # Integer
 106e0:  jalr     s6                               # Sprung
```

### Block 5: `InsertionSort` (5,47 %)

49.425 Ausführungen × 2 Befehle = 98.850. Quelle: libwikisort.c:175–177

```asm
 10416:  mv       a5,s0                            # Integer
 10418:  bnez     a0,103f2 <InsertionSort+0x4e>    # Sprung
```

### Block 6: `memcpy` (4,72 %)

3.879 Ausführungen × 22 Befehle = 85.338. Quelle: keine Debug-Information

```asm
 11a44:  lw       a6,0(a1)                         # Load
 11a48:  lw       t0,4(a1)                         # Load
 11a4c:  lw       t6,8(a1)                         # Load
 11a50:  lw       t5,12(a1)                        # Load
 11a54:  lw       t4,16(a1)                        # Load
 11a58:  lw       t3,20(a1)                        # Load
 11a5c:  lw       t1,24(a1)                        # Load
 11a60:  lw       a7,28(a1)                        # Load
 11a64:  addi     a1,a1,36                         # Integer
 11a68:  sw       a6,0(a5)                         # Store
 11a6c:  lw       a6,-4(a1)                        # Load
 11a70:  sw       t0,4(a5)                         # Store
 11a74:  sw       t6,8(a5)                         # Store
 11a78:  sw       t5,12(a5)                        # Store
 11a7c:  sw       t4,16(a5)                        # Store
 11a80:  sw       t3,20(a5)                        # Store
 11a84:  sw       t1,24(a5)                        # Store
 11a88:  sw       a7,28(a5)                        # Store
 11a8c:  addi     a5,a5,36                         # Integer
 11a90:  sw       a6,-4(a5)                        # Store
 11a94:  sub      a6,a2,a5                         # Integer
 11a98:  blt      a3,a6,11a44 <memcpy+0x32>        # Sprung
```

### Block 7: `InsertionSort` (4,59 %)

10.368 Ausführungen × 8 Befehle = 82.944. Quelle: libwikisort.c:173–175

```asm
 103da:  lw       a3,0(s5)                         # Load
 103de:  lw       a4,4(s5)                         # Load
 103e2:  mv       a5,s5                            # Integer
 103e4:  sw       a3,24(sp)                        # Store
 103e6:  sw       a4,28(sp)                        # Store
 103e8:  mv       s1,s5                            # Integer
 103ea:  mv       s2,s6                            # Integer
 103ec:  blt      s3,s6,10402 <InsertionSort+0x5e> # Sprung
```

### Block 8: `rand_beebs` (3,99 %)

6.000 Ausführungen × 12 Befehle = 72.000. Quelle: beebsc.c:45–47

```asm
 114b8:  lw       a0,-1904(gp) # 13b04 <seed>      # Load
 114bc:  lui      a5,0x41c65                       # Integer
 114c0:  addi     a5,a5,-403 # 41c64e6d <__BSS_END__+0x41c503f9> # Integer
 114c4:  mul      a0,a0,a5                         # Integer
 114c8:  lui      a5,0x3                           # Integer
 114ca:  addi     a5,a5,57 # 3039 <exit-0xd07b>    # Integer
 114ce:  add      a0,a0,a5                         # Integer
 114d0:  slli     a0,a0,0x1                        # Integer
 114d2:  srli     a5,a0,0x1                        # Integer
 114d6:  sw       a5,-1904(gp) # 13b04 <seed>      # Store
 114da:  srli     a0,a0,0x11                       # Integer
 114dc:  ret                                       # Sprung
```

### Block 9: `InsertionSort` (3,40 %)

8.769 Ausführungen × 7 Befehle = 61.383. Quelle: libwikisort.c:171–177

```asm
 1041a:  lw       a3,24(sp)                        # Load
 1041c:  lw       a4,28(sp)                        # Load
 1041e:  addi     s6,s6,1                          # Integer
 10420:  sw       a3,0(a5)                         # Store
 10422:  sw       a4,4(a5)                         # Store
 10424:  addi     s5,s5,8                          # Integer
 10426:  bne      s7,s6,103da <InsertionSort+0x36> # Sprung
```

### Block 10: `WikiMerge` (3,18 %)

9.573 Ausführungen × 6 Befehle = 57.438. Quelle: libwikisort.c:281–284

```asm
 1070a:  lw       a5,0(s4)                         # Load
 1070e:  addi     s4,s4,8                          # Integer
 10710:  sw       a5,-8(s3)                        # Store
 10714:  lw       a5,-4(s4)                        # Load
 10718:  sw       a5,-4(s3)                        # Store
 1071c:  bne      s0,s4,106d2 <WikiMerge+0x138>    # Sprung
```

### Block 11: `WikiMerge` (3,15 %)

9.477 Ausführungen × 6 Befehle = 56.862. Quelle: libwikisort.c:273–276

```asm
 106e4:  lw       a5,0(s1)                         # Load
 106e6:  addi     s1,s1,8                          # Integer
 106e8:  sw       a5,-8(s3)                        # Store
 106ec:  lw       a5,-4(s1)                        # Load
 106f0:  sw       a5,-4(s3)                        # Store
 106f4:  bne      s5,s1,106d2 <WikiMerge+0x138>    # Sprung
```

### Block 12: `benchmark_body.isra.0` (2,99 %)

10.800 Ausführungen × 5 Befehle = 54.000. Quelle: libwikisort.c:1095–1102

```asm
 113f2:  sw       a0,0(s1)                         # Store
 113f4:  sw       s0,4(s1)                         # Store
 113f6:  addi     s0,s0,1                          # Integer
 113f8:  addi     s1,s1,8                          # Integer
 113fa:  bne      s0,s2,113ea <benchmark_body.isra.0+0x78> # Sprung
```

### Block 13: `benchmark_body.isra.0` (1,79 %)

10.800 Ausführungen × 3 Befehle = 32.400. Quelle: libwikisort.c:1099

```asm
 113ea:  mv       a0,s0                            # Integer
 113ec:  li       a1,400                           # Integer
 113f0:  jalr     s3                               # Sprung
```

### Block 14: `memcpy` (1,48 %)

5.340 Ausführungen × 5 Befehle = 26.700. Quelle: keine Debug-Information

```asm
 11abc:  lbu      a3,0(a1)                         # Load
 11ac0:  addi     a1,a1,1                          # Integer
 11ac2:  addi     a5,a5,1                          # Integer
 11ac4:  sb       a3,-1(a5)                        # Store
 11ac8:  bne      a4,a1,11abc <memcpy+0xaa>        # Sprung
```

### Block 15: `WikiMerge` (1,05 %)

19.050 Ausführungen × 1 Befehle = 19.050. Quelle: libwikisort.c:271

```asm
 106e2:  bnez     a0,1070a <WikiMerge+0x170>       # Sprung
```
