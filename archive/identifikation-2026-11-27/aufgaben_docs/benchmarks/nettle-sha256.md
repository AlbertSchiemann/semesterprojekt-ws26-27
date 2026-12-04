# nettle-sha256

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 4.544.023 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `add` | Integer | 1.330.938 | 1.222.841 | 29,29 % | 29,29 % |
| `xor` | Integer | 793.267 | 54.048 | 17,46 % | 46,75 % |
| `srli` | Integer | 765.680 | 12.386 | 16,85 % | 63,60 % |
| `slli` | Integer | 706.568 | 61.931 | 15,55 % | 79,15 % |
| `lw` | Load | 225.842 | 112.654 | 4,97 % | 84,12 % |
| `and` | Integer | 216.201 | 9 | 4,76 % | 88,87 % |
| `addi` | Integer | 110.984 | 95.193 | 2,44 % | 91,32 % |
| `sw` | Store | 99.905 | 72.683 | 2,20 % | 93,52 % |
| `lbu` | Load | 87.845 | 0 | 1,93 % | 95,45 % |
| `or` | Integer | 54.611 | 54.611 | 1,20 % | 96,65 % |
| `bne` | Sprung | 40.547 | 0 | 0,89 % | 97,54 % |
| `sb` | Store | 37.159 | 0 | 0,82 % | 98,36 % |
| `mv` | Integer | 27.599 | 27.596 | 0,61 % | 98,97 % |
| `li` | Integer | 9.031 | 3.395 | 0,20 % | 99,17 % |
| `andi` | Integer | 4.508 | 1.690 | 0,10 % | 99,27 % |
| `lhu` | Load | 4.504 | 0 | 0,10 % | 99,37 % |
| `beqz` | Sprung | 3.957 | 2.829 | 0,09 % | 99,45 % |
| `j` | Sprung | 3.947 | 3.384 | 0,09 % | 99,54 % |
| `ret` | Sprung | 3.395 | 3.395 | 0,07 % | 99,61 % |
| `jal` | Sprung | 3.392 | 2.254 | 0,07 % | 99,69 % |
| `sub` | Integer | 3.391 | 573 | 0,07 % | 99,76 % |
| `bgeu` | Sprung | 3.379 | 0 | 0,07 % | 99,84 % |
| `bltu` | Sprung | 2.261 | 0 | 0,05 % | 99,89 % |
| `bnez` | Sprung | 1.694 | 1.130 | 0,04 % | 99,92 % |
| `blt` | Sprung | 1.127 | 0 | 0,02 % | 99,95 % |
| `lui` | Integer | 574 | 574 | 0,01 % | 99,96 % |
| `auipc` | Integer | 569 | 0 | 0,01 % | 99,97 % |
| `jalr` | Sprung | 568 | 4 | 0,01 % | 99,99 % |
| `sh` | Store | 563 | 0 | 0,01 % | 100,00 % |
| `seqz` | Integer | 9 | 0 | 0,00 % | 100,00 % |
| `beq` | Sprung | 3 | 0 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 4.023.933 | 88,55 % |
| Load | 318.191 | 7,00 % |
| Store | 137.627 | 3,03 % |
| Sprung | 64.272 | 1,41 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `_nettle_sha256_compress` | 4.292.312 | 94,46 % |
| `memcpy` | 78.820 | 1,73 % |
| `_nettle_write_be32` | 60.241 | 1,33 % |
| `sha256_write_digest` | 54.048 | 1,19 % |

## 3. Hot Blocks (5 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `_nettle_sha256_compress` | `0x106f2`–`0x1132a` | 952 | 3.378 | 70,77 % | 70,77 % | 915 / 952 |
| 2 | `_nettle_sha256_compress` | `0x102a8`–`0x106b4` | 307 | 2.252 | 15,21 % | 85,99 % | 290 / 307 |
| 3 | `_nettle_sha256_compress` | `0x10246`–`0x1026a` | 15 | 18.016 | 5,95 % | 91,93 % | 9 / 15 |
| 4 | `memcpy` | `0x11950`–`0x1195c` | 5 | 11.260 | 1,24 % | 93,17 % | 2 / 5 |
| 5 | `_nettle_write_be32` | `0x101c2`–`0x101e8` | 12 | 4.504 | 1,19 % | 94,36 % | 3 / 12 |

### Block 1: `_nettle_sha256_compress` (70,77 %)

3.378 Ausführungen × 952 Befehle = 3.215.856. Quelle: nettle-sha256.c:253–285

