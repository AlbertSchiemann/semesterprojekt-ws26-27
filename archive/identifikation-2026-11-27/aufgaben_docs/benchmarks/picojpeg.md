# picojpeg

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 3.372.528 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 510.370 | 370.676 | 15,13 % | 15,13 % |
| `add` | Integer | 293.352 | 262.121 | 8,70 % | 23,83 % |
| `slli` | Integer | 249.915 | 199.933 | 7,41 % | 31,24 % |
| `srli` | Integer | 245.154 | 210.984 | 7,27 % | 38,51 % |
| `mv` | Integer | 218.584 | 218.581 | 6,48 % | 44,99 % |
| `sh` | Store | 205.446 | 0 | 6,09 % | 51,08 % |
| `lbu` | Load | 172.519 | 0 | 5,12 % | 56,20 % |
| `sb` | Store | 170.449 | 0 | 5,05 % | 61,25 % |
| `bne` | Sprung | 135.351 | 0 | 4,01 % | 65,27 % |
| `lh` | Load | 129.792 | 0 | 3,85 % | 69,12 % |
| `bgeu` | Sprung | 117.814 | 0 | 3,49 % | 72,61 % |
| `sub` | Integer | 108.689 | 8.114 | 3,22 % | 75,83 % |
| `mul` | Integer | 105.528 | 0 | 3,13 % | 78,96 % |
| `or` | Integer | 105.438 | 19.644 | 3,13 % | 82,09 % |
| `lw` | Load | 65.053 | 63.123 | 1,93 % | 84,02 % |
| `lb` | Load | 63.504 | 0 | 1,88 % | 85,90 % |
| `sw` | Store | 60.415 | 58.631 | 1,79 % | 87,69 % |
| `lhu` | Load | 59.724 | 0 | 1,77 % | 89,46 % |
| `srai` | Integer | 54.428 | 22.752 | 1,61 % | 91,07 % |
| `andi` | Integer | 45.880 | 1.105 | 1,36 % | 92,44 % |
| `li` | Integer | 44.503 | 29.033 | 1,32 % | 93,75 % |
| `bnez` | Sprung | 29.725 | 12.990 | 0,88 % | 94,64 % |
| `beqz` | Sprung | 25.633 | 23.081 | 0,76 % | 95,40 % |
| `ret` | Sprung | 24.392 | 24.392 | 0,72 % | 96,12 % |
| `jal` | Sprung | 24.371 | 21.395 | 0,72 % | 96,84 % |
| `beq` | Sprung | 17.943 | 0 | 0,53 % | 97,37 % |
| `j` | Sprung | 17.814 | 17.478 | 0,53 % | 97,90 % |
| `and` | Integer | 12.481 | 12.481 | 0,37 % | 98,27 % |
| `seqz` | Integer | 12.464 | 0 | 0,37 % | 98,64 % |
| `snez` | Integer | 9.072 | 0 | 0,27 % | 98,91 % |
| `sltu` | Integer | 9.036 | 0 | 0,27 % | 99,18 % |
| `bltu` | Sprung | 7.899 | 0 | 0,23 % | 99,41 % |
| `lui` | Integer | 7.493 | 7.487 | 0,22 % | 99,64 % |
| `sll` | Integer | 6.637 | 0 | 0,20 % | 99,83 % |
| `sra` | Integer | 2.562 | 0 | 0,08 % | 99,91 % |
| `not` | Integer | 1.338 | 0 | 0,04 % | 99,95 % |
| `jr` | Sprung | 1.008 | 1.008 | 0,03 % | 99,98 % |
| `blt` | Sprung | 703 | 0 | 0,02 % | 100,00 % |
| `jalr` | Sprung | 23 | 22 | 0,00 % | 100,00 % |
| `xor` | Integer | 18 | 0 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 2.042.948 | 60,58 % |
| Load | 490.592 | 14,55 % |
| Store | 436.310 | 12,94 % |
| Sprung | 402.678 | 11,94 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `pjpeg_decode_mcu` | 2.768.442 | 82,09 % |
| `huffDecode` | 256.626 | 7,61 % |
| `getBit` | 103.032 | 3,06 % |
| `getBits` | 66.318 | 1,97 % |
| `getChar` | 51.606 | 1,53 % |
| `getOctet` | 51.348 | 1,52 % |
| `getBits.constprop.0` | 36.816 | 1,09 % |
| `processMarkers` | 29.130 | 0,86 % |

