# ud

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 2.594.456 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 730.608 | 453.744 | 28,16 % | 28,16 % |
| `lw` | Load | 434.118 | 312.654 | 16,73 % | 44,89 % |
| `bne` | Sprung | 280.430 | 0 | 10,81 % | 55,70 % |
| `mv` | Integer | 212.551 | 212.548 | 8,19 % | 63,89 % |
| `add` | Integer | 191.108 | 71.445 | 7,37 % | 71,26 % |
| `sub` | Integer | 176.819 | 151.812 | 6,82 % | 78,08 % |
| `sw` | Store | 170.368 | 76.860 | 6,57 % | 84,64 % |
| `mul` | Integer | 153.596 | 0 | 5,92 % | 90,56 % |
| `beq` | Sprung | 85.731 | 0 | 3,30 % | 93,87 % |
| `div` | Integer | 37.506 | 0 | 1,45 % | 95,31 % |
| `li` | Integer | 28.606 | 26.813 | 1,10 % | 96,41 % |
| `j` | Sprung | 28.583 | 28.583 | 1,10 % | 97,52 % |
| `slli` | Integer | 21.435 | 8.931 | 0,83 % | 98,34 % |
| `beqz` | Sprung | 17.877 | 15 | 0,69 % | 99,03 % |
| `blt` | Sprung | 10.717 | 0 | 0,41 % | 99,44 % |
| `bge` | Sprung | 8.930 | 0 | 0,34 % | 99,79 % |
| `ret` | Sprung | 1.803 | 1.803 | 0,07 % | 99,86 % |
| `jal` | Sprung | 1.800 | 1.800 | 0,07 % | 99,93 % |
| `lui` | Integer | 1.795 | 1.795 | 0,07 % | 100,00 % |
| `bltu` | Sprung | 42 | 0 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `bnez` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `andi` | Integer | 4 | 1 | 0,00 % | 100,00 % |
| `seqz` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 2 | 0 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `or` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `lbu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 1.554.041 | 59,90 % |
| Sprung | 435.927 | 16,80 % |
| Load | 434.119 | 16,73 % |
| Store | 170.369 | 6,57 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `ludcmp` | 1.937.810 | 74,69 % |
| `benchmark_body` | 655.524 | 25,27 % |

## 3. Hot Blocks (24 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `ludcmp` | `0x103e4`–`0x103f4` | 7 | 62.510 | 16,87 % | 16,87 % | 4 / 7 |
| 2 | `benchmark_body` | `0x10490`–`0x1049a` | 6 | 53.580 | 12,39 % | 29,26 % | 4 / 6 |
| 3 | `ludcmp` | `0x10268`–`0x10278` | 7 | 35.720 | 9,64 % | 38,89 % | 4 / 7 |
| 4 | `ludcmp` | `0x102ae`–`0x102bc` | 7 | 26.790 | 7,23 % | 46,12 % | 4 / 7 |
| 5 | `ludcmp` | `0x10310`–`0x1031e` | 7 | 26.790 | 7,23 % | 53,35 % | 4 / 7 |
| 6 | `benchmark_body` | `0x1049e`–`0x104a2` | 2 | 64.296 | 4,96 % | 58,31 % | 1 / 2 |
| 7 | `ludcmp` | `0x103f8`–`0x10402` | 4 | 26.790 | 4,13 % | 62,44 % | 2 / 4 |
| 8 | `ludcmp` | `0x1027c`–`0x1028c` | 5 | 17.860 | 3,44 % | 65,88 % | 2 / 5 |
| 9 | `ludcmp` | `0x103da`–`0x103e2` | 3 | 26.790 | 3,10 % | 68,98 % | 2 / 3 |
| 10 | `benchmark_body` | `0x104a6`–`0x104b2` | 6 | 10.716 | 2,48 % | 71,45 % | 4 / 6 |
| 11 | `benchmark_body` | `0x104b6`–`0x104c6` | 6 | 10.716 | 2,48 % | 73,93 % | 4 / 6 |
| 12 | `ludcmp` | `0x10406`–`0x10416` | 6 | 8.930 | 2,07 % | 76,00 % | 5 / 6 |
| 13 | `benchmark_body` | `0x10482`–`0x1048e` | 5 | 10.716 | 2,07 % | 78,06 % | 4 / 5 |
| 14 | `ludcmp` | `0x101f2`–`0x10240` | 25 | 1.786 | 1,72 % | 79,78 % | 16 / 25 |
| 15 | `ludcmp` | `0x102c0`–`0x102cc` | 5 | 8.930 | 1,72 % | 81,51 % | 3 / 5 |
| 16 | `ludcmp` | `0x10322`–`0x10330` | 5 | 8.930 | 1,72 % | 83,23 % | 2 / 5 |
| 17 | `ludcmp` | `0x10252`–`0x1025e` | 5 | 7.144 | 1,38 % | 84,60 % | 5 / 5 |
| 18 | `ludcmp` | `0x10262`–`0x10266` | 2 | 17.860 | 1,38 % | 85,98 % | 2 / 2 |
| 19 | `ludcmp` | `0x10334`–`0x10340` | 5 | 7.144 | 1,38 % | 87,36 % | 3 / 5 |
| 20 | `ludcmp` | `0x103ce`–`0x103d8` | 4 | 8.930 | 1,38 % | 88,73 % | 4 / 4 |
| 21 | `ludcmp` | `0x10290`–`0x10296` | 3 | 10.716 | 1,24 % | 89,97 % | 1 / 3 |
| 22 | `ludcmp` | `0x102d0`–`0x10302` | 17 | 1.786 | 1,17 % | 91,14 % | 14 / 17 |
| 23 | `ludcmp` | `0x10248`–`0x1024e` | 3 | 8.930 | 1,03 % | 92,18 % | 1 / 3 |
| 24 | `ludcmp` | `0x102a6`–`0x102ac` | 3 | 8.930 | 1,03 % | 93,21 % | 2 / 3 |

### Block 1: `ludcmp` (16,87 %)

62.510 Ausführungen × 7 Befehle = 437.570. Quelle: libud.c:205–206

```asm
 103e4:  lw       a4,0(a3)                         # Load
 103e6:  lw       a0,0(a5)                         # Load
 103e8:  addi     a5,a5,80                         # Integer
 103ec:  addi     a3,a3,4                          # Integer
 103ee:  mul      a4,a4,a0                         # Integer
 103f2:  sub      a2,a2,a4                         # Integer
 103f4:  bne      a5,a6,103e4 <ludcmp+0x204>       # Sprung
