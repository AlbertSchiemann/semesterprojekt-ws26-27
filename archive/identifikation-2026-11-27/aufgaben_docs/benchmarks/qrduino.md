# qrduino

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 3.334.953 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `andi` | Integer | 512.908 | 225.049 | 15,38 % | 15,38 % |
| `add` | Integer | 503.054 | 365.647 | 15,08 % | 30,46 % |
| `lbu` | Load | 444.252 | 0 | 13,32 % | 43,79 % |
| `addi` | Integer | 372.785 | 233.152 | 11,18 % | 54,96 % |
| `sra` | Integer | 170.904 | 0 | 5,12 % | 60,09 % |
| `lw` | Load | 160.674 | 711 | 4,82 % | 64,91 % |
| `mv` | Integer | 127.314 | 127.314 | 3,82 % | 68,72 % |
| `srli` | Integer | 113.016 | 81.642 | 3,39 % | 72,11 % |
| `bne` | Sprung | 113.012 | 0 | 3,39 % | 75,50 % |
| `bgeu` | Sprung | 101.438 | 0 | 3,04 % | 78,54 % |
| `mul` | Integer | 94.470 | 0 | 2,83 % | 81,38 % |
| `not` | Integer | 80.520 | 0 | 2,41 % | 83,79 % |
| `sb` | Store | 79.861 | 0 | 2,39 % | 86,18 % |
| `bltu` | Sprung | 79.200 | 0 | 2,37 % | 88,56 % |
| `beqz` | Sprung | 75.312 | 36.430 | 2,26 % | 90,82 % |
| `bnez` | Sprung | 55.793 | 24.598 | 1,67 % | 92,49 % |
| `sub` | Integer | 34.781 | 164 | 1,04 % | 93,53 % |
| `li` | Integer | 33.078 | 32.299 | 0,99 % | 94,53 % |
| `srai` | Integer | 30.200 | 2.244 | 0,91 % | 95,43 % |
| `ori` | Integer | 30.108 | 0 | 0,90 % | 96,33 % |
| `beq` | Sprung | 26.539 | 0 | 0,80 % | 97,13 % |
| `and` | Integer | 15.763 | 5.101 | 0,47 % | 97,60 % |
| `j` | Sprung | 14.551 | 14.545 | 0,44 % | 98,04 % |
| `xor` | Integer | 11.574 | 8.070 | 0,35 % | 98,39 % |
| `seqz` | Integer | 10.201 | 0 | 0,31 % | 98,69 % |
| `snez` | Integer | 8.377 | 0 | 0,25 % | 98,94 % |
| `slli` | Integer | 6.885 | 2.737 | 0,21 % | 99,15 % |
| `or` | Integer | 5.868 | 3.570 | 0,18 % | 99,32 % |
| `bge` | Sprung | 5.130 | 0 | 0,15 % | 99,48 % |
| `sw` | Store | 4.304 | 588 | 0,13 % | 99,61 % |
| `xori` | Integer | 3.349 | 0 | 0,10 % | 99,71 % |
| `ret` | Sprung | 2.653 | 2.653 | 0,08 % | 99,79 % |
| `jal` | Sprung | 2.650 | 70 | 0,08 % | 99,87 % |
| `bgez` | Sprung | 2.112 | 0 | 0,06 % | 99,93 % |
| `srl` | Integer | 1.350 | 0 | 0,04 % | 99,97 % |
| `blt` | Sprung | 493 | 0 | 0,01 % | 99,99 % |
| `lui` | Integer | 349 | 343 | 0,01 % | 100,00 % |
| `jr` | Sprung | 54 | 54 | 0,00 % | 100,00 % |
| `auipc` | Integer | 30 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 29 | 4 | 0,00 % | 100,00 % |
| `sltiu` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `lhu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sltu` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `sh` | Store | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 2.166.892 | 64,98 % |
| Load | 604.927 | 18,14 % |
| Sprung | 478.968 | 14,36 % |
| Store | 84.166 | 2,52 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `qrencode` | 2.227.680 | 66,80 % |
| `applymask` | 678.966 | 20,36 % |
| `badruns` | 323.532 | 9,70 % |
| `initframe` | 58.050 | 1,74 % |
| `appendrs` | 26.076 | 0,78 % |