## 3. Hot Blocks (24 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `pjpeg_decode_mcu` | `0x11886`–`0x11894` | 6 | 60.174 | 10,71 % | 10,71 % | 3 / 6 |
| 2 | `pjpeg_decode_mcu` | `0x11926`–`0x11944` | 12 | 21.504 | 7,65 % | 18,36 % | 9 / 12 |
| 3 | `pjpeg_decode_mcu` | `0x1217e`–`0x1219c` | 12 | 21.504 | 7,65 % | 26,01 % | 9 / 12 |
| 4 | `pjpeg_decode_mcu` | `0x118fa`–`0x11916` | 11 | 21.504 | 7,01 % | 33,02 % | 8 / 11 |
| 5 | `pjpeg_decode_mcu` | `0x121ac`–`0x121c8` | 11 | 21.504 | 7,01 % | 40,04 % | 8 / 11 |
| 6 | `pjpeg_decode_mcu` | `0x11798`–`0x117b0` | 9 | 21.504 | 5,74 % | 45,77 % | 4 / 9 |
| 7 | `pjpeg_decode_mcu` | `0x11444`–`0x11534` | 74 | 2.496 | 5,48 % | 51,25 % | 73 / 74 |
| 8 | `pjpeg_decode_mcu` | `0x11274`–`0x112ac` | 15 | 8.064 | 3,59 % | 54,84 % | 6 / 15 |
| 9 | `pjpeg_decode_mcu` | `0x1140e`–`0x11442` | 15 | 8.064 | 3,59 % | 58,42 % | 6 / 15 |
| 10 | `pjpeg_decode_mcu` | `0x113e8`–`0x1140a` | 10 | 8.064 | 2,39 % | 60,82 % | 1 / 10 |
| 11 | `pjpeg_decode_mcu` | `0x11252`–`0x11270` | 9 | 8.064 | 2,15 % | 62,97 % | 1 / 9 |
| 12 | `huffDecode` | `0x10ba8`–`0x10bc0` | 8 | 9.036 | 2,14 % | 65,11 % | 6 / 8 |
| 13 | `pjpeg_decode_mcu` | `0x11954`–`0x1195a` | 3 | 21.504 | 1,91 % | 67,02 % | 1 / 3 |
| 14 | `pjpeg_decode_mcu` | `0x121d8`–`0x121de` | 3 | 21.504 | 1,91 % | 68,94 % | 1 / 3 |
| 15 | `huffDecode` | `0x10b84`–`0x10ba0` | 14 | 3.906 | 1,62 % | 70,56 % | 5 / 14 |
| 16 | `pjpeg_decode_mcu` | `0x112b0`–`0x112bc` | 7 | 7.392 | 1,53 % | 72,09 % | 6 / 7 |
| 17 | `getBit` | `0x10b48`–`0x10b56` | 6 | 7.980 | 1,42 % | 73,51 % | 3 / 6 |
| 18 | `huffDecode` | `0x10bea`–`0x10c08` | 11 | 3.906 | 1,27 % | 74,79 % | 7 / 11 |
| 19 | `pjpeg_decode_mcu` | `0x11186`–`0x1124e` | 61 | 672 | 1,22 % | 76,00 % | 60 / 61 |
| 20 | `huffDecode` | `0x10bd6`–`0x10be8` | 10 | 3.906 | 1,16 % | 77,16 % | 1 / 10 |
| 21 | `pjpeg_decode_mcu` | `0x113b2`–`0x113c6` | 7 | 5.568 | 1,16 % | 78,32 % | 6 / 7 |
| 22 | `pjpeg_decode_mcu` | `0x113da`–`0x113e6` | 7 | 5.568 | 1,16 % | 79,47 % | 7 / 7 |
| 23 | `getChar` | `0x10994`–`0x109b2` | 11 | 3.426 | 1,12 % | 80,59 % | 5 / 11 |
| 24 | `getBit` | `0x10b3a`–`0x10b46` | 4 | 9.036 | 1,07 % | 81,66 % | 1 / 4 |

