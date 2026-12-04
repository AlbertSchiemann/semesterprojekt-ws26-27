# sglib-combined

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 2.670.325 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `lw` | Load | 568.786 | 434.988 | 21,30 % | 21,30 % |
| `sw` | Store | 262.677 | 180.446 | 9,84 % | 31,14 % |
| `addi` | Integer | 260.638 | 175.406 | 9,76 % | 40,90 % |
| `add` | Integer | 179.343 | 129.006 | 6,72 % | 47,61 % |
| `slli` | Integer | 147.215 | 27.561 | 5,51 % | 53,13 % |
| `beqz` | Sprung | 138.271 | 130.523 | 5,18 % | 58,30 % |
| `mv` | Integer | 135.594 | 135.594 | 5,08 % | 63,38 % |
| `bnez` | Sprung | 109.546 | 93.545 | 4,10 % | 67,49 % |
| `blt` | Sprung | 88.833 | 0 | 3,33 % | 70,81 % |
| `bge` | Sprung | 87.136 | 0 | 3,26 % | 74,07 % |
| `lbu` | Load | 75.137 | 0 | 2,81 % | 76,89 % |
| `sub` | Integer | 55.529 | 23.810 | 2,08 % | 78,97 % |
| `li` | Integer | 52.638 | 52.440 | 1,97 % | 80,94 % |
| `j` | Sprung | 51.879 | 51.879 | 1,94 % | 82,88 % |
| `beq` | Sprung | 45.670 | 0 | 1,71 % | 84,59 % |
| `bne` | Sprung | 43.609 | 0 | 1,63 % | 86,23 % |
| `snez` | Integer | 37.088 | 0 | 1,39 % | 87,61 % |
| `srai` | Integer | 36.130 | 22.336 | 1,35 % | 88,97 % |
| `ret` | Sprung | 33.554 | 33.554 | 1,26 % | 90,22 % |
| `jal` | Sprung | 33.551 | 33.539 | 1,26 % | 91,48 % |
| `lui` | Integer | 32.507 | 29.210 | 1,22 % | 92,70 % |
| `and` | Integer | 27.521 | 8.225 | 1,03 % | 93,73 % |
| `sb` | Store | 22.657 | 0 | 0,85 % | 94,58 % |
| `bltz` | Sprung | 20.577 | 0 | 0,77 % | 95,35 % |
| `slt` | Integer | 19.296 | 0 | 0,72 % | 96,07 % |
| `lh` | Load | 19.200 | 0 | 0,72 % | 96,79 % |
| `bgez` | Sprung | 14.240 | 0 | 0,53 % | 97,32 % |
| `bltu` | Sprung | 9.808 | 0 | 0,37 % | 97,69 % |
| `andi` | Integer | 9.764 | 33 | 0,37 % | 98,06 % |
| `bgeu` | Sprung | 9.634 | 0 | 0,36 % | 98,42 % |
| `seqz` | Integer | 8.226 | 0 | 0,31 % | 98,72 % |
| `sltu` | Integer | 8.225 | 0 | 0,31 % | 99,03 % |
| `mul` | Integer | 6.400 | 0 | 0,24 % | 99,27 % |
| `mulh` | Integer | 6.400 | 0 | 0,24 % | 99,51 % |
| `sh` | Store | 6.368 | 0 | 0,24 % | 99,75 % |
| `srli` | Integer | 3.300 | 3.300 | 0,12 % | 99,87 % |
| `mulhu` | Integer | 3.300 | 0 | 0,12 % | 100,00 % |
| `auipc` | Integer | 38 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 37 | 4 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `xori` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 1.029.154 | 38,54 % |
| Sprung | 686.346 | 25,70 % |
| Load | 663.123 | 24,83 % |
| Store | 291.702 | 10,92 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `benchmark_body` | 1.190.657 | 44,59 % |
| `sglib___rbtree_add_recursive.constprop.0` | 608.256 | 22,78 % |
| `sglib_dllist_sort` | 357.472 | 13,39 % |
| `sglib__rbtree_it_compute_current_elem` | 352.384 | 13,20 % |
| `malloc_beebs` | 153.600 | 5,75 % |