```asm
 106f2:  slli     t2,s8,0xf                        # Integer
 106f6:  srli     s10,s8,0x11                      # Integer
 106fa:  slli     s6,s8,0xd                        # Integer
 106fe:  add      s10,s10,t2                       # Integer
 10700:  srli     t2,s8,0x13                       # Integer
 10704:  add      t2,t2,s6                         # Integer
 10706:  xor      s10,s10,t2                       # Integer
 1070a:  srli     s7,s3,0x7                        # Integer
 1070e:  slli     t2,s3,0x19                       # Integer
 10712:  add      s7,s7,t2                         # Integer
 10714:  srli     t2,s8,0xa                        # Integer
 10718:  srli     s6,s3,0x12                       # Integer
 1071c:  xor      t2,s10,t2                        # Integer
 10720:  slli     s10,s3,0xe                       # Integer
 10724:  add      s6,s6,s10                        # Integer
 10726:  xor      s6,s7,s6                         # Integer
 1072a:  srli     s7,s3,0x3                        # Integer
 1072e:  xor      s6,s6,s7                         # Integer
 10732:  add      t2,t2,s6                         # Integer
 10734:  lw       s6,20(sp)                        # Load
 10736:  add      t2,t2,t0                         # Integer
 10738:  slli     s7,t6,0xd                        # Integer
 1073c:  add      s11,s6,t2                        # Integer
 10740:  slli     s6,t6,0xf                        # Integer
 10744:  srli     t2,t6,0x11                       # Integer
 10748:  add      t2,t2,s6                         # Integer
 1074a:  srli     s6,t6,0x13                       # Integer
 1074e:  add      s6,s6,s7                         # Integer
 10750:  xor      t2,t2,s6                         # Integer
 10754:  srli     s6,t6,0xa                        # Integer
 10758:  srli     s7,s2,0x7                        # Integer
 1075c:  add      s3,s3,t5                         # Integer
 1075e:  xor      t2,t2,s6                         # Integer
 10762:  slli     s6,s2,0x19                       # Integer
 10766:  add      t2,t2,s3                         # Integer
 10768:  add      s6,s6,s7                         # Integer
 1076a:  srli     s3,s2,0x12                       # Integer
 1076e:  slli     s7,s2,0xe                        # Integer
 10772:  add      s3,s3,s7                         # Integer
 10774:  xor      s3,s6,s3                         # Integer
 10778:  srli     s6,s2,0x3                        # Integer
 1077c:  xor      s3,s3,s6                         # Integer
 10780:  add      s3,s3,t2                         # Integer
 10782:  slli     s6,s1,0x19                       # Integer
 10786:  srli     t2,s1,0x7                        # Integer
 1078a:  slli     s7,s1,0xe                        # Integer
 1078e:  add      t2,t2,s6                         # Integer
 10790:  srli     s6,s1,0x12                       # Integer
 10794:  add      s6,s6,s7                         # Integer
 10796:  xor      t2,t2,s6                         # Integer
 1079a:  srli     s6,s1,0x3                        # Integer
 1079e:  srli     s7,s11,0x11                      # Integer
 107a2:  add      s2,s2,t4                         # Integer
 107a4:  xor      t2,t2,s6                         # Integer
 107a8:  slli     s6,s11,0xf                       # Integer
 107ac:  add      t2,t2,s2                         # Integer
 107ae:  add      s6,s6,s7                         # Integer
 107b0:  srli     s2,s11,0x13                      # Integer
 107b4:  slli     s7,s11,0xd                       # Integer
 107b8:  add      s2,s2,s7                         # Integer
... 892 weitere Befehle, siehe results/nettle-sha256/hot_blocks.txt
```

### Block 2: `_nettle_sha256_compress` (15,21 %)

2.252 Ausführungen × 307 Befehle = 691.364. Quelle: nettle-sha256.c:237–249