```

### Block 2: `benchmark_body` (12,39 %)

53.580 Ausführungen × 6 Befehle = 321.480. Quelle: libud.c:166–171

```asm
 10490:  sw       a5,0(a4)                         # Store
 10492:  mv       a2,a5                            # Integer
 10494:  addi     a5,a5,1                          # Integer
 10496:  add      a3,a3,a2                         # Integer
 10498:  addi     a4,a4,4                          # Integer
 1049a:  beq      a5,a0,104b6 <benchmark_body+0x66> # Sprung
```

### Block 3: `ludcmp` (9,64 %)

35.720 Ausführungen × 7 Befehle = 250.040. Quelle: libud.c:198–199

```asm
 10268:  lw       a4,0(a3)                         # Load
 1026a:  lw       a0,0(a5)                         # Load
 1026c:  addi     a5,a5,80                         # Integer
 10270:  addi     a3,a3,4                          # Integer
 10272:  mul      a4,a4,a0                         # Integer
 10276:  sub      a2,a2,a4                         # Integer
 10278:  bne      a5,a7,10268 <ludcmp+0x88>        # Sprung
```

### Block 4: `ludcmp` (7,23 %)

26.790 Ausführungen × 7 Befehle = 187.530. Quelle: libud.c:214–215

```asm
 102ae:  lw       a4,0(a3)                         # Load
 102b0:  lw       a0,0(a5)                         # Load
 102b2:  addi     a5,a5,4                          # Integer
 102b4:  addi     a3,a3,4                          # Integer
 102b6:  mul      a4,a4,a0                         # Integer
 102ba:  sub      a2,a2,a4                         # Integer
 102bc:  bne      a5,a6,102ae <ludcmp+0xce>        # Sprung
```

### Block 5: `ludcmp` (7,23 %)

26.790 Ausführungen × 7 Befehle = 187.530. Quelle: libud.c:222–223

```asm
 10310:  lw       a4,0(a3)                         # Load
 10312:  lw       a0,0(a5)                         # Load
 10314:  addi     a5,a5,4                          # Integer
 10316:  addi     a3,a3,4                          # Integer
 10318:  mul      a4,a4,a0                         # Integer
 1031c:  sub      a2,a2,a4                         # Integer
 1031e:  bne      a6,a5,10310 <ludcmp+0x130>       # Sprung
```

### Block 6: `benchmark_body` (4,96 %)

64.296 Ausführungen × 2 Befehle = 128.592. Quelle: libud.c:169

```asm
 1049e:  add      a2,a6,a5                         # Integer
 104a2:  bne      a2,a1,10490 <benchmark_body+0x40> # Sprung