### Block 1: `pjpeg_decode_mcu` (10,71 %)

60.174 Ausführungen × 6 Befehle = 361.044. Quelle: libpicojpeg.c:2433–2434

```asm
 11886:  lb       a5,0(s6)                         # Load
 1188a:  addi     s6,s6,1                          # Integer
 1188c:  slli     a5,a5,0x1                        # Integer
 1188e:  add      a5,a5,s0                         # Integer
 11890:  sh       zero,0(a5)                       # Store
 11894:  bne      a4,s6,11886 <pjpeg_decode_mcu+0x906> # Sprung
```

### Block 2: `pjpeg_decode_mcu` (7,65 %)

21.504 Ausführungen × 12 Befehle = 258.048. Quelle: libpicojpeg.c:1599–1899

```asm
 11926:  mul      a5,t3,a6                         # Integer
 1192a:  sb       t4,0(a2)                         # Store
 1192e:  lbu      t4,0(a3)                         # Load
 11932:  addi     t3,t3,-227                       # Integer
 11936:  addi     a2,a2,1                          # Integer
 11938:  srli     a5,a5,0x8                        # Integer
 1193a:  add      a5,a5,t3                         # Integer
 1193c:  add      a5,a5,t4                         # Integer
 1193e:  slli     a5,a5,0x10                       # Integer
 11940:  srli     a5,a5,0x10                       # Integer
 11942:  mv       t3,a5                            # Integer
 11944:  bgeu     a0,a5,11954 <pjpeg_decode_mcu+0x9d4> # Sprung
```

### Block 3: `pjpeg_decode_mcu` (7,65 %)

21.504 Ausführungen × 12 Befehle = 258.048. Quelle: libpicojpeg.c:1599–1920

```asm
 1217e:  lbu      a5,0(a0)                         # Load
 12182:  lbu      t4,0(a1)                         # Load
 12186:  addi     a0,a0,2                          # Integer
 12188:  mul      a4,a5,t3                         # Integer
 1218c:  addi     t5,a5,-179                       # Integer
 12190:  srli     a4,a4,0x8                        # Integer
 12192:  add      a4,a4,t5                         # Integer
 12194:  add      a4,a4,t4                         # Integer
 12196:  slli     a4,a4,0x10                       # Integer
 12198:  srli     a4,a4,0x10                       # Integer
 1219a:  mv       t4,a4                            # Integer
 1219c:  bgeu     a6,a4,121ac <pjpeg_decode_mcu+0x122c> # Sprung
```

### Block 4: `pjpeg_decode_mcu` (7,01 %)

21.504 Ausführungen × 11 Befehle = 236.544. Quelle: libpicojpeg.c:1616–1895

```asm
 118fa:  lbu      t3,0(a1)                         # Load
 118fe:  lbu      t4,0(a2)                         # Load
 11902:  addi     a1,a1,2                          # Integer
 11904:  mul      a5,t3,t1                         # Integer
 11908:  srli     a5,a5,0x8                        # Integer
 1190a:  sub      a5,a7,a5                         # Integer
 1190e:  add      a5,a5,t4                         # Integer
 11910:  slli     a5,a5,0x10                       # Integer
 11912:  srli     a5,a5,0x10                       # Integer
 11914:  mv       t4,a5                            # Integer
 11916:  bgeu     a0,a5,11926 <pjpeg_decode_mcu+0x9a6> # Sprung
```

### Block 5: `pjpeg_decode_mcu` (7,01 %)

21.504 Ausführungen × 11 Befehle = 236.544. Quelle: libpicojpeg.c:1616–1924