```asm
 102a8:  slli     t4,s5,0x1a                       # Integer
 102ac:  srli     a2,s5,0x6                        # Integer
 102b0:  slli     t5,s5,0x15                       # Integer
 102b4:  add      a2,a2,t4                         # Integer
 102b6:  srli     t4,s5,0xb                        # Integer
 102ba:  add      t4,t4,t5                         # Integer
 102bc:  slli     t6,s5,0x7                        # Integer
 102c0:  srli     t5,s5,0x19                       # Integer
 102c4:  add      t5,t5,t6                         # Integer
 102c6:  xor      a2,a2,t4                         # Integer
 102ca:  lw       t6,0(t3)                         # Load
 102ce:  lw       t4,0(t1) # 101a4 <frame_dummy+0x10> # Load
 102d2:  xor      a2,a2,t5                         # Integer
 102d6:  xor      t5,a7,a6                         # Integer
 102da:  add      t4,t4,t6                         # Integer
 102dc:  and      t5,t5,s5                         # Integer
 102e0:  xor      t5,t5,a6                         # Integer
 102e4:  add      a2,a2,t4                         # Integer
 102e6:  slli     t6,a0,0x1e                       # Integer
 102ea:  srli     t4,a0,0x2                        # Integer
 102ee:  add      a2,a2,t5                         # Integer
 102f0:  add      a2,a2,a5                         # Integer
 102f2:  add      t4,t4,t6                         # Integer
 102f4:  slli     a5,a0,0x13                       # Integer
 102f8:  srli     t6,a0,0xd                        # Integer
 102fc:  add      a5,a5,t6                         # Integer
 102fe:  slli     t5,a0,0xa                        # Integer
 10302:  xor      a5,t4,a5                         # Integer
 10306:  srli     t4,a0,0x16                       # Integer
 1030a:  add      t4,t4,t5                         # Integer
 1030c:  xor      a5,a5,t4                         # Integer
 10310:  xor      t4,a0,a4                         # Integer
 10314:  and      t5,a0,a4                         # Integer
 10318:  and      t4,t4,a3                         # Integer
 1031c:  xor      t4,t4,t5                         # Integer
 10320:  add      a1,a1,a2                         # Integer
 10322:  add      a5,a5,t4                         # Integer
 10324:  add      a5,a5,a2                         # Integer
 10326:  srli     t4,a1,0x6                        # Integer
 1032a:  slli     a2,a1,0x1a                       # Integer
 1032e:  slli     t5,a1,0x15                       # Integer
 10332:  add      t4,t4,a2                         # Integer
 10334:  srli     a2,a1,0xb                        # Integer
 10338:  add      a2,a2,t5                         # Integer
 1033a:  xor      t4,t4,a2                         # Integer
 1033e:  slli     t5,a1,0x7                        # Integer
 10342:  srli     a2,a1,0x19                       # Integer
 10346:  add      a2,a2,t5                         # Integer
 10348:  lw       t6,4(t1)                         # Load
 1034c:  xor      t4,t4,a2                         # Integer
 10350:  lw       a2,4(t3)                         # Load
 10354:  xor      t5,s5,a7                         # Integer
 10358:  and      t5,t5,a1                         # Integer
 1035c:  add      a2,a2,t6                         # Integer
 1035e:  xor      t5,t5,a7                         # Integer
 10362:  add      a6,a6,a2                         # Integer
 10364:  slli     t6,a5,0x1e                       # Integer
 10368:  add      a6,a6,t5                         # Integer
 1036a:  srli     a2,a5,0x2                        # Integer
 1036e:  add      t4,t4,a6                         # Integer
... 247 weitere Befehle, siehe results/nettle-sha256/hot_blocks.txt
```

### Block 3: `_nettle_sha256_compress` (5,95 %)

18.016 Ausführungen × 15 Befehle = 270.240. Quelle: nettle-sha256.c:218–220

```asm
 10246:  lbu      a5,0(a1)                         # Load
 1024a:  lbu      a2,1(a1)                         # Load
 1024e:  lbu      a0,3(a1)                         # Load
 10252:  lbu      a3,2(a1)                         # Load
 10256:  slli     a5,a5,0x18                       # Integer
 10258:  slli     a2,a2,0x10                       # Integer
 1025a:  or       a5,a5,a2                         # Integer
 1025c:  or       a5,a5,a0                         # Integer
 1025e:  slli     a3,a3,0x8                        # Integer
 10260:  or       a5,a5,a3                         # Integer
 10262:  sw       a5,0(a4)                         # Store
 10264:  addi     a4,a4,4                          # Integer
 10266:  addi     a5,sp,128                        # Integer
 10268:  addi     a1,a1,4                          # Integer
 1026a:  bne      a5,a4,10246 <_nettle_sha256_compress+0x20> # Sprung
```

### Block 4: `memcpy` (1,24 %)

11.260 Ausführungen × 5 Befehle = 56.300. Quelle: keine Debug-Information

```asm
 11950:  lbu      a3,0(a1)                         # Load
 11954:  addi     a1,a1,1                          # Integer
 11956:  addi     a5,a5,1                          # Integer
 11958:  sb       a3,-1(a5)                        # Store
 1195c:  bne      a4,a1,11950 <memcpy+0xaa>        # Sprung
```

### Block 5: `_nettle_write_be32` (1,19 %)

4.504 Ausführungen × 12 Befehle = 54.048. Quelle: nettle-sha256.c:140–141

```asm
 101c2:  lbu      a3,3(a4)                         # Load
 101c6:  addi     a5,a5,4                          # Integer
 101c8:  addi     a4,a4,4                          # Integer
 101ca:  sb       a3,-4(a5)                        # Store
 101ce:  lhu      a3,-2(a4)                        # Load
 101d2:  sb       a3,-3(a5)                        # Store
 101d6:  lw       a3,-4(a4)                        # Load
 101da:  srli     a3,a3,0x8                        # Integer
 101dc:  sb       a3,-2(a5)                        # Store
 101e0:  lw       a3,-4(a4)                        # Load
 101e4:  sb       a3,-1(a5)                        # Store
 101e8:  bne      a5,a6,101c2 <_nettle_write_be32+0x14> # Sprung
```