## 3. Hot Blocks (30 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `sglib___rbtree_add_recursive.constprop.0` | `0x101b4`–`0x101c2` | 8 | 17.408 | 5,22 % | 5,22 % | 3 / 8 |
| 2 | `benchmark_body` | `0x10932`–`0x10948` | 8 | 13.696 | 4,10 % | 9,32 % | 5 / 8 |
| 3 | `benchmark_body` | `0x10964`–`0x10976` | 8 | 13.248 | 3,97 % | 13,29 % | 4 / 8 |
| 4 | `malloc_beebs` | `0x10b54`–`0x10b6a` | 8 | 9.600 | 2,88 % | 16,16 % | 5 / 8 |
| 5 | `sglib_dllist_sort` | `0x10328`–`0x10338` | 6 | 12.288 | 2,76 % | 18,92 % | 4 / 6 |
| 6 | `sglib___rbtree_add_recursive.constprop.0` | `0x101e4`–`0x101ea` | 4 | 17.408 | 2,61 % | 21,53 % | 1 / 4 |
| 7 | `sglib__rbtree_it_compute_current_elem` | `0x10440`–`0x10456` | 7 | 9.568 | 2,51 % | 24,04 % | 4 / 7 |
| 8 | `sglib___rbtree_add_recursive.constprop.0` | `0x101ae`–`0x101b2` | 3 | 20.608 | 2,32 % | 26,36 % | 1 / 3 |
| 9 | `sglib_dllist_sort` | `0x10366`–`0x1036a` | 3 | 17.792 | 2,00 % | 28,35 % | 0 / 3 |
| 10 | `benchmark_body` | `0x108cc`–`0x108de` | 7 | 7.392 | 1,94 % | 30,29 % | 5 / 7 |
| 11 | `benchmark_body` | `0x1097c`–`0x10986` | 4 | 12.672 | 1,90 % | 32,19 % | 2 / 4 |
| 12 | `benchmark_body` | `0x10926`–`0x1092e` | 3 | 16.448 | 1,85 % | 34,04 % | 2 / 3 |
| 13 | `sglib_dllist_sort` | `0x103a6`–`0x103b2` | 5 | 9.344 | 1,75 % | 35,79 % | 2 / 5 |
| 14 | `benchmark_body` | `0x10874`–`0x1089a` | 14 | 3.200 | 1,68 % | 37,47 % | 10 / 14 |
| 15 | `benchmark_body` | `0x10602`–`0x10606` | 3 | 14.816 | 1,66 % | 39,13 % | 1 / 3 |
| 16 | `benchmark_body` | `0x109ce`–`0x109d4` | 3 | 14.240 | 1,60 % | 40,73 % | 1 / 3 |
| 17 | `sglib_dllist_sort` | `0x1036e`–`0x1037a` | 5 | 8.448 | 1,58 % | 42,31 % | 2 / 5 |
| 18 | `sglib_dllist_sort` | `0x10348`–`0x10358` | 6 | 7.008 | 1,57 % | 43,89 % | 4 / 6 |
| 19 | `benchmark_body` | `0x1083c`–`0x1085e` | 13 | 3.200 | 1,56 % | 45,44 % | 10 / 13 |
| 20 | `sglib__rbtree_it_compute_current_elem` | `0x10424`–`0x1042e` | 4 | 9.600 | 1,44 % | 46,88 % | 2 / 4 |
| 21 | `malloc_beebs` | `0x10b6e`–`0x10b78` | 4 | 9.600 | 1,44 % | 48,32 % | 1 / 4 |
| 22 | `sglib___rbtree_add_recursive.constprop.0` | `0x101d2`–`0x101da` | 4 | 9.184 | 1,38 % | 49,70 % | 2 / 4 |
| 23 | `benchmark_body` | `0x10796`–`0x107b4` | 11 | 3.200 | 1,32 % | 51,01 % | 8 / 11 |
| 24 | `sglib___rbtree_add_recursive.constprop.0` | `0x101c6`–`0x101d0` | 4 | 8.224 | 1,23 % | 52,25 % | 3 / 4 |
| 25 | `benchmark_body` | `0x10692`–`0x106b8` | 11 | 2.720 | 1,12 % | 53,37 % | 6 / 11 |
| 26 | `sglib___rbtree_add_recursive.constprop.0` | `0x101f6`–`0x10200` | 5 | 5.888 | 1,10 % | 54,47 % | 0 / 5 |
| 27 | `sglib__rbtree_it_compute_current_elem` | `0x103f4`–`0x1040c` | 9 | 3.232 | 1,09 % | 55,56 % | 1 / 9 |
| 28 | `sglib__rbtree_it_compute_current_elem` | `0x10410`–`0x10422` | 9 | 3.232 | 1,09 % | 56,65 % | 3 / 9 |
| 29 | `benchmark_body` | `0x105f2`–`0x105f8` | 3 | 9.408 | 1,06 % | 57,70 % | 1 / 3 |
| 30 | `sglib___rbtree_add_recursive.constprop.0` | `0x101dc`–`0x101e2` | 3 | 9.184 | 1,03 % | 58,74 % | 0 / 3 |

