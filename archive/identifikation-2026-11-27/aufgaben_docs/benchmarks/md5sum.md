# md5sum

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 2.704.043 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 495.407 | 486.984 | 18,32 % | 18,32 % |
| `add` | Integer | 483.680 | 416.277 | 17,89 % | 36,21 % |
| `mv` | Integer | 344.927 | 344.927 | 12,76 % | 48,96 % |
| `lw` | Load | 233.419 | 6.540 | 8,63 % | 57,60 % |
| `xor` | Integer | 154.441 | 34.310 | 5,71 % | 63,31 % |
| `bltu` | Sprung | 102.677 | 0 | 3,80 % | 67,11 % |
| `or` | Integer | 85.760 | 85.760 | 3,17 % | 70,28 % |
| `bne` | Sprung | 71.157 | 0 | 2,63 % | 72,91 % |
| `sub` | Integer | 70.690 | 69 | 2,61 % | 75,52 % |
| `andi` | Integer | 69.349 | 135 | 2,56 % | 78,09 % |
| `sb` | Store | 69.212 | 0 | 2,56 % | 80,65 % |
| `slli` | Integer | 68.678 | 68.609 | 2,54 % | 83,19 % |
| `beq` | Sprung | 68.611 | 0 | 2,54 % | 85,72 % |
| `sll` | Integer | 68.609 | 0 | 2,54 % | 88,26 % |
| `and` | Integer | 68.609 | 17.153 | 2,54 % | 90,80 % |
| `srl` | Integer | 68.608 | 0 | 2,54 % | 93,34 % |
| `bgeu` | Sprung | 52.663 | 0 | 1,95 % | 95,28 % |
| `j` | Sprung | 51.731 | 51.731 | 1,91 % | 97,20 % |
| `sw` | Store | 46.030 | 5.600 | 1,70 % | 98,90 % |
| `not` | Integer | 17.152 | 0 | 0,63 % | 99,53 % |
| `li` | Integer | 5.251 | 4.908 | 0,19 % | 99,73 % |
| `blt` | Sprung | 2.949 | 0 | 0,11 % | 99,84 % |
| `lbu` | Load | 1.877 | 0 | 0,07 % | 99,91 % |
| `beqz` | Sprung | 418 | 349 | 0,02 % | 99,92 % |
| `ret` | Sprung | 418 | 418 | 0,02 % | 99,94 % |
| `jal` | Sprung | 415 | 413 | 0,02 % | 99,95 % |
| `lui` | Integer | 412 | 143 | 0,02 % | 99,97 % |
| `bnez` | Sprung | 407 | 205 | 0,02 % | 99,98 % |
| `srli` | Integer | 201 | 0 | 0,01 % | 99,99 % |
| `auipc` | Integer | 73 | 0 | 0,00 % | 99,99 % |
| `jalr` | Sprung | 72 | 4 | 0,00 % | 99,99 % |
| `bge` | Sprung | 67 | 0 | 0,00 % | 100,00 % |
| `mul` | Integer | 67 | 0 | 0,00 % | 100,00 % |
| `seqz` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 2.001.918 | 74,03 % |
| Sprung | 351.587 | 13,00 % |
| Load | 235.296 | 8,70 % |
| Store | 115.242 | 4,26 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `md5` | 2.360.075 | 87,28 % |
| `benchmark_body.constprop.0` | 269.201 | 9,96 % |
| `memcpy` | 50.384 | 1,86 % |
| `memset` | 21.683 | 0,80 % |

## 3. Hot Blocks (9 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `md5` | `0x102fe`–`0x10334` | 22 | 68.608 | 55,82 % | 55,82 % | 18 / 22 |
| 2 | `md5` | `0x10338`–`0x1033e` | 4 | 67.536 | 9,99 % | 65,81 % | 3 / 4 |
| 3 | `benchmark_body.constprop.0` | `0x103fa`–`0x10404` | 4 | 67.000 | 9,91 % | 75,72 % | 2 / 4 |
| 4 | `md5` | `0x102e4`–`0x102ee` | 4 | 51.456 | 7,61 % | 83,33 % | 3 / 4 |
| 5 | `md5` | `0x102f2`–`0x102fa` | 3 | 34.304 | 3,81 % | 87,14 % | 2 / 3 |
| 6 | `md5` | `0x10342`–`0x1034e` | 5 | 17.152 | 3,17 % | 90,31 % | 4 / 5 |
| 7 | `md5` | `0x10358`–`0x10364` | 5 | 17.152 | 3,17 % | 93,48 % | 4 / 5 |
| 8 | `md5` | `0x10350`–`0x10356` | 3 | 17.152 | 1,90 % | 95,38 % | 2 / 3 |
| 9 | `memcpy` | `0x10744`–`0x10798` | 22 | 1.809 | 1,47 % | 96,86 % | 3 / 22 |

### Block 1: `md5` (55,82 %)

68.608 Ausführungen × 22 Befehle = 1.509.376. Quelle: md5.c:119–164