```asm
 121ac:  mul      a5,a5,t1                         # Integer
 121b0:  lbu      a4,0(a2)                         # Load
 121b4:  sb       t4,0(a1)                         # Store
 121b8:  addi     a1,a1,1                          # Integer
 121ba:  srli     a5,a5,0x8                        # Integer
 121bc:  sub      a5,a7,a5                         # Integer
 121c0:  add      a5,a5,a4                         # Integer
 121c2:  slli     a5,a5,0x10                       # Integer
 121c4:  srli     a5,a5,0x10                       # Integer
 121c6:  mv       a4,a5                            # Integer
 121c8:  bgeu     a6,a5,121d8 <pjpeg_decode_mcu+0x1258> # Sprung
```

### Block 6: `pjpeg_decode_mcu` (5,74 %)

21.504 Ausführungen × 9 Befehle = 193.536. Quelle: libpicojpeg.c:1870–1876

```asm
 11798:  lhu      a4,0(a5)                         # Load
 1179c:  addi     a5,a5,2                          # Integer
 1179e:  addi     a3,a3,1                          # Integer
 117a0:  sb       a4,-1(a3)                        # Store
 117a4:  sb       a4,0(a2)                         # Store
 117a8:  sb       a4,0(a1)                         # Store
 117ac:  addi     a2,a2,1                          # Integer
 117ae:  addi     a1,a1,1                          # Integer
 117b0:  bne      a5,t5,11798 <pjpeg_decode_mcu+0x818> # Sprung
```

### Block 7: `pjpeg_decode_mcu` (5,48 %)

2.496 Ausführungen × 74 Befehle = 184.704. Quelle: libpicojpeg.c:1390–1581

```asm
 11444:  add      a7,a4,a6                         # Integer
 11448:  add      t2,a1,a0                         # Integer
 1144c:  sub      a4,a6,a4                         # Integer
 11450:  sub      a5,t2,a7                         # Integer
 11454:  add      t2,t2,a7                         # Integer
 11456:  sub      a7,a0,a1                         # Integer
 1145a:  slli     a5,a5,0x10                       # Integer
 1145c:  sub      a0,a4,a0                         # Integer
 11460:  slli     a7,a7,0x10                       # Integer
 11462:  add      a1,a1,a0                         # Integer
 11464:  srai     a5,a5,0x10                       # Integer
 11466:  srai     a7,a7,0x10                       # Integer
 1146a:  slli     a0,a1,0x10                       # Integer
 1146e:  slli     a6,a4,0x10                       # Integer
 11472:  mul      a5,a5,s8                         # Integer
 11476:  sub      s5,t3,t4                         # Integer
 1147a:  srai     a0,a0,0x10                       # Integer
 1147c:  srai     a6,a6,0x10                       # Integer
 11480:  slli     s5,s5,0x10                       # Integer
 11482:  srai     s5,s5,0x10                       # Integer
 11486:  add      t4,t4,t3                         # Integer
 11488:  mul      a7,a7,s10                        # Integer
 1148c:  add      t0,t1,a2                         # Integer
 11490:  add      a4,t4,t0                         # Integer
 11494:  sub      a2,a2,t1                         # Integer
 11498:  slli     t3,t2,0x10                       # Integer
 1149c:  slli     a4,a4,0x10                       # Integer
 1149e:  addi     a5,a5,128                        # Integer
 114a2:  mul      a0,a0,s11                        # Integer
 114a6:  sub      a1,a2,t4                         # Integer
 114aa:  sub      s7,t0,t4                         # Integer
 114ae:  addi     a7,a7,128                        # Integer
 114b2:  add      a2,a2,t4                         # Integer
 114b4:  srai     a5,a5,0x8                        # Integer
 114b6:  srai     t4,a7,0x8                        # Integer
 114ba:  mul      a6,a6,s9                         # Integer
 114be:  srai     t3,t3,0x10                       # Integer
 114c2:  srai     a4,a4,0x10                       # Integer
 114c4:  sub      t0,a5,t4                         # Integer
 114c8:  add      t1,t3,a4                         # Integer
 114cc:  addi     a5,a0,128                        # Integer
 114d0:  srai     a5,a5,0x8                        # Integer
 114d2:  mul      s5,s5,s8                         # Integer
 114d6:  add      t0,t0,t2                         # Integer
 114d8:  sub      t4,t4,t2                         # Integer
 114dc:  addi     a6,a6,128                        # Integer
 114e0:  srai     a6,a6,0x8                        # Integer
 114e4:  addi     t1,t1,64                         # Integer
 114e8:  add      t0,t0,a5                         # Integer
 114ea:  sub      t4,t4,a5                         # Integer
 114ee:  srli     t1,t1,0x7                        # Integer
 114f2:  sub      a5,a5,a6                         # Integer
 114f6:  addi     a6,s5,128                        # Integer
 114fa:  addi     t1,t1,128                        # Integer
 114fe:  srai     a6,a6,0x8                        # Integer
 11502:  slli     a0,t1,0x10                       # Integer
 11506:  add      a5,a5,t0                         # Integer
 11508:  add      a1,a1,a6                         # Integer
 1150a:  sub      a2,a2,a6                         # Integer
 1150e:  slli     t4,t4,0x10                       # Integer
... 14 weitere Befehle, siehe results/picojpeg/hot_blocks.txt
```

