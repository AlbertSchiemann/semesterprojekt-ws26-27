# slre

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 2.744.970 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `lw` | Load | 340.645 | 299.101 | 12,41 % | 12,41 % |
| `mv` | Integer | 321.761 | 321.761 | 11,72 % | 24,13 % |
| `sw` | Store | 319.527 | 305.064 | 11,64 % | 35,77 % |
| `li` | Integer | 311.243 | 161.477 | 11,34 % | 47,11 % |
| `add` | Integer | 226.986 | 126.950 | 8,27 % | 55,38 % |
| `addi` | Integer | 168.182 | 68.590 | 6,13 % | 61,51 % |
| `beq` | Sprung | 146.838 | 0 | 5,35 % | 66,86 % |
| `lbu` | Load | 129.286 | 0 | 4,71 % | 71,57 % |
| `bne` | Sprung | 123.789 | 0 | 4,51 % | 76,08 % |
| `bge` | Sprung | 64.584 | 0 | 2,35 % | 78,43 % |
| `sub` | Integer | 62.951 | 2 | 2,29 % | 80,72 % |
| `slt` | Integer | 53.118 | 0 | 1,94 % | 82,66 % |
| `blt` | Sprung | 50.779 | 0 | 1,85 % | 84,51 % |
| `and` | Integer | 41.302 | 24.103 | 1,50 % | 86,01 % |
| `bnez` | Sprung | 40.604 | 15.331 | 1,48 % | 87,49 % |
| `beqz` | Sprung | 40.264 | 22.712 | 1,47 % | 88,96 % |
| `ret` | Sprung | 38.509 | 38.509 | 1,40 % | 90,36 % |
| `jal` | Sprung | 38.506 | 38.494 | 1,40 % | 91,76 % |
| `j` | Sprung | 28.906 | 28.906 | 1,05 % | 92,82 % |
| `snez` | Integer | 24.804 | 0 | 0,90 % | 93,72 % |
| `lui` | Integer | 20.134 | 19.549 | 0,73 % | 94,45 % |
| `bltu` | Sprung | 19.898 | 0 | 0,72 % | 95,18 % |
| `andi` | Integer | 16.150 | 15.562 | 0,59 % | 95,77 % |
| `or` | Integer | 15.327 | 15.327 | 0,56 % | 96,33 % |
| `ori` | Integer | 14.859 | 0 | 0,54 % | 96,87 % |
| `srli` | Integer | 13.806 | 0 | 0,50 % | 97,37 % |
| `not` | Integer | 13.689 | 0 | 0,50 % | 97,87 % |
| `bltz` | Sprung | 11.467 | 0 | 0,42 % | 98,29 % |
| `slli` | Integer | 11.118 | 352 | 0,41 % | 98,69 % |
| `seqz` | Integer | 11.000 | 0 | 0,40 % | 99,09 % |
| `sltiu` | Integer | 10.179 | 0 | 0,37 % | 99,46 % |
| `xori` | Integer | 9.243 | 0 | 0,34 % | 99,80 % |
| `xor` | Integer | 5.499 | 5.499 | 0,20 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 1.351.360 | 49,23 % |
| Sprung | 604.151 | 22,01 % |
| Load | 469.931 | 17,12 % |
| Store | 319.528 | 11,64 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `bar` | 2.151.396 | 78,38 % |
| `match_op` | 322.803 | 11,76 % |
| `doh` | 132.444 | 4,82 % |
| `slre_match` | 104.832 | 3,82 % |
| `strlen` | 26.676 | 0,97 % |