```asm
 102fe:  slli     a3,a3,0x2                        # Integer
 10300:  add      a3,a3,t2                         # Integer
 10302:  add      a3,a3,t0                         # Integer
 10304:  lw       s4,0(a3)                         # Load
 10308:  lw       a3,0(t1) # 10190 <frame_dummy+0x10> # Load
 1030c:  addi     a2,a2,1                          # Integer
 1030e:  addi     t3,t3,5                          # Integer
 10310:  add      a4,a4,a3                         # Integer
 10312:  lw       a3,0(a7)                         # Load
 10316:  add      a4,a4,s4                         # Integer
 10318:  add      a4,a4,a5                         # Integer
 1031a:  neg      a5,a3                            # Integer
 1031e:  sll      a3,a4,a3                         # Integer
 10322:  srl      a4,a4,a5                         # Integer
 10326:  or       a3,a3,a4                         # Integer
 10328:  addi     t4,t4,3                          # Integer
 1032a:  addi     t5,t5,7                          # Integer
 1032c:  addi     t1,t1,4                          # Integer
 1032e:  addi     a7,a7,4                          # Integer
 10330:  add      a3,a3,a1                         # Integer
 10332:  mv       a5,a6                            # Integer
 10334:  beq      a2,s0,10366 <md5+0x1cc>          # Sprung
```

### Block 2: `md5` (9,99 %)

67.536 Ausführungen × 4 Befehle = 270.144. Quelle: md5.c:119–164

```asm
 10338:  mv       a6,a0                            # Integer
 1033a:  mv       a0,a1                            # Integer
 1033c:  mv       a1,a3                            # Integer
 1033e:  bltu     s1,a2,102e4 <md5+0x14a>          # Sprung
```

### Block 3: `benchmark_body.constprop.0` (9,91 %)

67.000 Ausführungen × 4 Befehle = 268.000. Quelle: md5.c:216–217

```asm
 103fa:  add      a4,a0,a5                         # Integer
 103fe:  sb       a5,0(a4)                         # Store
 10402:  addi     a5,a5,1                          # Integer
 10404:  bne      a5,s0,103fa <benchmark_body.constprop.0+0x36> # Sprung
```

### Block 4: `md5` (7,61 %)

51.456 Ausführungen × 4 Befehle = 205.824. Quelle: md5.c:144–148

```asm
 102e4:  xor      a4,a1,a0                         # Integer
 102e8:  mv       a3,a4                            # Integer
 102ea:  and      a4,a4,a6                         # Integer
 102ee:  bgeu     s2,a2,10350 <md5+0x1b6>          # Sprung
```

### Block 5: `md5` (3,81 %)

34.304 Ausführungen × 3 Befehle = 102.912. Quelle: md5.c:147–149

```asm
 102f2:  xor      a4,a3,a6                         # Integer
 102f6:  andi     a3,t4,15                         # Integer
 102fa:  bltu     s3,a2,10358 <md5+0x1be>          # Sprung
```

### Block 6: `md5` (3,17 %)

17.152 Ausführungen × 5 Befehle = 85.760. Quelle: md5.c:142–143

```asm
 10342:  xor      a4,a0,a6                         # Integer
 10346:  and      a4,a4,a1                         # Integer
 10348:  xor      a4,a4,a6                         # Integer
 1034c:  mv       a3,a2                            # Integer
 1034e:  j        102fe <md5+0x164>                # Sprung
```

### Block 7: `md5` (3,17 %)

17.152 Ausführungen × 5 Befehle = 85.760. Quelle: md5.c:151–152

```asm
 10358:  not      a4,a6                            # Integer
 1035c:  or       a4,a4,a1                         # Integer
 1035e:  xor      a4,a4,a0                         # Integer
 10360:  andi     a3,t5,15                         # Integer
 10364:  j        102fe <md5+0x164>                # Sprung
```

### Block 8: `md5` (1,90 %)

17.152 Ausführungen × 3 Befehle = 51.456. Quelle: md5.c:145–146

```asm
 10350:  xor      a4,a4,a0                         # Integer
 10352:  andi     a3,t3,15                         # Integer
 10356:  j        102fe <md5+0x164>                # Sprung
```

### Block 9: `memcpy` (1,47 %)

1.809 Ausführungen × 22 Befehle = 39.798. Quelle: keine Debug-Information

```asm
 10744:  lw       a6,0(a1)                         # Load
 10748:  lw       t0,4(a1)                         # Load
 1074c:  lw       t6,8(a1)                         # Load
 10750:  lw       t5,12(a1)                        # Load
 10754:  lw       t4,16(a1)                        # Load
 10758:  lw       t3,20(a1)                        # Load
 1075c:  lw       t1,24(a1)                        # Load
 10760:  lw       a7,28(a1)                        # Load
 10764:  addi     a1,a1,36                         # Integer
 10768:  sw       a6,0(a5)                         # Store
 1076c:  lw       a6,-4(a1)                        # Load
 10770:  sw       t0,4(a5)                         # Store
 10774:  sw       t6,8(a5)                         # Store
 10778:  sw       t5,12(a5)                        # Store
 1077c:  sw       t4,16(a5)                        # Store
 10780:  sw       t3,20(a5)                        # Store
 10784:  sw       t1,24(a5)                        # Store
 10788:  sw       a7,28(a5)                        # Store
 1078c:  addi     a5,a5,36                         # Integer
 10790:  sw       a6,-4(a5)                        # Store
 10794:  sub      a6,a2,a5                         # Integer
 10798:  blt      a3,a6,10744 <memcpy+0x32>        # Sprung
```