### Block 8: `pjpeg_decode_mcu` (3,59 %)

8.064 Ausführungen × 15 Befehle = 120.960. Quelle: libpicojpeg.c:1447–1451

```asm
 11274:  lh       t1,2(a4)                         # Load
 11278:  lh       t4,4(a4)                         # Load
 1127c:  lh       s5,6(a4)                         # Load
 11280:  lh       t6,8(a4)                         # Load
 11284:  lh       t3,10(a4)                        # Load
 11288:  or       a5,t1,t4                         # Integer
 1128c:  lh       t2,12(a4)                        # Load
 11290:  or       a5,s5,a5                         # Integer
 11294:  lh       t0,14(a4)                        # Load
 11298:  or       a5,t6,a5                         # Integer
 1129c:  or       a5,t3,a5                         # Integer
 112a0:  or       a5,t2,a5                         # Integer
 112a4:  or       a5,t0,a5                         # Integer
 112a8:  lh       a2,0(a4)                         # Load
 112ac:  bnez     a5,11186 <pjpeg_decode_mcu+0x206> # Sprung
```

### Block 9: `pjpeg_decode_mcu` (3,59 %)

8.064 Ausführungen × 15 Befehle = 120.960. Quelle: libpicojpeg.c:1525–1529

```asm
 1140e:  lh       a0,16(a3)                        # Load
 11412:  lh       t3,32(a3)                        # Load
 11416:  lh       a4,48(a3)                        # Load
 1141a:  lh       t1,64(a3)                        # Load
 1141e:  lh       a6,80(a3)                        # Load
 11422:  or       a5,t3,a0                         # Integer
 11426:  lh       t4,96(a3)                        # Load
 1142a:  or       a5,a5,a4                         # Integer
 1142c:  lh       a1,112(a3)                       # Load
 11430:  or       a5,t1,a5                         # Integer
 11434:  or       a5,a6,a5                         # Integer
 11438:  or       a5,t4,a5                         # Integer
 1143c:  or       a5,a5,a1                         # Integer
 1143e:  lh       a2,0(a3)                         # Load
 11442:  beqz     a5,113b2 <pjpeg_decode_mcu+0x432> # Sprung
```

### Block 10: `pjpeg_decode_mcu` (2,39 %)

8.064 Ausführungen × 10 Befehle = 80.640. Quelle: libpicojpeg.c:1523–1591

```asm
 113e8:  sh       t1,0(a3)                         # Store
 113ec:  sh       a7,16(a3)                        # Store
 113f0:  sh       a6,32(a3)                        # Store
 113f4:  sh       a0,48(a3)                        # Store
 113f8:  sh       a5,64(a3)                        # Store
 113fc:  sh       a2,80(a3)                        # Store
 11400:  sh       a1,96(a3)                        # Store
 11404:  sh       a4,112(a3)                       # Store
 11408:  addi     a3,a3,2                          # Integer
 1140a:  beq      a3,s6,1168a <pjpeg_decode_mcu+0x70a> # Sprung
```

### Block 11: `pjpeg_decode_mcu` (2,15 %)

8.064 Ausführungen × 9 Befehle = 72.576. Quelle: libpicojpeg.c:1445–1512