## 3. Hot Blocks (11 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `qrencode` | `0x10e66`–`0x10ea0` | 19 | 27.648 | 15,75 % | 15,75 % | 16 / 19 |
| 2 | `qrencode` | `0x10f14`–`0x10f42` | 15 | 30.000 | 13,49 % | 29,25 % | 10 / 15 |
| 3 | `qrencode` | `0x10fda`–`0x11000` | 12 | 30.000 | 10,79 % | 40,04 % | 7 / 12 |
| 4 | `badruns` | `0x101b8`–`0x101ca` | 6 | 30.366 | 5,46 % | 45,50 % | 4 / 6 |
| 5 | `qrencode` | `0x10f46`–`0x10f66` | 11 | 15.888 | 5,24 % | 50,74 % | 7 / 11 |
| 6 | `qrencode` | `0x10ef2`–`0x10f10` | 10 | 14.112 | 4,23 % | 54,98 % | 7 / 10 |
| 7 | `qrencode` | `0x11004`–`0x1101a` | 8 | 16.146 | 3,87 % | 58,85 % | 4 / 8 |
| 8 | `qrencode` | `0x10fc2`–`0x10fd6` | 7 | 13.854 | 2,91 % | 61,76 % | 4 / 7 |
| 9 | `applymask` | `0x1059c`–`0x105c0` | 13 | 3.900 | 1,52 % | 63,28 % | 10 / 13 |
| 10 | `qrencode` | `0x11292`–`0x112a2` | 6 | 7.884 | 1,42 % | 64,69 % | 4 / 6 |
| 11 | `qrencode` | `0x10ea6`–`0x10eb2` | 5 | 7.002 | 1,05 % | 65,74 % | 3 / 5 |

### Block 1: `qrencode` (15,75 %)

27.648 Ausführungen × 19 Befehle = 525.312. Quelle: qrencode.c:516–517

```asm
 10e66:  zext.b   a5,a4                            # Integer
 10e6a:  srli     a5,a5,0x3                        # Integer
 10e6c:  add      a5,a5,t3                         # Integer
 10e6e:  not      a6,a4                            # Integer
 10e72:  sub      a3,s8,a4                         # Integer
 10e76:  addi     a4,a4,1                          # Integer
 10e78:  add      a2,a5,t4                         # Integer
 10e7c:  srai     a7,a4,0x3                        # Integer
 10e80:  lbu      a2,0(a2)                         # Load
 10e84:  add      a1,t5,a7                         # Integer
 10e88:  lbu      a1,0(a1)                         # Load
 10e8c:  andi     a6,a6,7                          # Integer
 10e90:  sra      a2,a2,a6                         # Integer
 10e94:  andi     a3,a3,7                          # Integer
 10e96:  sra      a1,a1,a3                         # Integer
 10e9a:  andi     a2,a2,1                          # Integer
 10e9c:  andi     a1,a1,1                          # Integer
 10e9e:  add      a5,a5,t1                         # Integer
 10ea0:  beqz     a2,1128e <qrencode+0x89a>        # Sprung
```

### Block 2: `qrencode` (13,49 %)

30.000 Ausführungen × 15 Befehle = 450.000. Quelle: qrencode.c:526–529

```asm
 10f14:  lbu      a7,-2028(gp) # 14284 <WDB>       # Load
 10f18:  lw       a4,-2036(gp) # 1427c <qrframe>   # Load
 10f1c:  srli     a3,a3,0x3                        # Integer
 10f1e:  mul      a7,a7,s11                        # Integer
 10f22:  mv       t1,a5                            # Integer
 10f24:  not      a6,a1                            # Integer
 10f28:  andi     a6,a6,7                          # Integer
 10f2c:  lw       a2,-2024(gp) # 14288 <rlens>     # Load
 10f30:  addi     t3,a0,1                          # Integer
 10f34:  add      a4,a4,a7                         # Integer
 10f36:  add      a4,a4,a3                         # Integer
 10f38:  lbu      a5,0(a4)                         # Load
 10f3c:  sra      a5,a5,a6                         # Integer
 10f40:  andi     a5,a5,1                          # Integer
 10f42:  bne      a5,t1,10ef2 <qrencode+0x4fe>     # Sprung
```

### Block 3: `qrencode` (10,79 %)

30.000 Ausführungen × 12 Befehle = 360.000. Quelle: qrencode.c:554–557

```asm
 10fda:  lbu      a1,-2028(gp) # 14284 <WDB>       # Load
 10fde:  lw       a4,-2036(gp) # 1427c <qrframe>   # Load
 10fe2:  mv       t1,a5                            # Integer
 10fe4:  mul      a1,a1,a2                         # Integer
 10fe8:  add      a4,a4,a7                         # Integer
 10fea:  lw       a3,-2024(gp) # 14288 <rlens>     # Load
 10fee:  addi     t3,a0,1                          # Integer
 10ff2:  add      a5,a4,a1                         # Integer
 10ff6:  lbu      a5,0(a5)                         # Load
 10ffa:  sra      a5,a5,a6                         # Integer
 10ffe:  andi     a5,a5,1                          # Integer
 11000:  bne      a5,t1,10fc2 <qrencode+0x5ce>     # Sprung
```

### Block 4: `badruns` (5,46 %)

30.366 Ausführungen × 6 Befehle = 182.196. Quelle: qrencode.c:489–490

```asm
 101b8:  add      a4,a6,a5                         # Integer
 101bc:  lbu      a4,0(a4)                         # Load
 101c0:  addi     a5,a5,1                          # Integer
 101c2:  zext.b   a5,a5                            # Integer
 101c6:  addi     a3,a2,-2                         # Integer
 101ca:  bgeu     a1,a4,101d2 <badruns+0x24>       # Sprung
```

### Block 5: `qrencode` (5,24 %)