## 3. Hot Blocks (29 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `bar` | `0x1035a`–`0x10380` | 20 | 13.572 | 9,89 % | 9,89 % | 7 / 20 |
| 2 | `bar` | `0x104c2`–`0x104ce` | 5 | 31.122 | 5,67 % | 15,56 % | 3 / 5 |
| 3 | `bar` | `0x10472`–`0x10486` | 11 | 13.572 | 5,44 % | 21,00 % | 0 / 11 |
| 4 | `bar` | `0x10340`–`0x10356` | 8 | 13.689 | 3,99 % | 24,99 % | 5 / 8 |
| 5 | `bar` | `0x1064a`–`0x1066a` | 14 | 6.669 | 3,40 % | 28,39 % | 8 / 14 |
| 6 | `match_op` | `0x101de`–`0x101ec` | 6 | 14.859 | 3,25 % | 31,64 % | 3 / 6 |
| 7 | `bar` | `0x10556`–`0x10564` | 8 | 9.711 | 2,83 % | 34,47 % | 5 / 8 |
| 8 | `match_op` | `0x10272`–`0x10282` | 5 | 14.859 | 2,71 % | 37,17 % | 4 / 5 |
| 9 | `bar` | `0x10488`–`0x10490` | 5 | 13.689 | 2,49 % | 39,67 % | 2 / 5 |
| 10 | `bar` | `0x10382`–`0x1038e` | 4 | 16.614 | 2,42 % | 42,09 % | 2 / 4 |
| 11 | `doh` | `0x108fc`–`0x10922` | 17 | 3.861 | 2,39 % | 44,48 % | 7 / 17 |
| 12 | `match_op` | `0x101ae`–`0x101b6` | 3 | 19.890 | 2,17 % | 46,65 % | 1 / 3 |
| 13 | `bar` | `0x10684`–`0x1068a` | 4 | 14.157 | 2,06 % | 48,71 % | 3 / 4 |
| 14 | `bar` | `0x10580`–`0x1058e` | 6 | 9.009 | 1,97 % | 50,68 % | 2 / 6 |
| 15 | `bar` | `0x104bc`–`0x104be` | 2 | 24.336 | 1,77 % | 52,46 % | 1 / 2 |
| 16 | `match_op` | `0x101d4`–`0x101da` | 3 | 14.859 | 1,62 % | 54,08 % | 2 / 3 |
| 17 | `bar` | `0x10468`–`0x1046e` | 3 | 14.742 | 1,61 % | 55,69 % | 2 / 3 |
| 18 | `bar` | `0x1068c`–`0x10692` | 3 | 14.157 | 1,55 % | 57,24 % | 2 / 3 |
| 19 | `bar` | `0x106ac`–`0x106b4` | 3 | 14.157 | 1,55 % | 58,79 % | 1 / 3 |
| 20 | `bar` | `0x10492`–`0x104a2` | 6 | 6.786 | 1,48 % | 60,27 % | 5 / 6 |
| 21 | `bar` | `0x1062e`–`0x10640` | 6 | 6.669 | 1,46 % | 61,73 % | 4 / 6 |
| 22 | `bar` | `0x1066e`–`0x10670` | 2 | 18.603 | 1,36 % | 63,08 % | 1 / 2 |
| 23 | `bar` | `0x10418`–`0x1042a` | 6 | 6.084 | 1,33 % | 64,41 % | 5 / 6 |
| 24 | `bar` | `0x10574`–`0x1057c` | 4 | 9.009 | 1,31 % | 65,73 % | 2 / 4 |
| 25 | `doh` | `0x1097e`–`0x1098e` | 9 | 3.861 | 1,27 % | 66,99 % | 1 / 9 |
| 26 | `bar` | `0x106d4`–`0x106e0` | 5 | 6.435 | 1,17 % | 68,16 % | 4 / 5 |
| 27 | `bar` | `0x1086e`–`0x1087a` | 7 | 4.446 | 1,13 % | 69,30 % | 2 / 7 |
| 28 | `bar` | `0x10566`–`0x1056a` | 3 | 9.711 | 1,06 % | 70,36 % | 1 / 3 |
| 29 | `bar` | `0x1067c`–`0x10680` | 2 | 14.157 | 1,03 % | 71,39 % | 0 / 2 |

### Block 1: `bar` (9,89 %)

13.572 Ausführungen × 20 Befehle = 271.440. Quelle: libslre.c:236–362

```asm
 1035a:  sw       s0,104(sp)                       # Store
 1035c:  sw       s1,100(sp)                       # Store
 1035e:  sw       s3,92(sp)                        # Store
 10360:  sw       s4,88(sp)                        # Store
 10362:  sw       s6,80(sp)                        # Store
 10364:  sw       s7,76(sp)                        # Store
 10366:  sw       s9,68(sp)                        # Store
 10368:  sw       s2,96(sp)                        # Store
 1036a:  sw       s5,84(sp)                        # Store
 1036c:  sw       s8,72(sp)                        # Store
 1036e:  sw       s10,64(sp)                       # Store
 10370:  sw       a2,8(sp)                         # Store
 10372:  li       s9,0                             # Integer
 10374:  li       s6,0                             # Integer
 10376:  sw       t1,20(sp)                        # Store
 10378:  mv       s7,a0                            # Integer
 1037a:  mv       s4,a4                            # Integer
 1037c:  mv       s0,a3                            # Integer
 1037e:  mv       s1,a5                            # Integer
 10380:  mv       s3,a1                            # Integer
```

### Block 2: `bar` (5,67 %)