```

### Block 7: `ludcmp` (4,13 %)

26.790 Ausführungen × 4 Befehle = 107.160. Quelle: libud.c:202–207

```asm
 103f8:  sw       a2,4(s6)                         # Store
 103fc:  addi     s6,s6,4                          # Integer
 103fe:  addi     a6,a5,4                          # Integer
 10402:  bne      s6,t4,103da <ludcmp+0x1fa>       # Sprung
```

### Block 8: `ludcmp` (3,44 %)

17.860 Ausführungen × 5 Befehle = 89.300. Quelle: libud.c:192–200

```asm
 1027c:  lw       a5,0(a7)                         # Load
 10280:  addi     s8,s8,80                         # Integer
 10284:  div      a5,a2,a5                         # Integer
 10288:  sw       a5,0(s6)                         # Store
 1028c:  beq      s8,t1,103ce <ludcmp+0x1ee>       # Sprung
```

### Block 9: `ludcmp` (3,10 %)

26.790 Ausführungen × 3 Befehle = 80.370. Quelle: libud.c:204–205

```asm
 103da:  lw       a2,4(s6)                         # Load
 103de:  add      a5,s7,a6                         # Integer
 103e2:  mv       a3,t3                            # Integer
```

### Block 10: `benchmark_body` (2,48 %)

10.716 Ausführungen × 6 Befehle = 64.296. Quelle: libud.c:166–171

```asm
 104a6:  slli     a2,a5,0x1                        # Integer
 104aa:  sw       a2,0(a4)                         # Store
 104ac:  addi     a5,a5,1                          # Integer
 104ae:  add      a3,a3,a2                         # Integer
 104b0:  addi     a4,a4,4                          # Integer
 104b2:  bne      a5,a0,1049e <benchmark_body+0x4e> # Sprung
```

### Block 11: `benchmark_body` (2,48 %)

10.716 Ausführungen × 6 Befehle = 64.296. Quelle: libud.c:163–173

```asm
 104b6:  sw       a3,0(t1)                         # Store
 104ba:  addi     a1,a1,1                          # Integer
 104bc:  addi     t1,t1,4                          # Integer
 104be:  addi     a0,a5,1                          # Integer
 104c2:  addi     a7,a7,80                         # Integer
 104c6:  bne      a1,s6,10482 <benchmark_body+0x32> # Sprung
```

### Block 12: `ludcmp` (2,07 %)

8.930 Ausführungen × 6 Befehle = 53.580. Quelle: libud.c:189

```asm
 10406:  addi     s1,s1,1                          # Integer
 10408:  addi     t4,t4,80                         # Integer
 1040c:  addi     t3,t3,80                         # Integer
 10410:  addi     t5,t5,84                         # Integer
 10414:  addi     t1,t1,4                          # Integer
 10416:  beq      a1,t6,10298 <ludcmp+0xb8>        # Sprung
```

### Block 13: `benchmark_body` (2,07 %)

10.716 Ausführungen × 5 Befehle = 53.580. Quelle: libud.c:153–169

```asm
 10482:  addi     a5,a1,2                          # Integer
 10486:  mv       a4,a7                            # Integer
 10488:  li       a3,0                             # Integer
 1048a:  sub      a6,s7,a1                         # Integer
 1048e:  j        1049e <benchmark_body+0x4e>      # Sprung
```

### Block 14: `ludcmp` (1,72 %)

1.786 Ausführungen × 25 Befehle = 44.650. Quelle: libud.c:189

```asm
 101f2:  sw       s3,432(sp)                       # Store
 101f6:  sw       s4,428(sp)                       # Store
 101fa:  lui      s3,0x11                          # Integer
 101fc:  slli     s4,a1,0x2                        # Integer
 10200:  addi     s3,s3,508 # 111fc <a>            # Integer
 10204:  add      t1,s4,a1                         # Integer
 10208:  sw       s0,444(sp)                       # Store
 1020c:  slli     t1,t1,0x4                        # Integer
 1020e:  addi     s0,s3,80                         # Integer
 10212:  sw       s1,440(sp)                       # Store
 10216:  sw       s2,436(sp)                       # Store
 1021a:  sw       s6,420(sp)                       # Store
 1021e:  sw       s7,416(sp)                       # Store
 10222:  sw       s8,412(sp)                       # Store
 10226:  sw       s9,408(sp)                       # Store
 1022a:  add      t1,t1,s0                         # Integer
 1022c:  add      t4,s4,s0                         # Integer
 10230:  mv       t5,s0                            # Integer
 10232:  mv       t3,s0                            # Integer
 10234:  mv       a7,s3                            # Integer
 10236:  addi     s2,s3,-4                         # Integer
 1023a:  mv       t0,a1                            # Integer
 1023c:  li       a6,0                             # Integer
 1023e:  li       s1,0                             # Integer
 10240:  li       t6,0                             # Integer