15.888 Ausführungen × 11 Befehle = 174.768. Quelle: qrencode.c:524–531

```asm
 10f46:  add      a2,a2,a0                         # Integer
 10f48:  lbu      a4,0(a2)                         # Load
 10f4c:  addi     a1,a1,1                          # Integer
 10f4e:  zext.b   a3,a1                            # Integer
 10f52:  addi     a4,a4,1                          # Integer
 10f54:  sb       a4,0(a2)                         # Store
 10f58:  lbu      s2,-2027(gp) # 14285 <WD>        # Load
 10f5c:  addi     a4,a5,-1                         # Integer
 10f60:  ori      a4,a4,1                          # Integer
 10f64:  add      s10,s10,a4                       # Integer
 10f66:  bltu     a3,s2,10f14 <qrencode+0x520>     # Sprung
```

### Block 6: `qrencode` (4,23 %)

14.112 Ausführungen × 10 Befehle = 141.120. Quelle: qrencode.c:524–531

```asm
 10ef2:  zext.b   a0,t3                            # Integer
 10ef6:  add      a2,a2,a0                         # Integer
 10ef8:  sb       s7,0(a2)                         # Store
 10efc:  lbu      s2,-2027(gp) # 14285 <WD>        # Load
 10f00:  addi     a1,a1,1                          # Integer
 10f02:  addi     a4,a5,-1                         # Integer
 10f06:  ori      a4,a4,1                          # Integer
 10f0a:  zext.b   a3,a1                            # Integer
 10f0e:  add      s10,s10,a4                       # Integer
 10f10:  bgeu     a3,s2,10f6a <qrencode+0x576>     # Sprung
```

### Block 7: `qrencode` (3,87 %)

16.146 Ausführungen × 8 Befehle = 129.168. Quelle: qrencode.c:552–555

```asm
 11004:  add      a3,a3,a0                         # Integer
 11006:  lbu      a4,0(a3)                         # Load
 1100a:  addi     a2,a2,1                          # Integer
 1100c:  addi     a4,a4,1                          # Integer
 1100e:  sb       a4,0(a3)                         # Store
 11012:  lbu      s2,-2027(gp) # 14285 <WD>        # Load
 11016:  zext.b   a4,a2                            # Integer
 1101a:  bltu     a4,s2,10fda <qrencode+0x5e6>     # Sprung
```

### Block 8: `qrencode` (2,91 %)

13.854 Ausführungen × 7 Befehle = 96.978. Quelle: qrencode.c:552–557

```asm
 10fc2:  zext.b   a0,t3                            # Integer
 10fc6:  add      a3,a3,a0                         # Integer
 10fc8:  sb       s7,0(a3)                         # Store
 10fcc:  lbu      s2,-2027(gp) # 14285 <WD>        # Load
 10fd0:  addi     a2,a2,1                          # Integer
 10fd2:  zext.b   a4,a2                            # Integer
 10fd6:  bgeu     a4,s2,1101e <qrencode+0x62a>     # Sprung
```

### Block 9: `applymask` (1,52 %)

3.900 Ausführungen × 13 Befehle = 50.700. Quelle: qrencode.c:290–390

```asm
 1059c:  mul      a3,a2,a2                         # Integer
 105a0:  lw       a1,-2020(gp) # 1428c <framask>   # Load
 105a4:  add      a3,a3,a2                         # Integer
 105a6:  srli     a3,a3,0x1                        # Integer
 105a8:  add      a4,a4,a3                         # Integer
 105aa:  srli     a3,a4,0x3                        # Integer
 105ae:  add      a3,a3,a1                         # Integer
 105b0:  lbu      a3,0(a3)                         # Load
 105b4:  not      a4,a4                            # Integer
 105b8:  andi     a4,a4,7                          # Integer
 105ba:  sra      a4,a3,a4                         # Integer
 105be:  andi     a4,a4,1                          # Integer
 105c0:  beqz     a4,10980 <applymask+0x630>       # Sprung
```

### Block 10: `qrencode` (1,42 %)

7.884 Ausführungen × 6 Befehle = 47.304. Quelle: qrencode.c:517

```asm
 11292:  lbu      a5,0(a5)                         # Load
 11296:  add      a2,t3,t1                         # Integer
 1129a:  add      a2,a2,a7                         # Integer
 1129c:  sra      a5,a5,a6                         # Integer
 112a0:  andi     a5,a5,1                          # Integer
 112a2:  bnez     a5,10ec2 <qrencode+0x4ce>        # Sprung
```

### Block 11: `qrencode` (1,05 %)

7.002 Ausführungen × 5 Befehle = 35.010. Quelle: qrencode.c:516

```asm
 10ea6:  lbu      a5,0(a5)                         # Load
 10eaa:  add      a7,a7,t0                         # Integer
 10eac:  sra      a5,a5,a6                         # Integer
 10eb0:  andi     a5,a5,1                          # Integer
 10eb2:  beqz     a5,10ec2 <qrencode+0x4ce>        # Sprung
```