31.122 Ausführungen × 5 Befehle = 155.610. Quelle: libslre.c:91–99

```asm
 104c2:  addi     a4,a2,1                          # Integer
 104c6:  add      a4,a4,a0                         # Integer
 104c8:  lbu      a1,0(a4)                         # Load
 104cc:  li       a5,1                             # Integer
 104ce:  bne      a1,t1,104a8 <bar+0x168>          # Sprung
```

### Block 3: `bar` (5,44 %)

13.572 Ausführungen × 11 Befehle = 149.292. Quelle: libslre.c:381

```asm
 10472:  lw       s0,104(sp)                       # Load
 10474:  lw       s1,100(sp)                       # Load
 10476:  lw       s2,96(sp)                        # Load
 10478:  lw       s3,92(sp)                        # Load
 1047a:  lw       s4,88(sp)                        # Load
 1047c:  lw       s5,84(sp)                        # Load
 1047e:  lw       s6,80(sp)                        # Load
 10480:  lw       s7,76(sp)                        # Load
 10482:  lw       s8,72(sp)                        # Load
 10484:  lw       s9,68(sp)                        # Load
 10486:  lw       s10,64(sp)                       # Load
```

### Block 4: `bar` (3,99 %)

13.689 Ausführungen × 8 Befehle = 109.512. Quelle: libslre.c:232–236

```asm
 10340:  not      a6,a3                            # Integer
 10344:  addi     sp,sp,-112                       # Integer
 10346:  srli     a6,a6,0x1f                       # Integer
 1034a:  sgtz     t1,a1                            # Integer
 1034e:  sw       ra,108(sp)                       # Store
 10350:  sw       s11,60(sp)                       # Store
 10352:  and      t1,t1,a6                         # Integer
 10356:  beqz     t1,108e4 <bar+0x5a4>             # Sprung
```

### Block 5: `bar` (3,40 %)

6.669 Ausführungen × 14 Befehle = 93.366. Quelle: libslre.c:205–321

```asm
 1064a:  lw       a5,8(sp)                         # Load
 1064c:  sw       s1,16(sp)                        # Store
 1064e:  sw       s0,24(sp)                        # Store
 10650:  sw       s3,28(sp)                        # Store
 10652:  li       s10,93                           # Integer
 10656:  mv       s3,s11                           # Integer
 10658:  sw       a4,12(sp)                        # Store
 1065a:  mv       s0,s2                            # Integer
 1065c:  li       a0,-1                            # Integer
 1065e:  li       s8,45                            # Integer
 10662:  li       s1,0                             # Integer
 10664:  add      s2,a5,s9                         # Integer
 10668:  mv       s11,a3                           # Integer
 1066a:  beq      s3,s10,106b8 <bar+0x378>         # Sprung
```

### Block 6: `match_op` (3,25 %)

14.859 Ausführungen × 6 Befehle = 89.154. Quelle: libslre.c:143–182

```asm
 101de:  lui      a4,0x1                           # Integer
 101e0:  add      a2,a2,a4                         # Integer
 101e2:  lw       a4,-1680(a2)                     # Load
 101e6:  lbu      a3,0(a1)                         # Load
 101ea:  andi     a4,a4,1                          # Integer
 101ec:  beqz     a4,10272 <match_op+0xc4>         # Sprung
```

### Block 7: `bar` (2,83 %)

9.711 Ausführungen × 8 Befehle = 77.688. Quelle: libslre.c:274

```asm
 10556:  lw       a3,16(sp)                        # Load
 10558:  mv       a5,s3                            # Integer
 1055a:  mv       a4,s0                            # Integer
 1055c:  mv       a2,s6                            # Integer
 1055e:  mv       a1,s10                           # Integer
 10560:  mv       a0,s5                            # Integer
 10562:  sw       t5,24(sp)                        # Store
 10564:  jal      10340 <bar>                      # Sprung
```

### Block 8: `match_op` (2,71 %)

14.859 Ausführungen × 5 Befehle = 74.295. Quelle: libslre.c:194–195

```asm
 10272:  sub      a0,a5,a3                         # Integer
 10276:  snez     a0,a0                            # Integer
 1027a:  neg      a0,a0                            # Integer
 1027e:  ori      a0,a0,1                          # Integer
 10282:  ret                                       # Sprung
```

### Block 9: `bar` (2,49 %)

13.689 Ausführungen × 5 Befehle = 68.445. Quelle: libslre.c:382