```asm
 11252:  sh       a3,2(a4)                         # Store
 11256:  sh       t1,4(a4)                         # Store
 1125a:  sh       s5,6(a4)                         # Store
 1125e:  sh       a5,8(a4)                         # Store
 11262:  sh       t4,10(a4)                        # Store
 11266:  sh       t2,12(a4)                        # Store
 1126a:  sh       a2,14(a4)                        # Store
 1126e:  addi     a4,a4,16                         # Integer
 11270:  beq      a4,t5,11396 <pjpeg_decode_mcu+0x416> # Sprung
```

### Block 12: `huffDecode` (2,14 %)

9.036 Ausführungen × 8 Befehle = 72.288. Quelle: libpicojpeg.c:512–517

```asm
 10ba8:  lhu      a5,0(s4)                         # Load
 10bac:  slli     s5,a0,0x1                        # Integer
 10bb0:  sltu     a4,a5,a0                         # Integer
 10bb4:  add      a5,a5,s0                         # Integer
 10bb6:  seqz     a4,a4                            # Integer
 10bba:  snez     a5,a5                            # Integer
 10bbe:  and      a5,a5,a4                         # Integer
 10bc0:  bnez     a5,10bea <huffDecode+0x66>       # Sprung
```

### Block 13: `pjpeg_decode_mcu` (1,91 %)

21.504 Ausführungen × 3 Befehle = 64.512. Quelle: libpicojpeg.c:1890–1901

```asm
 11954:  sb       t3,0(a3)                         # Store
 11958:  addi     a3,a3,1                          # Integer
 1195a:  bne      a3,a4,118fa <pjpeg_decode_mcu+0x97a> # Sprung
```

### Block 14: `pjpeg_decode_mcu` (1,91 %)

21.504 Ausführungen × 3 Befehle = 64.512. Quelle: libpicojpeg.c:1915–1926

```asm
 121d8:  sb       a4,0(a2)                         # Store
 121dc:  addi     a2,a2,1                          # Integer
 121de:  bne      a2,a3,1217e <pjpeg_decode_mcu+0x11fe> # Sprung
```

### Block 15: `huffDecode` (1,62 %)

3.906 Ausführungen × 14 Befehle = 54.684. Quelle: libpicojpeg.c:497–513

```asm
 10b84:  addi     sp,sp,-32                        # Integer
 10b86:  sw       s0,24(sp)                        # Store
 10b88:  sw       s1,20(sp)                        # Store
 10b8a:  lui      s0,0xffff0                       # Integer
 10b8c:  mv       s1,a0                            # Integer
 10b8e:  sw       s2,16(sp)                        # Store
 10b90:  sw       s3,12(sp)                        # Store
 10b92:  sw       s4,8(sp)                         # Store
 10b94:  sw       s6,0(sp)                         # Store
 10b96:  sw       ra,28(sp)                        # Store
 10b98:  sw       s5,4(sp)                         # Store
 10b9a:  mv       s6,a1                            # Integer
 10b9c:  addi     s4,s1,32                         # Integer
 10ba0:  jal      10b3a <getBit>                   # Sprung
```

### Block 16: `pjpeg_decode_mcu` (1,53 %)

7.392 Ausführungen × 7 Befehle = 51.744. Quelle: libpicojpeg.c:1453–1458

```asm
 112b0:  mv       a3,a2                            # Integer
 112b2:  mv       t1,a2                            # Integer
 112b4:  mv       s5,a2                            # Integer
 112b6:  mv       a5,a2                            # Integer
 112b8:  mv       t4,a2                            # Integer
 112ba:  mv       t2,a2                            # Integer
 112bc:  j        11252 <pjpeg_decode_mcu+0x2d2>   # Sprung
```

### Block 17: `getBit` (1,42 %)

7.980 Ausführungen × 6 Befehle = 47.880. Quelle: libpicojpeg.c:393–397

```asm
 10b48:  addi     a5,a5,-1                         # Integer
 10b4a:  slli     a0,a0,0x1                        # Integer
 10b4c:  sh       a0,-1678(gp) # 14182 <gBitBuf>   # Store
 10b50:  sb       a5,-1680(gp) # 14180 <gBitsLeft> # Store
 10b54:  mv       a0,a2                            # Integer
 10b56:  ret                                       # Sprung
```

