# edn

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 3.266.961 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `lh` | Load | 767.275 | 0 | 23,49 % | 23,49 % |
| `addi` | Integer | 707.714 | 694.610 | 21,66 % | 45,15 % |
| `add` | Integer | 595.409 | 566.052 | 18,23 % | 63,37 % |
| `mul` | Integer | 540.462 | 0 | 16,54 % | 79,92 % |
| `bne` | Sprung | 333.749 | 0 | 10,22 % | 90,13 % |
| `sw` | Store | 71.861 | 32.900 | 2,20 % | 92,33 % |
| `srai` | Integer | 60.846 | 42.066 | 1,86 % | 94,20 % |
| `lw` | Load | 54.129 | 37.561 | 1,66 % | 95,85 % |
| `sh` | Store | 31.078 | 0 | 0,95 % | 96,80 % |
| `slli` | Integer | 25.423 | 13.121 | 0,78 % | 97,58 % |
| `lhu` | Load | 17.548 | 0 | 0,54 % | 98,12 % |
| `sub` | Integer | 17.389 | 2 | 0,53 % | 98,65 % |
| `li` | Integer | 14.049 | 13.714 | 0,43 % | 99,08 % |
| `mv` | Integer | 13.787 | 13.787 | 0,42 % | 99,50 % |
| `sra` | Integer | 10.496 | 0 | 0,32 % | 99,82 % |
| `lui` | Integer | 2.071 | 2.069 | 0,06 % | 99,89 % |
| `bnez` | Sprung | 1.317 | 4 | 0,04 % | 99,93 % |
| `srli` | Integer | 1.312 | 0 | 0,04 % | 99,97 % |
| `ret` | Sprung | 346 | 346 | 0,01 % | 99,98 % |
| `jal` | Sprung | 343 | 340 | 0,01 % | 99,99 % |
| `bltu` | Sprung | 221 | 0 | 0,01 % | 100,00 % |
| `j` | Sprung | 89 | 89 | 0,00 % | 100,00 % |
| `beqz` | Sprung | 18 | 14 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `andi` | Integer | 4 | 1 | 0,00 % | 100,00 % |
| `beq` | Sprung | 3 | 0 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 2 | 0 | 0,00 % | 100,00 % |
| `seqz` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `lbu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 1.988.972 | 60,88 % |
| Load | 838.953 | 25,68 % |
| Sprung | 336.096 | 10,29 % |
| Store | 102.940 | 3,15 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `fir` | 1.472.310 | 45,07 % |
| `fir_no_red_ld` | 1.037.710 | 31,76 % |
| `benchmark_body.isra.0` | 458.394 | 14,03 % |
| `jpegdct` | 209.264 | 6,41 % |
| `iir1` | 86.428 | 2,65 % |

## 3. Hot Blocks (10 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `fir` | `0x101b0`–`0x101c2` | 7 | 205.000 | 43,92 % | 43,92 % | 4 / 7 |
| 2 | `fir_no_red_ld` | `0x101f2`–`0x1021e` | 15 | 65.600 | 30,12 % | 74,04 % | 10 / 15 |
| 3 | `jpegdct` | `0x102fe`–`0x10450` | 106 | 1.312 | 4,26 % | 78,30 % | 73 / 106 |
| 4 | `benchmark_body.isra.0` | `0x10588`–`0x105a2` | 10 | 12.300 | 3,76 % | 82,07 % | 6 / 10 |
| 5 | `benchmark_body.isra.0` | `0x105b0`–`0x105c8` | 9 | 12.300 | 3,39 % | 85,45 % | 6 / 9 |
| 6 | `benchmark_body.isra.0` | `0x10602`–`0x10626` | 12 | 8.118 | 2,98 % | 88,44 % | 8 / 12 |
| 7 | `iir1` | `0x10244`–`0x10286` | 21 | 4.100 | 2,64 % | 91,07 % | 12 / 21 |
| 8 | `benchmark_body.isra.0` | `0x1056e`–`0x10580` | 9 | 8.200 | 2,26 % | 93,33 % | 4 / 9 |
| 9 | `jpegdct` | `0x102dc`–`0x102fa` | 11 | 5.248 | 1,77 % | 95,10 % | 6 / 11 |
| 10 | `fir_no_red_ld` | `0x10222`–`0x10236` | 8 | 4.100 | 1,00 % | 96,10 % | 5 / 8 |

### Block 1: `fir` (43,92 %)

205.000 Ausführungen × 7 Befehle = 1.435.000. Quelle: libedn.c:99–101

```asm
 101b0:  lh       a4,0(a5)                         # Load
 101b4:  lh       a0,0(a3)                         # Load
 101b8:  addi     a5,a5,2                          # Integer
 101ba:  addi     a3,a3,2                          # Integer
 101bc:  mul      a4,a4,a0                         # Integer
 101c0:  add      a2,a2,a4                         # Integer
 101c2:  bne      a6,a5,101b0 <fir+0x14>           # Sprung