### Block 1: `sglib___rbtree_add_recursive.constprop.0` (5,22 %)

17.408 Ausführungen × 8 Befehle = 139.264. Quelle: combined.c:116

```asm
 101b4:  lw       a5,0(a1)                         # Load
 101b6:  lw       a2,0(a3)                         # Load
 101b8:  addi     sp,sp,-32                        # Integer
 101ba:  sw       s0,24(sp)                        # Store
 101bc:  sw       ra,28(sp)                        # Store
 101be:  sub      a5,a5,a2                         # Integer
 101c0:  mv       s0,a0                            # Integer
 101c2:  bltz     a5,101d2 <sglib___rbtree_add_recursive.constprop.0+0x24> # Sprung
```

### Block 2: `benchmark_body` (4,10 %)

13.696 Ausführungen × 8 Befehle = 109.568. Quelle: combined.c:280

```asm
 10932:  slli     a1,a6,0x2                        # Integer
 10936:  slli     a3,a2,0x2                        # Integer
 1093a:  add      a7,s11,a1                        # Integer
 1093e:  add      a3,a3,s11                        # Integer
 10940:  lw       a7,0(a7)                         # Load
 10944:  lw       a3,0(a3)                         # Load
 10946:  addi     a4,a4,2                          # Integer
 10948:  blt      a7,a3,10978 <benchmark_body+0x468> # Sprung
```

### Block 3: `benchmark_body` (3,97 %)

13.248 Ausführungen × 8 Befehle = 105.984. Quelle: combined.c:280

```asm
 10964:  slli     a3,a4,0x2                        # Integer
 10968:  add      a3,a3,s11                        # Integer
 1096a:  lw       a2,0(a3)                         # Load
 1096c:  add      a1,a1,s11                        # Integer
 1096e:  mv       a6,a4                            # Integer
 10970:  sw       a2,0(a1)                         # Store
 10972:  sw       a7,0(a3)                         # Store
 10976:  j        10926 <benchmark_body+0x416>     # Sprung
```

### Block 4: `malloc_beebs` (2,88 %)

9.600 Ausführungen × 8 Befehle = 76.800. Quelle: beebsc.c:99–106

```asm
 10b54:  lui      a2,0x12                          # Integer
 10b56:  lw       a0,992(a2) # 123e0 <heap_ptr>    # Load
 10b5a:  lui      a3,0x12                          # Integer
 10b5c:  lw       a1,984(a3) # 123d8 <heap_requested> # Load
 10b60:  add      a4,a0,a5                         # Integer
 10b64:  andi     a6,a4,3                          # Integer
 10b68:  add      a5,a5,a1                         # Integer
 10b6a:  bnez     a6,10b82 <malloc_beebs+0x32>     # Sprung
```

### Block 5: `sglib_dllist_sort` (2,76 %)

12.288 Ausführungen × 6 Befehle = 73.728. Quelle: combined.c:59

```asm
 10328:  lw       a3,4(a3)                         # Load
 1032a:  addi     a2,a2,1                          # Integer
 1032c:  slt      a4,a2,a7                         # Integer
 10330:  snez     a6,a3                            # Integer
 10334:  and      a4,a4,a6                         # Integer
 10338:  bnez     a4,10328 <sglib_dllist_sort+0x1e> # Sprung
```

### Block 6: `sglib___rbtree_add_recursive.constprop.0` (2,61 %)

17.408 Ausführungen × 4 Befehle = 69.632. Quelle: combined.c:116

```asm
 101e4:  lw       ra,28(sp)                        # Load
 101e6:  lw       s0,24(sp)                        # Load
 101e8:  addi     sp,sp,32                         # Integer
 101ea:  ret                                       # Sprung
```

### Block 7: `sglib__rbtree_it_compute_current_elem` (2,51 %)

9.568 Ausführungen × 7 Befehle = 66.976. Quelle: combined.c:116