```asm
 10488:  lw       ra,108(sp)                       # Load
 1048a:  mv       a0,s11                           # Integer
 1048c:  lw       s11,60(sp)                       # Load
 1048e:  addi     sp,sp,112                        # Integer
 10490:  ret                                       # Sprung
```

### Block 10: `bar` (2,42 %)

16.614 Ausführungen × 4 Befehle = 66.456. Quelle: libslre.c:240

```asm
 10382:  add      a0,s7,s6                         # Integer
 10386:  lbu      a3,0(a0)                         # Load
 1038a:  li       a5,40                            # Integer
 1038e:  bne      a3,a5,10408 <bar+0xc8>           # Sprung
```

### Block 11: `doh` (2,39 %)

3.861 Ausführungen × 17 Befehle = 65.637. Quelle: libslre.c:387–395

```asm
 108fc:  addi     sp,sp,-32                        # Integer
 108fe:  sw       s4,8(sp)                         # Store
 10900:  slli     s4,a3,0x4                        # Integer
 10904:  add      s4,s4,a2                         # Integer
 10906:  sw       s0,24(sp)                        # Store
 10908:  lw       s0,12(s4)                        # Load
 1090c:  sw       s1,20(sp)                        # Store
 1090e:  sw       s2,16(sp)                        # Store
 10910:  sw       s3,12(sp)                        # Store
 10912:  sw       s5,4(sp)                         # Store
 10914:  sw       ra,28(sp)                        # Store
 10916:  mv       s2,a0                            # Integer
 10918:  mv       s1,a3                            # Integer
 1091a:  lw       a0,0(s4)                         # Load
 1091e:  mv       s5,a2                            # Integer
 10920:  mv       s3,a1                            # Integer
 10922:  beqz     s0,10990 <doh+0x94>              # Sprung
```

### Block 12: `match_op` (2,17 %)

19.890 Ausführungen × 3 Befehle = 59.670. Quelle: libslre.c:136

```asm
 101ae:  lbu      a5,0(a0)                         # Load
 101b2:  li       a4,92                            # Integer
 101b6:  beq      a5,a4,1022a <match_op+0x7c>      # Sprung
```

### Block 13: `bar` (2,06 %)

14.157 Ausführungen × 4 Befehle = 56.628. Quelle: libslre.c:220

```asm
 10684:  mv       a2,s4                            # Integer
 10686:  mv       a1,s2                            # Integer
 10688:  mv       a0,s5                            # Integer
 1068a:  jal      101ae <match_op>                 # Sprung
```

### Block 14: `bar` (1,97 %)

9.009 Ausführungen × 6 Befehle = 54.054. Quelle: libslre.c:284–292

```asm
 10580:  sub      a5,s1,s11                        # Integer
 10584:  sw       a5,16(sp)                        # Store
 10586:  lw       a5,8(sp)                         # Load
 10588:  sw       s11,12(sp)                       # Store
 1058a:  add      s6,a5,s11                        # Integer
 1058e:  j        10556 <bar+0x216>                # Sprung
```

### Block 15: `bar` (1,77 %)

24.336 Ausführungen × 2 Befehle = 48.672. Quelle: libslre.c:99–101

```asm
 104bc:  add      a2,a2,a5                         # Integer
 104be:  bge      a2,a7,104d2 <bar+0x192>          # Sprung
```

### Block 16: `match_op` (1,62 %)

14.859 Ausführungen × 3 Befehle = 44.577. Quelle: libslre.c:136

```asm
 101d4:  li       a4,124                           # Integer
 101d8:  li       a0,-4                            # Integer
 101da:  beq      a5,a4,101d2 <match_op+0x24>      # Sprung
```

### Block 17: `bar` (1,61 %)

14.742 Ausführungen × 3 Befehle = 44.226. Quelle: libslre.c:236

```asm
 10468:  slt      a3,s6,s3                         # Integer
 1046c:  and      a4,a4,a3                         # Integer
 1046e:  bnez     a4,10382 <bar+0x42>              # Sprung
```

### Block 18: `bar` (1,55 %)

14.157 Ausführungen × 3 Befehle = 42.471. Quelle: libslre.c:91

```asm
 1068c:  li       a5,92                            # Integer
 10690:  li       a3,1                             # Integer
 10692:  bne      s3,a5,106a6 <bar+0x366>          # Sprung
```

### Block 19: `bar` (1,55 %)

14.157 Ausführungen × 3 Befehle = 42.471. Quelle: libslre.c:205

```asm
 106ac:  add      s5,s0,s1                         # Integer
 106b0:  lbu      s3,0(s5)                         # Load
 106b4:  bne      s3,s10,1066e <bar+0x32e>         # Sprung
```