```

### Block 2: `fir_no_red_ld` (30,12 %)

65.600 Ausführungen × 15 Befehle = 984.000. Quelle: libedn.c:125–134

```asm
 101f2:  lh       a2,0(a7)                         # Load
 101f6:  lh       a3,0(a5)                         # Load
 101fa:  lh       a4,2(a7)                         # Load
 101fe:  mul      t3,t1,a2                         # Integer
 10202:  lh       t1,2(a5)                         # Load
 10206:  addi     a5,a5,4                          # Integer
 10208:  addi     a7,a7,4                          # Integer
 1020a:  mul      a2,a2,a3                         # Integer
 1020e:  add      a6,a6,t3                         # Integer
 10210:  mul      a3,a3,a4                         # Integer
 10214:  add      a0,a0,a2                         # Integer
 10216:  mul      a4,t1,a4                         # Integer
 1021a:  add      a6,a6,a3                         # Integer
 1021c:  add      a0,a0,a4                         # Integer
 1021e:  bne      t4,a5,101f2 <fir_no_red_ld+0x1a> # Sprung
```

### Block 3: `jpegdct` (4,26 %)

1.312 Ausführungen × 106 Befehle = 139.072. Quelle: libedn.c:236–262

```asm
 102fe:  lw       a7,28(sp)                        # Load
 10300:  lw       a6,24(sp)                        # Load
 10302:  lw       a0,16(sp)                        # Load
 10304:  lw       s0,20(sp)                        # Load
 10306:  add      s1,a5,s9                         # Integer
 1030a:  add      a3,a0,a7                         # Integer
 1030e:  sub      a0,a0,a7                         # Integer
 10312:  add      a7,s0,a6                         # Integer
 10316:  sub      s0,s0,a6                         # Integer
 1031a:  add      a6,a3,a7                         # Integer
 1031e:  sra      a6,a6,s5                         # Integer
 10322:  sub      a3,a3,a7                         # Integer
 10326:  sh       a6,0(a5)                         # Store
 1032a:  sra      a3,a3,s5                         # Integer
 1032e:  add      a6,a5,s8                         # Integer
 10332:  sh       a3,0(a6)                         # Store
 10336:  lh       a7,18(a1)                        # Load
 1033a:  lh       t5,20(a1)                        # Load
 1033e:  add      a3,s0,a0                         # Integer
 10342:  mul      a7,a7,a0                         # Integer
 10346:  lw       s2,32(sp)                        # Load
 10348:  lw       a0,44(sp)                        # Load
 1034a:  add      s7,a4,t1                         # Integer
 1034e:  lw       t2,36(sp)                        # Load
 10350:  lw       a6,40(sp)                        # Load
 10352:  add      s3,s2,a0                         # Integer
 10356:  mul      a3,a3,t5                         # Integer
 1035a:  slli     s3,s3,0x10                       # Integer
 1035c:  add      t6,s2,a6                         # Integer
 10360:  sra      a7,a7,a2                         # Integer
 10364:  add      t5,a0,t2                         # Integer
 10368:  srai     s3,s3,0x10                       # Integer
 1036c:  add      s6,a4,s10                        # Integer
 10370:  addi     t4,t4,-1                         # Integer
 10372:  slli     t4,t4,0x10                       # Integer
 10374:  srli     t4,t4,0x10                       # Integer
 10378:  add      a7,a7,a3                         # Integer
 1037a:  sh       a7,0(s1)                         # Store
 1037e:  lh       a7,22(a1)                        # Load
 10382:  add      s1,t6,t5                         # Integer
 10386:  slli     s1,s1,0x10                       # Integer
 10388:  mul      a7,a7,s0                         # Integer
 1038c:  slli     t6,t6,0x10                       # Integer
 1038e:  srai     s1,s1,0x10                       # Integer
 10390:  srai     t6,t6,0x10                       # Integer
 10394:  add      s0,t2,a6                         # Integer
 10398:  slli     t5,t5,0x10                       # Integer
 1039a:  slli     s0,s0,0x10                       # Integer
 1039c:  srai     t5,t5,0x10                       # Integer
 103a0:  srai     s0,s0,0x10                       # Integer
 103a2:  sra      a7,a7,a2                         # Integer
 103a6:  add      a3,a3,a7                         # Integer
 103a8:  sh       a3,0(s7)                         # Store
 103ac:  lh       a7,4(a1)                         # Load
 103b0:  lhu      a3,8(a1)                         # Load
 103b4:  mul      a7,s3,a7                         # Integer
 103b8:  lh       s3,16(a1)                        # Load
 103bc:  mul      a3,s2,a3                         # Integer
 103c0:  lh       s2,2(a1)                         # Load
 103c4:  sw       a7,16(sp)                        # Store