### Block 18: `huffDecode` (1,27 %)

3.906 Ausführungen × 11 Befehle = 42.966. Quelle: libpicojpeg.c:521–524

```asm
 10bea:  add      a5,s1,s3                         # Integer
 10bee:  slli     s3,s3,0x1                        # Integer
 10bf0:  lbu      a5,64(a5)                        # Load
 10bf4:  add      s1,s1,s3                         # Integer
 10bf6:  lhu      a4,0(s1)                         # Load
 10bfa:  add      a5,a5,a0                         # Integer
 10bfc:  sub      a5,a5,a4                         # Integer
 10bfe:  zext.b   a5,a5                            # Integer
 10c02:  add      a5,a5,s6                         # Integer
 10c04:  lbu      a0,0(a5)                         # Load
 10c08:  j        10bd6 <huffDecode+0x52>          # Sprung
```

### Block 19: `pjpeg_decode_mcu` (1,22 %)

672 Ausführungen × 61 Befehle = 40.992. Quelle: libpicojpeg.c:1390–1509

```asm
 11186:  sub      s6,t1,t0                         # Integer
 1118a:  slli     s6,s6,0x10                       # Integer
 1118c:  srai     s6,s6,0x10                       # Integer
 11190:  mul      s6,s6,a6                         # Integer
 11194:  sub      a5,t3,s5                         # Integer
 11198:  sub      s7,a5,t1                         # Integer
 1119c:  add      t3,t3,s5                         # Integer
 1119e:  add      t1,t1,t0                         # Integer
 111a0:  add      s7,s7,t0                         # Integer
 111a2:  sub      s5,t1,t3                         # Integer
 111a6:  slli     a3,a5,0x10                       # Integer
 111aa:  add      t3,t3,t1                         # Integer
 111ac:  add      a5,t4,t2                         # Integer
 111b0:  add      t1,a2,t6                         # Integer
 111b4:  slli     s7,s7,0x10                       # Integer
 111b6:  sub      t0,t4,t2                         # Integer
 111ba:  srai     s7,s7,0x10                       # Integer
 111be:  sub      t4,a2,t6                         # Integer
 111c2:  slli     s5,s5,0x10                       # Integer
 111c4:  add      a2,t1,a5                         # Integer
 111c8:  sub      t6,t4,a5                         # Integer
 111cc:  sub      t1,t1,a5                         # Integer
 111d0:  srai     a3,a3,0x10                       # Integer
 111d2:  add      t4,t4,a5                         # Integer
 111d4:  mul      s7,s7,a7                         # Integer
 111d8:  add      a5,t3,a2                         # Integer
 111dc:  srai     s5,s5,0x10                       # Integer
 111e0:  sh       a5,0(a4)                         # Store
 111e4:  slli     t0,t0,0x10                       # Integer
 111e6:  addi     s6,s6,128                        # Integer
 111ea:  srai     s6,s6,0x8                        # Integer
 111ee:  mul      a5,a3,a0                         # Integer
 111f2:  srai     t0,t0,0x10                       # Integer
 111f6:  sub      t2,t3,s6                         # Integer
 111fa:  sub      a3,s6,t3                         # Integer
 111fe:  addi     s7,s7,128                        # Integer
 11202:  sub      a2,a2,t3                         # Integer
 11206:  srai     t3,s7,0x8                        # Integer
 1120a:  mul      s5,s5,a1                         # Integer
 1120e:  add      t2,t2,t3                         # Integer
 11210:  slli     a2,a2,0x10                       # Integer
 11212:  addi     a5,a5,128                        # Integer
 11216:  srai     a5,a5,0x8                        # Integer
 11218:  sub      a5,t3,a5                         # Integer
 1121c:  srai     a2,a2,0x10                       # Integer
 1121e:  mul      s6,t0,a1                         # Integer
 11222:  addi     t0,s5,128                        # Integer
 11226:  srai     t0,t0,0x8                        # Integer
 1122a:  add      t0,t0,t2                         # Integer
 1122c:  add      a5,a5,t0                         # Integer
 1122e:  sub      s5,t1,a5                         # Integer
 11232:  add      a5,a5,t1                         # Integer
 11234:  addi     t1,s6,128                        # Integer
 11238:  srai     t1,t1,0x8                        # Integer
 1123c:  add      t6,t6,t1                         # Integer
 1123e:  sub      t4,t4,t1                         # Integer
 11242:  add      a3,a3,t6                         # Integer
 11244:  add      t1,t0,t4                         # Integer
 11248:  sub      a3,a3,t3                         # Integer
 1124c:  add      t2,t2,t6                         # Integer
... 1 weitere Befehle, siehe results/picojpeg/hot_blocks.txt
```