### Block 20: `bar` (1,48 %)

6.786 Ausführungen × 6 Befehle = 40.716. Quelle: libslre.c:91–241

```asm
 10492:  sub      a7,s3,s6                         # Integer
 10496:  addi     a7,a7,-1                         # Integer
 10498:  li       a2,0                             # Integer
 1049a:  li       t1,93                            # Integer
 1049e:  li       t3,92                            # Integer
 104a2:  bnez     a7,104c2 <bar+0x182>             # Sprung
```

### Block 21: `bar` (1,46 %)

6.669 Ausführungen × 6 Befehle = 40.014. Quelle: libslre.c:200–321

```asm
 1062e:  addi     s6,s6,1                          # Integer
 10630:  add      s2,s7,s6                         # Integer
 10634:  lbu      a3,0(s2)                         # Load
 10638:  li       a1,94                            # Integer
 1063c:  sub      s6,s3,a2                         # Integer
 10640:  beq      a3,a1,10860 <bar+0x520>          # Sprung
```

### Block 22: `bar` (1,36 %)

18.603 Ausführungen × 2 Befehle = 37.206. Quelle: libslre.c:205

```asm
 1066e:  li       a5,1                             # Integer
 10670:  beq      a0,a5,1086e <bar+0x52e>          # Sprung
```

### Block 23: `bar` (1,33 %)

6.084 Ausführungen × 6 Befehle = 36.504. Quelle: libslre.c:116–246

```asm
 10418:  addi     a4,a3,-42                        # Integer
 1041c:  addi     a2,a3,-63                        # Integer
 10420:  sltiu    a4,a4,2                          # Integer
 10424:  seqz     a2,a2                            # Integer
 10428:  or       a4,a4,a2                         # Integer
 1042a:  bnez     a4,108e0 <bar+0x5a0>             # Sprung
```

### Block 24: `bar` (1,31 %)

9.009 Ausführungen × 4 Befehle = 36.036. Quelle: libslre.c:292

```asm
 10574:  lw       a4,28(sp)                        # Load
 10576:  slt      a5,s9,s11                        # Integer
 1057a:  and      a5,a5,a4                         # Integer
 1057c:  bnez     a5,1085a <bar+0x51a>             # Sprung
```

### Block 25: `doh` (1,27 %)

3.861 Ausführungen × 9 Befehle = 34.749. Quelle: libslre.c:405

```asm
 1097e:  lw       ra,28(sp)                        # Load
 10980:  lw       s0,24(sp)                        # Load
 10982:  lw       s1,20(sp)                        # Load
 10984:  lw       s2,16(sp)                        # Load
 10986:  lw       s3,12(sp)                        # Load
 10988:  lw       s4,8(sp)                         # Load
 1098a:  lw       s5,4(sp)                         # Load
 1098c:  addi     sp,sp,32                         # Integer
 1098e:  ret                                       # Sprung
```

### Block 26: `bar` (1,17 %)

6.435 Ausführungen × 5 Befehle = 32.175. Quelle: libslre.c:236–325

```asm
 106d4:  addi     s9,s9,1                          # Integer
 106d6:  slt      a3,s0,s9                         # Integer
 106da:  mv       s6,a4                            # Integer
 106dc:  xori     a4,a3,1                          # Integer
 106e0:  j        10468 <bar+0x128>                # Sprung
```

### Block 27: `bar` (1,13 %)

4.446 Ausführungen × 7 Befehle = 31.122. Quelle: libslre.c:205

```asm
 1086e:  lw       a4,12(sp)                        # Load
 10870:  lw       s1,16(sp)                        # Load
 10872:  lw       s0,24(sp)                        # Load
 10874:  lw       s3,28(sp)                        # Load
 10876:  mv       a3,s11                           # Integer
 10878:  li       a0,0                             # Integer
 1087a:  j        106c8 <bar+0x388>                # Sprung
```

### Block 28: `bar` (1,06 %)

9.711 Ausführungen × 3 Befehle = 29.133. Quelle: libslre.c:273–274

```asm
 10566:  lw       t5,24(sp)                        # Load
 10568:  mv       t6,a0                            # Integer
 1056a:  blez     a0,10590 <bar+0x250>             # Sprung
```

### Block 29: `bar` (1,03 %)

14.157 Ausführungen × 2 Befehle = 28.314. Quelle: libslre.c:208

```asm
 1067c:  lbu      a5,1(s5)                         # Load
 10680:  beq      a5,s8,10784 <bar+0x444>          # Sprung
```