... 46 weitere Befehle, siehe results/edn/hot_blocks.txt
```

### Block 4: `benchmark_body.isra.0` (3,76 %)

12.300 Ausführungen × 10 Befehle = 123.000. Quelle: libedn.c:63–64

```asm
 10588:  lh       a2,0(a3)                         # Load
 1058c:  lhu      a1,0(a4)                         # Load
 10590:  addi     a4,a4,2                          # Integer
 10592:  slli     a5,a2,0x1                        # Integer
 10596:  add      a5,a5,a2                         # Integer
 10598:  srai     a5,a5,0xf                        # Integer
 1059a:  add      a5,a5,a1                         # Integer
 1059c:  sh       a5,-2(a4)                        # Store
 105a0:  addi     a3,a3,2                          # Integer
 105a2:  bne      s11,a4,10588 <benchmark_body.isra.0+0xe4> # Sprung
```

### Block 5: `benchmark_body.isra.0` (3,39 %)

12.300 Ausführungen × 9 Befehle = 110.700. Quelle: libedn.c:77–80

```asm
 105b0:  lh       a5,0(a4)                         # Load
 105b4:  lh       a3,0(a2)                         # Load
 105b8:  addi     a4,a4,2                          # Integer
 105ba:  addi     a2,a2,2                          # Integer
 105bc:  mul      a3,a3,a5                         # Integer
 105c0:  mul      a5,a5,a5                         # Integer
 105c4:  add      a0,a0,a3                         # Integer
 105c6:  add      a1,a1,a5                         # Integer
 105c8:  bne      s10,a4,105b0 <benchmark_body.isra.0+0x10c> # Sprung
```

### Block 6: `benchmark_body.isra.0` (2,98 %)

8.118 Ausführungen × 12 Befehle = 97.416. Quelle: libedn.c:150–153

```asm
 10602:  lh       a2,0(a4)                         # Load
 10606:  lh       a5,0(a3)                         # Load
 1060a:  addi     a4,a4,-2                         # Integer
 1060c:  addi     a3,a3,-2                         # Integer
 1060e:  mul      a1,a2,a5                         # Integer
 10612:  sub      s8,s8,a1                         # Integer
 10616:  srai     a1,s8,0x10                       # Integer
 1061a:  mul      a5,a5,a1                         # Integer
 1061e:  srai     a5,a5,0x10                       # Integer
 10620:  add      a5,a5,a2                         # Integer
 10622:  sh       a5,4(a4)                         # Store
 10626:  bne      s7,a4,10602 <benchmark_body.isra.0+0x15e> # Sprung