```asm
 10440:  addi     a3,a5,-1                         # Integer
 10444:  slli     a4,a3,0x10                       # Integer
 10448:  srai     a4,a4,0x10                       # Integer
 1044a:  add      a2,s1,a4                         # Integer
 1044e:  lh       a1,646(s1)                       # Load
 10452:  lbu      a2,4(a2)                         # Load
 10456:  bne      a1,a2,10464 <sglib__rbtree_it_compute_current_elem+0x70> # Sprung
```

### Block 8: `sglib___rbtree_add_recursive.constprop.0` (2,32 %)

20.608 Ausführungen × 3 Befehle = 61.824. Quelle: combined.c:116

```asm
 101ae:  lw       a3,0(a0)                         # Load
 101b0:  mv       a4,a1                            # Integer
 101b2:  beqz     a3,101ec <sglib___rbtree_add_recursive.constprop.0+0x3e> # Sprung
```

### Block 9: `sglib_dllist_sort` (2,00 %)

17.792 Ausführungen × 3 Befehle = 53.376. Quelle: combined.c:59

```asm
 10366:  lw       a2,0(a5)                         # Load
 10368:  lw       a3,0(a4)                         # Load
 1036a:  blt      a2,a3,103a6 <sglib_dllist_sort+0x9c> # Sprung
```

### Block 10: `benchmark_body` (1,94 %)

7.392 Ausführungen × 7 Befehle = 51.744. Quelle: combined.c:274

```asm
 108cc:  srai     t1,a5,0x1                        # Integer
 108d0:  slli     a6,t1,0x2                        # Integer
 108d4:  add      a6,a6,s11                        # Integer
 108d6:  lw       a7,0(a6)                         # Load
 108da:  slli     a5,a5,0x2                        # Integer
 108dc:  add      a5,a5,s11                        # Integer
 108de:  bge      a3,a7,108b6 <benchmark_body+0x3a6> # Sprung
```

### Block 11: `benchmark_body` (1,90 %)

12.672 Ausführungen × 4 Befehle = 50.688. Quelle: combined.c:280

```asm
 1097c:  slli     t1,a4,0x2                        # Integer
 10980:  add      t1,t1,s11                        # Integer
 10982:  lw       t1,0(t1)                         # Load
 10986:  blt      t1,a3,1098e <benchmark_body+0x47e> # Sprung
```

### Block 12: `benchmark_body` (1,85 %)

16.448 Ausführungen × 3 Befehle = 49.344. Quelle: combined.c:280

```asm
 10926:  slli     a4,a6,0x1                        # Integer
 1092a:  addi     a2,a4,1                          # Integer
 1092e:  bge      a2,a0,10912 <benchmark_body+0x402> # Sprung
```

### Block 13: `sglib_dllist_sort` (1,75 %)

9.344 Ausführungen × 5 Befehle = 46.720. Quelle: combined.c:59

```asm
 103a6:  sw       a5,0(a1)                         # Store
 103a8:  addi     a1,a5,4                          # Integer
 103ac:  lw       a5,4(a5)                         # Load
 103ae:  snez     a3,a5                            # Integer
 103b2:  bnez     a3,10366 <sglib_dllist_sort+0x5c> # Sprung
```

### Block 14: `benchmark_body` (1,68 %)

3.200 Ausführungen × 14 Befehle = 44.800. Quelle: combined.c:263–266

```asm
 10874:  addi     a2,a4,1                          # Integer
 10878:  slli     a4,a4,0x2                        # Integer
 1087a:  add      a4,a4,s11                        # Integer
 1087c:  lw       a6,0(a4)                         # Load
 10880:  mulh     a4,a2,a3                         # Integer
 10884:  lw       a1,36(sp)                        # Load
 10886:  add      a1,a1,a6                         # Integer
 10888:  sw       a1,36(sp)                        # Store
 1088a:  srai     a1,a2,0x1f                       # Integer
 1088e:  srai     a4,a4,0x4                        # Integer
 10890:  sub      a4,a4,a1                         # Integer
 10892:  mul      a4,a4,a0                         # Integer
 10896:  sub      a4,a2,a4                         # Integer
 1089a:  bne      a5,a4,10874 <benchmark_body+0x364> # Sprung
```

### Block 15: `benchmark_body` (1,66 %)

14.816 Ausführungen × 3 Befehle = 44.448. Quelle: combined.c:210

```asm
 10602:  lw       a4,0(a0)                         # Load
 10604:  addi     a0,a0,-4                         # Integer
 10606:  blt      a4,a7,10678 <benchmark_body+0x168> # Sprung
```