```

### Block 15: `ludcmp` (1,72 %)

8.930 Ausführungen × 5 Befehle = 44.650. Quelle: libud.c:211–216

```asm
 102c0:  sw       a2,0(a5)                         # Store
 102c2:  addi     a6,a5,4                          # Integer
 102c6:  addi     t2,t2,4                          # Integer
 102c8:  addi     s0,s0,80                         # Integer
 102cc:  bne      a6,t1,102a6 <ludcmp+0xc6>        # Sprung
```

### Block 16: `ludcmp` (1,72 %)

8.930 Ausführungen × 5 Befehle = 44.650. Quelle: libud.c:219–224

```asm
 10322:  lw       a5,-4(t1) # 10186 <frame_dummy+0xc> # Load
 10326:  addi     t0,t0,-1                         # Integer
 10328:  div      a2,a2,a5                         # Integer
 1032c:  sw       a2,-4(t3)                        # Store
 10330:  beqz     t0,1035c <ludcmp+0x17c>          # Sprung
```

### Block 17: `ludcmp` (1,38 %)

7.144 Ausführungen × 5 Befehle = 35.720. Quelle: libud.c:195

```asm
 10252:  neg      s7,t6                            # Integer
 10256:  slli     s7,s7,0x2                        # Integer
 10258:  addi     s9,s7,4                          # Integer
 1025c:  mv       s8,t5                            # Integer
 1025e:  sub      s7,s2,s7                         # Integer
```

### Block 18: `ludcmp` (1,38 %)

17.860 Ausführungen × 2 Befehle = 35.720. Quelle: libud.c:195

```asm
 10262:  add      a3,s8,s9                         # Integer
 10266:  mv       a5,s7                            # Integer
```

### Block 19: `ludcmp` (1,38 %)

7.144 Ausführungen × 5 Befehle = 35.720. Quelle: libud.c:219–222

```asm
 10334:  addi     a7,a7,-4                         # Integer
 10336:  addi     t3,t3,-4                         # Integer
 10338:  addi     t1,t1,-84                        # Integer
 1033c:  lw       a2,0(a7)                         # Load
 10340:  bge      a1,t0,1030c <ludcmp+0x12c>       # Sprung
```

### Block 20: `ludcmp` (1,38 %)

8.930 Ausführungen × 4 Befehle = 35.720. Quelle: libud.c:192–195

```asm
 103ce:  addi     a7,a7,84                         # Integer
 103d2:  addi     s7,a6,-80                        # Integer
 103d6:  mv       s6,t5                            # Integer
 103d8:  mv       a6,a7                            # Integer
```

### Block 21: `ludcmp` (1,24 %)

10.716 Ausführungen × 3 Befehle = 32.148. Quelle: libud.c:194–195

```asm
 10290:  lw       a2,0(s8)                         # Load
 10294:  mv       s6,s8                            # Integer
 10296:  j        10262 <ludcmp+0x82>              # Sprung
```

### Block 22: `ludcmp` (1,17 %)

1.786 Ausführungen × 17 Befehle = 30.362. Quelle: libud.c:218

```asm
 102d0:  li       a4,84                            # Integer
 102d4:  mul      a4,a1,a4                         # Integer
 102d8:  add      a5,a7,s4                         # Integer
 102dc:  addi     t1,s3,-80                        # Integer
 102e0:  lw       a3,0(a5)                         # Load
 102e2:  addi     a5,gp,-1716 # 1115c <x>          # Integer
 102e6:  add      a2,a5,s4                         # Integer
 102ea:  addi     a7,a7,-4                         # Integer
 102ec:  addi     a5,a5,4                          # Integer
 102ee:  add      a7,a7,s4                         # Integer
 102f0:  add      s3,s3,a4                         # Integer
 102f2:  lw       a0,0(s3)                         # Load
 102f6:  add      t1,t1,a4                         # Integer
 102f8:  mv       t3,a2                            # Integer
 102fa:  div      a4,a3,a0                         # Integer
 102fe:  add      a6,a5,s4                         # Integer
 10302:  sw       a4,0(a2)                         # Store
```

### Block 23: `ludcmp` (1,03 %)

8.930 Ausführungen × 3 Befehle = 26.790. Quelle: libud.c:194–195

```asm
 10248:  lw       a2,0(t5)                         # Load
 1024c:  mv       s6,t5                            # Integer
 1024e:  beqz     s1,1038a <ludcmp+0x1aa>          # Sprung
```

### Block 24: `ludcmp` (1,03 %)

8.930 Ausführungen × 3 Befehle = 26.790. Quelle: libud.c:213

```asm
 102a6:  lw       a2,0(t2)                         # Load
 102aa:  mv       a5,a7                            # Integer
 102ac:  mv       a3,s0                            # Integer
```