### Block 20: `huffDecode` (1,16 %)

3.906 Ausführungen × 10 Befehle = 39.060. Quelle: libpicojpeg.c:525

```asm
 10bd6:  lw       ra,28(sp)                        # Load
 10bd8:  lw       s0,24(sp)                        # Load
 10bda:  lw       s1,20(sp)                        # Load
 10bdc:  lw       s2,16(sp)                        # Load
 10bde:  lw       s3,12(sp)                        # Load
 10be0:  lw       s4,8(sp)                         # Load
 10be2:  lw       s5,4(sp)                         # Load
 10be4:  lw       s6,0(sp)                         # Load
 10be6:  addi     sp,sp,32                         # Integer
 10be8:  ret                                       # Sprung
```

### Block 21: `pjpeg_decode_mcu` (1,16 %)

5.568 Ausführungen × 7 Befehle = 38.976. Quelle: libpicojpeg.c:1428–1529

```asm
 113b2:  addi     a4,a2,64                         # Integer
 113b6:  srli     a4,a4,0x7                        # Integer
 113b8:  addi     a4,a4,128                        # Integer
 113bc:  slli     a5,a4,0x10                       # Integer
 113c0:  srli     a5,a5,0x10                       # Integer
 113c2:  zext.b   a4,a4                            # Integer
 113c6:  bgeu     t6,a5,113da <pjpeg_decode_mcu+0x45a> # Sprung
```

### Block 22: `pjpeg_decode_mcu` (1,16 %)

5.568 Ausführungen × 7 Befehle = 38.976. Quelle: libpicojpeg.c:1530

```asm
 113da:  mv       t1,a4                            # Integer
 113dc:  mv       a7,a4                            # Integer
 113de:  mv       a6,a4                            # Integer
 113e0:  mv       a0,a4                            # Integer
 113e2:  mv       a5,a4                            # Integer
 113e4:  mv       a2,a4                            # Integer
 113e6:  mv       a1,a4                            # Integer
```

### Block 23: `getChar` (1,12 %)

3.426 Ausführungen × 11 Befehle = 37.686. Quelle: libpicojpeg.c:292–294

```asm
 10994:  lbu      a3,-1675(gp) # 14185 <gInBufOfs> # Load
 10998:  lw       ra,12(sp)                        # Load
 1099a:  addi     a5,gp,-1620 # 141bc <gInBuf>     # Integer
 1099e:  add      a5,a5,a3                         # Integer
 109a0:  addi     a4,a4,-1                         # Integer
 109a2:  addi     a3,a3,1                          # Integer
 109a4:  sb       a4,-1676(gp) # 14184 <gInBufLeft> # Store
 109a8:  sb       a3,-1675(gp) # 14185 <gInBufOfs> # Store
 109ac:  lbu      a0,0(a5)                         # Load
 109b0:  addi     sp,sp,16                         # Integer
 109b2:  ret                                       # Sprung
```

### Block 24: `getBit` (1,07 %)

9.036 Ausführungen × 4 Befehle = 36.144. Quelle: libpicojpeg.c:383–386

```asm
 10b3a:  lhu      a0,-1678(gp) # 14182 <gBitBuf>   # Load
 10b3e:  lbu      a5,-1680(gp) # 14180 <gBitsLeft> # Load
 10b42:  srli     a2,a0,0xf                        # Integer
 10b46:  beqz     a5,10b58 <getBit+0x1e>           # Sprung
```