```

### Block 7: `iir1` (2,64 %)

4.100 Ausführungen × 21 Befehle = 86.100. Quelle: libedn.c:170–177

```asm
 10244:  lw       a7,0(a3)                         # Load
 10248:  lh       a4,4(a0)                         # Load
 1024c:  lw       t3,4(a3)                         # Load
 10250:  lh       t1,6(a0)                         # Load
 10254:  lh       a6,2(a0)                         # Load
 10258:  lh       a5,0(a0)                         # Load
 1025c:  mul      a4,a4,a7                         # Integer
 10260:  sw       a7,4(a3)                         # Store
 10264:  addi     a0,a0,8                          # Integer
 10266:  addi     a3,a3,8                          # Integer
 10268:  mul      t1,t1,t3                         # Integer
 1026c:  mul      a6,a6,t3                         # Integer
 10270:  add      a4,a4,t1                         # Integer
 10272:  srai     a4,a4,0xf                        # Integer
 10274:  add      a4,a4,a1                         # Integer
 10276:  sw       a4,-8(a3)                        # Store
 1027a:  mul      a5,a5,a7                         # Integer
 1027e:  add      a5,a5,a6                         # Integer
 10280:  srai     a5,a5,0xf                        # Integer
 10282:  add      a1,a5,a4                         # Integer
 10286:  bne      a0,t4,10244 <iir1+0x8>           # Sprung
```

### Block 8: `benchmark_body.isra.0` (2,26 %)

8.200 Ausführungen × 9 Befehle = 73.800. Quelle: libedn.c:365–368

```asm
 1056e:  lw       a0,0(a3)                         # Load
 10570:  lw       a1,0(a2)                         # Load
 10572:  addi     a5,a5,4                          # Integer
 10574:  sw       a0,0(a4)                         # Store
 10576:  sw       a1,-4(a5)                        # Store
 1057a:  addi     a3,a3,4                          # Integer
 1057c:  addi     a2,a2,4                          # Integer
 1057e:  addi     a4,a4,4                          # Integer
 10580:  bne      s9,a5,1056e <benchmark_body.isra.0+0xca> # Sprung
```

### Block 9: `jpegdct` (1,77 %)

5.248 Ausführungen × 11 Befehle = 57.728. Quelle: libedn.c:238–241

```asm
 102dc:  lh       a3,0(t5)                         # Load
 102e0:  lh       t6,0(a6)                         # Load
 102e4:  addi     a0,a0,-4                         # Integer
 102e6:  add      t5,t5,t3                         # Integer
 102e8:  add      t2,a3,t6                         # Integer
 102ec:  sw       t2,0(a7)                         # Store
 102f0:  sub      a3,a3,t6                         # Integer
 102f4:  sw       a3,32(a0)                        # Store
 102f6:  add      a6,a6,t1                         # Integer
 102f8:  addi     a7,a7,4                          # Integer
 102fa:  bne      a0,sp,102dc <jpegdct+0x4e>       # Sprung
```

### Block 10: `fir_no_red_ld` (1,00 %)

4.100 Ausführungen × 8 Befehle = 32.800. Quelle: libedn.c:120–137

```asm
 10222:  srai     a6,a6,0xf                        # Integer
 10226:  srai     a0,a0,0xf                        # Integer
 10228:  sw       a6,0(t5)                         # Store
 1022c:  sw       a0,4(t5)                         # Store
 10230:  addi     t6,t6,2                          # Integer
 10232:  addi     t5,t5,8                          # Integer
 10234:  addi     t4,t4,4                          # Integer
 10236:  bne      t6,t0,101e4 <fir_no_red_ld+0xc>  # Sprung
```