### Block 16: `benchmark_body` (1,60 %)

14.240 Ausführungen × 3 Befehle = 42.720. Quelle: combined.c:116

```asm
 109ce:  lw       a5,0(a4)                         # Load
 109d0:  sub      a5,s8,a5                         # Integer
 109d4:  bgez     a5,109c8 <benchmark_body+0x4b8>  # Sprung
```

### Block 17: `sglib_dllist_sort` (1,58 %)

8.448 Ausführungen × 5 Befehle = 42.240. Quelle: combined.c:59

```asm
 1036e:  sw       a4,0(a1)                         # Store
 10370:  addi     a1,a4,4                          # Integer
 10374:  lw       a4,4(a4)                         # Load
 10376:  snez     a3,a4                            # Integer
 1037a:  bnez     a3,10366 <sglib_dllist_sort+0x5c> # Sprung
```

### Block 18: `sglib_dllist_sort` (1,57 %)

7.008 Ausführungen × 6 Befehle = 42.048. Quelle: combined.c:59

```asm
 10348:  lw       a2,4(a2)                         # Load
 1034a:  addi     a6,a6,1                          # Integer
 1034c:  slt      a3,a6,a7                         # Integer
 10350:  snez     t1,a2                            # Integer
 10354:  and      a3,a3,t1                         # Integer
 10358:  bnez     a3,10348 <sglib_dllist_sort+0x3e> # Sprung
```

### Block 19: `benchmark_body` (1,56 %)

3.200 Ausführungen × 13 Befehle = 41.600. Quelle: combined.c:258–261

```asm
 1083c:  lw       a2,0(a3)                         # Load
 1083e:  addi     a4,a5,1                          # Integer
 10842:  slli     a5,a5,0x2                        # Integer
 10844:  add      a5,a5,s11                        # Integer
 10846:  sw       a2,0(a5)                         # Store
 10848:  mulh     a5,a4,a1                         # Integer
 1084c:  srai     a2,a4,0x1f                       # Integer
 10850:  addi     a3,a3,4                          # Integer
 10852:  srai     a5,a5,0x4                        # Integer
 10854:  sub      a5,a5,a2                         # Integer
 10856:  mul      a2,a5,a0                         # Integer
 1085a:  sub      a5,a4,a2                         # Integer
 1085e:  beq      a4,a2,108f0 <benchmark_body+0x3e0> # Sprung
```

### Block 20: `sglib__rbtree_it_compute_current_elem` (1,44 %)

9.600 Ausführungen × 4 Befehle = 38.400. Quelle: combined.c:116

```asm
 10424:  add      s3,s1,a3                         # Integer
 10428:  lbu      a4,4(s3)                         # Load
 1042c:  mv       s5,a5                            # Integer
 1042e:  bgeu     s7,a4,1047e <sglib__rbtree_it_compute_current_elem+0x8a> # Sprung
```

### Block 21: `malloc_beebs` (1,44 %)

9.600 Ausführungen × 4 Befehle = 38.400. Quelle: beebsc.c:101–118

```asm
 10b6e:  lui      a1,0x12                          # Integer
 10b70:  lw       a1,988(a1) # 123dc <heap_end>    # Load
 10b74:  sw       a5,984(a3)                       # Store
 10b78:  bltu     a1,a4,10b9a <malloc_beebs+0x4a>  # Sprung
```

### Block 22: `sglib___rbtree_add_recursive.constprop.0` (1,38 %)

9.184 Ausführungen × 4 Befehle = 36.736. Quelle: combined.c:116

```asm
 101d2:  addi     a0,a3,8                          # Integer
 101d6:  mv       a1,a4                            # Integer
 101d8:  sw       a3,12(sp)                        # Store
 101da:  jal      101ae <sglib___rbtree_add_recursive.constprop.0> # Sprung
```

### Block 23: `benchmark_body` (1,32 %)

3.200 Ausführungen × 11 Befehle = 35.200. Quelle: combined.c:85–239

```asm
 10796:  lw       s9,0(s6)                         # Load
 1079a:  mulhu    a5,s9,a2                         # Integer
 1079e:  srli     a5,a5,0x4                        # Integer
 107a0:  slli     s8,a5,0x2                        # Integer
 107a4:  add      s8,s8,a5                         # Integer
 107a6:  slli     s8,s8,0x2                        # Integer
 107a8:  sub      s8,s9,s8                         # Integer
 107ac:  slli     s8,s8,0x2                        # Integer
 107ae:  add      s8,s8,s1                         # Integer
 107b0:  lw       a5,0(s8)                         # Load
 107b4:  bnez     a5,107bc <benchmark_body+0x2ac>  # Sprung
```

### Block 24: `sglib___rbtree_add_recursive.constprop.0` (1,23 %)

8.224 Ausführungen × 4 Befehle = 32.896. Quelle: combined.c:116

```asm
 101c6:  seqz     a5,a5                            # Integer
 101ca:  sltu     a2,a1,a3                         # Integer
 101ce:  and      a5,a5,a2                         # Integer
 101d0:  beqz     a5,10244 <sglib___rbtree_add_recursive.constprop.0+0x96> # Sprung
```

### Block 25: `benchmark_body` (1,12 %)

2.720 Ausführungen × 11 Befehle = 29.920. Quelle: combined.c:210

```asm
 10692:  slli     a0,a3,0x2                        # Integer
 10696:  add      t4,s7,a0                         # Integer
 1069a:  slli     a4,a5,0x2                        # Integer
 1069e:  lw       a7,0(t4)                         # Load
 106a2:  add      a4,a4,s7                         # Integer
 106a4:  lw       t5,0(a4)                         # Load
 106a8:  sw       a7,0(a4)                         # Store
 106ac:  addi     a7,a5,2                          # Integer
 106b0:  sw       t5,0(t4)                         # Store
 106b4:  addi     a4,a5,1                          # Integer
 106b8:  blt      a7,a3,106c6 <benchmark_body+0x1b6> # Sprung
```

### Block 26: `sglib___rbtree_add_recursive.constprop.0` (1,10 %)

5.888 Ausführungen × 5 Befehle = 29.440. Quelle: combined.c:116

```asm
 101f6:  lw       a5,0(s0)                         # Load
 101f8:  lw       a4,8(a5)                         # Load
 101fa:  lw       a3,12(a5)                        # Load
 101fc:  lbu      a2,4(a4)                         # Load
 10200:  beqz     a3,1020c <sglib___rbtree_add_recursive.constprop.0+0x5e> # Sprung
```

### Block 27: `sglib__rbtree_it_compute_current_elem` (1,09 %)

3.232 Ausführungen × 9 Befehle = 29.088. Quelle: combined.c:116

```asm
 103f4:  addi     sp,sp,-48                        # Integer
 103f6:  lh       a5,644(a0)                       # Load
 103fa:  sw       s2,32(sp)                        # Store
 103fc:  sw       s4,24(sp)                        # Store
 103fe:  sw       ra,44(sp)                        # Store
 10400:  sw       zero,0(a0)                       # Store
 10404:  lw       s2,648(a0)                       # Load
 10408:  lw       s4,652(a0)                       # Load
 1040c:  blez     a5,10474 <sglib__rbtree_it_compute_current_elem+0x80> # Sprung
```

### Block 28: `sglib__rbtree_it_compute_current_elem` (1,09 %)

3.232 Ausführungen × 9 Befehle = 29.088. Quelle: combined.c:116

```asm
 10410:  sw       s1,36(sp)                        # Store
 10412:  sw       s7,12(sp)                        # Store
 10414:  sw       s0,40(sp)                        # Store
 10416:  sw       s3,28(sp)                        # Store
 10418:  sw       s5,20(sp)                        # Store
 1041a:  sw       s6,16(sp)                        # Store
 1041c:  mv       s1,a0                            # Integer
 1041e:  addi     a3,a5,-1                         # Integer
 10422:  li       s7,1                             # Integer
```

### Block 29: `benchmark_body` (1,06 %)

9.408 Ausführungen × 3 Befehle = 28.224. Quelle: combined.c:210

```asm
 105f2:  lw       t4,0(a4)                         # Load
 105f6:  addi     a4,a4,4                          # Integer
 105f8:  bge      a7,t4,105ec <benchmark_body+0xdc> # Sprung
```

### Block 30: `sglib___rbtree_add_recursive.constprop.0` (1,03 %)

9.184 Ausführungen × 3 Befehle = 27.552. Quelle: combined.c:116

```asm
 101dc:  lw       a3,12(sp)                        # Load
 101de:  lbu      a5,4(a3)                         # Load
 101e2:  beqz     a5,101f6 <sglib___rbtree_add_recursive.constprop.0+0x48> # Sprung
```
