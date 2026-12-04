# aha-mont64

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 4.989.818 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `slli` | Integer | 807.414 | 363.265 | 16,18 % | 16,18 % |
| `srli` | Integer | 713.757 | 60.544 | 14,30 % | 30,49 % |
| `add` | Integer | 637.630 | 513.226 | 12,78 % | 43,26 % |
| `mv` | Integer | 610.656 | 610.656 | 12,24 % | 55,50 % |
| `or` | Integer | 549.157 | 216.163 | 11,01 % | 66,51 % |
| `addi` | Integer | 295.203 | 212.880 | 5,92 % | 72,42 % |
| `bne` | Sprung | 263.464 | 0 | 5,28 % | 77,70 % |
| `sub` | Integer | 246.911 | 80.885 | 4,95 % | 82,65 % |
| `sltu` | Integer | 197.249 | 0 | 3,95 % | 86,61 % |
| `bltu` | Sprung | 187.317 | 0 | 3,75 % | 90,36 % |
| `srai` | Integer | 184.472 | 0 | 3,70 % | 94,06 % |
| `and` | Integer | 64.804 | 4.260 | 1,30 % | 95,35 % |
| `xor` | Integer | 63.386 | 2 | 1,27 % | 96,63 % |
| `beqz` | Sprung | 47.789 | 12 | 0,96 % | 97,58 % |
| `andi` | Integer | 30.276 | 1 | 0,61 % | 98,19 % |
| `mul` | Integer | 20.353 | 0 | 0,41 % | 98,60 % |
| `mulhu` | Integer | 17.511 | 0 | 0,35 % | 98,95 % |
| `li` | Integer | 13.742 | 13.734 | 0,28 % | 99,22 % |
| `bnez` | Sprung | 12.776 | 4 | 0,26 % | 99,48 % |
| `lw` | Load | 11.432 | 11.405 | 0,23 % | 99,71 % |
| `sw` | Store | 5.461 | 5.260 | 0,11 % | 99,82 % |
| `j` | Sprung | 3.318 | 3.318 | 0,07 % | 99,88 % |
| `ret` | Sprung | 1.435 | 1.435 | 0,03 % | 99,91 % |
| `jal` | Sprung | 1.432 | 1.429 | 0,03 % | 99,94 % |
| `beq` | Sprung | 1.422 | 0 | 0,03 % | 99,97 % |
| `seqz` | Integer | 1.421 | 0 | 0,03 % | 100,00 % |
| `lui` | Integer | 8 | 6 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `snez` | Integer | 4 | 0 | 0,00 % | 100,00 % |
| `lbu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 4.453.961 | 89,26 % |
| Sprung | 518.962 | 10,40 % |
| Load | 11.433 | 0,23 % |
| Store | 5.462 | 0,11 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `benchmark_body` | 4.863.071 | 97,46 % |
| `montmul` | 126.291 | 2,53 % |

## 3. Hot Blocks (16 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `benchmark_body` | `0x1038a`–`0x103ba` | 17 | 30.272 | 10,31 % | 10,31 % | 16 / 17 |
| 2 | `benchmark_body` | `0x10428`–`0x10456` | 17 | 30.272 | 10,31 % | 20,63 % | 16 / 17 |
| 3 | `benchmark_body` | `0x104c2`–`0x104f4` | 17 | 30.272 | 10,31 % | 30,94 % | 16 / 17 |
| 4 | `benchmark_body` | `0x10540`–`0x10576` | 17 | 30.272 | 10,31 % | 41,25 % | 16 / 17 |
| 5 | `benchmark_body` | `0x105b0`–`0x105e0` | 17 | 30.272 | 10,31 % | 51,57 % | 16 / 17 |
| 6 | `benchmark_body` | `0x10616`–`0x10646` | 17 | 30.272 | 10,31 % | 61,88 % | 16 / 17 |
| 7 | `benchmark_body` | `0x106e0`–`0x1070e` | 17 | 30.272 | 10,31 % | 72,19 % | 16 / 17 |
| 8 | `benchmark_body` | `0x105f0`–`0x10606` | 8 | 15.609 | 2,50 % | 74,70 % | 8 / 8 |
| 9 | `benchmark_body` | `0x103ce`–`0x103e2` | 7 | 16.082 | 2,26 % | 76,95 % | 7 / 7 |
| 10 | `benchmark_body` | `0x1071e`–`0x10734` | 8 | 13.244 | 2,12 % | 79,08 % | 8 / 8 |
| 11 | `benchmark_body` | `0x1052c`–`0x1053c` | 6 | 17.501 | 2,10 % | 81,18 % | 5 / 6 |
| 12 | `benchmark_body` | `0x1057a`–`0x1058e` | 8 | 12.771 | 2,05 % | 83,23 % | 7 / 8 |
| 13 | `benchmark_body` | `0x10656`–`0x1066c` | 8 | 11.825 | 1,90 % | 85,12 % | 8 / 8 |
| 14 | `benchmark_body` | `0x10508`–`0x1051c` | 7 | 12.771 | 1,79 % | 86,92 % | 7 / 7 |
| 15 | `montmul` | `0x1019c`–`0x10252` | 57 | 1.419 | 1,62 % | 88,54 % | 56 / 57 |
| 16 | `benchmark_body` | `0x1046a`–`0x1047e` | 7 | 11.352 | 1,59 % | 90,13 % | 7 / 7 |

### Block 1: `benchmark_body` (10,31 %)

30.272 Ausführungen × 17 Befehle = 514.624. Quelle: mont64.c:98–103

```asm
 1038a:  srli     a3,a1,0x1f                       # Integer
 1038e:  srai     a6,a5,0x1f                       # Integer
 10392:  slli     a4,a5,0x1                        # Integer
 10396:  slli     a1,a1,0x1                        # Integer
 10398:  srli     a5,a2,0x1f                       # Integer
 1039c:  add      a4,a4,a3                         # Integer
 1039e:  or       a1,a1,a5                         # Integer
 103a0:  slli     a3,a2,0x1                        # Integer
 103a4:  srli     a5,a0,0x1f                       # Integer
 103a8:  add      a3,a3,a5                         # Integer
 103aa:  or       a7,a6,a4                         # Integer
 103ae:  mv       a5,a4                            # Integer
 103b0:  addi     t1,t1,1 # 10193 <frame_dummy+0x11> # Integer
 103b2:  slli     a0,a0,0x1                        # Integer
 103b4:  or       a6,a6,a1                         # Integer
 103b8:  mv       a2,a3                            # Integer
 103ba:  bltu     a7,s0,103e4 <benchmark_body+0x104> # Sprung
```

### Block 2: `benchmark_body` (10,31 %)

30.272 Ausführungen × 17 Befehle = 514.624. Quelle: mont64.c:98–103

```asm
 10428:  srli     a2,a5,0x1f                       # Integer
 1042c:  srai     a0,a3,0x1f                       # Integer
 10430:  slli     a4,a3,0x1                        # Integer
 10434:  slli     a5,a5,0x1                        # Integer
 10436:  srli     a3,a7,0x1f                       # Integer
 1043a:  add      a4,a4,a2                         # Integer
 1043c:  or       a5,a5,a3                         # Integer
 1043e:  slli     a2,a7,0x1                        # Integer
 10442:  srli     a3,a1,0x1f                       # Integer
 10446:  add      a2,a2,a3                         # Integer
 10448:  or       a6,a0,a4                         # Integer
 1044c:  mv       a3,a4                            # Integer
 1044e:  addi     t1,t1,1                          # Integer
 10450:  slli     a1,a1,0x1                        # Integer
 10452:  or       a0,a0,a5                         # Integer
 10454:  mv       a7,a2                            # Integer
 10456:  bltu     a6,s0,10480 <benchmark_body+0x1a0> # Sprung
```

### Block 3: `benchmark_body` (10,31 %)

30.272 Ausführungen × 17 Befehle = 514.624. Quelle: mont64.c:98–103

```asm
 104c2:  srli     a3,t1,0x1f                       # Integer
 104c6:  slli     a4,s1,0x1                        # Integer
 104ca:  add      a4,a4,a3                         # Integer
 104cc:  slli     t1,t1,0x1                        # Integer
 104ce:  srli     a3,a0,0x1f                       # Integer
 104d2:  srai     a2,s1,0x1f                       # Integer
 104d6:  srli     a1,a5,0x1f                       # Integer
 104da:  or       t1,a3,t1                         # Integer
 104de:  slli     a3,a0,0x1                        # Integer
 104e2:  add      a3,a3,a1                         # Integer
 104e4:  or       a1,a2,a4                         # Integer
 104e8:  mv       s1,a4                            # Integer
 104ea:  addi     s3,s3,1                          # Integer
 104ec:  slli     a5,a5,0x1                        # Integer
 104ee:  or       a2,a2,t1                         # Integer
 104f2:  mv       a0,a3                            # Integer
 104f4:  bltu     a1,s0,1051e <benchmark_body+0x23e> # Sprung
```

### Block 4: `benchmark_body` (10,31 %)

30.272 Ausführungen × 17 Befehle = 514.624. Quelle: mont64.c:193–202

```asm
 10540:  xor      a4,s0,a3                         # Integer
 10544:  xor      a5,s2,a2                         # Integer
 10548:  slli     a6,a4,0x1f                       # Integer
 1054c:  srli     a5,a5,0x1                        # Integer
 1054e:  add      a5,a5,a6                         # Integer
 10550:  slli     t6,a1,0x1f                       # Integer
 10554:  srli     t4,a1,0x1                        # Integer
 10558:  and      a7,s2,a2                         # Integer
 1055c:  srli     t5,a0,0x1                        # Integer
 10560:  andi     a6,a2,1                          # Integer
 10564:  mv       a1,t4                            # Integer
 10566:  and      t3,s0,a3                         # Integer
 1056a:  add      a5,a5,a7                         # Integer
 1056c:  srli     a4,a4,0x1                        # Integer
 1056e:  add      a0,t6,t5                         # Integer
 10572:  srli     t4,a3,0x1                        # Integer
 10576:  beqz     a6,1052c <benchmark_body+0x24c>  # Sprung
```

### Block 5: `benchmark_body` (10,31 %)

30.272 Ausführungen × 17 Befehle = 514.624. Quelle: mont64.c:98–103

```asm
 105b0:  srli     a4,a0,0x1f                       # Integer
 105b4:  slli     a5,a1,0x1                        # Integer
 105b8:  add      a5,a5,a4                         # Integer
 105ba:  slli     a0,a0,0x1                        # Integer
 105bc:  srli     a4,a3,0x1f                       # Integer
 105c0:  srai     a6,a1,0x1f                       # Integer
 105c4:  or       a0,a0,a4                         # Integer
 105c6:  slli     a4,a3,0x1                        # Integer
 105ca:  srli     a3,a2,0x1f                       # Integer
 105ce:  add      a4,a4,a3                         # Integer
 105d0:  or       a7,a6,a5                         # Integer
 105d4:  mv       a1,a5                            # Integer
 105d6:  addi     t5,t5,1                          # Integer
 105d8:  slli     a2,a2,0x1                        # Integer
 105da:  or       a6,a6,a0                         # Integer
 105de:  mv       a3,a4                            # Integer
 105e0:  bltu     a7,s0,10608 <benchmark_body+0x328> # Sprung
```

### Block 6: `benchmark_body` (10,31 %)

30.272 Ausführungen × 17 Befehle = 514.624. Quelle: mont64.c:98–103

```asm
 10616:  srli     a4,a2,0x1f                       # Integer
 1061a:  slli     a5,a3,0x1                        # Integer
 1061e:  add      a5,a5,a4                         # Integer
 10620:  slli     a2,a2,0x1                        # Integer
 10622:  srli     a4,a6,0x1f                       # Integer
 10626:  srai     t3,a3,0x1f                       # Integer
 1062a:  or       a2,a2,a4                         # Integer
 1062c:  srli     a3,a7,0x1f                       # Integer
 10630:  slli     a4,a6,0x1                        # Integer
 10634:  add      a4,a4,a3                         # Integer
 10636:  or       t4,t3,a5                         # Integer
 1063a:  mv       a3,a5                            # Integer
 1063c:  addi     t0,t0,1                          # Integer
 1063e:  slli     a7,a7,0x1                        # Integer
 10640:  or       t3,t3,a2                         # Integer
 10644:  mv       a6,a4                            # Integer
 10646:  bltu     t4,s0,1066e <benchmark_body+0x38e> # Sprung
```

### Block 7: `benchmark_body` (10,31 %)

30.272 Ausführungen × 17 Befehle = 514.624. Quelle: mont64.c:98–103

```asm
 106e0:  srli     a2,a3,0x1f                       # Integer
 106e4:  srai     a0,a5,0x1f                       # Integer
 106e8:  slli     a4,a5,0x1                        # Integer
 106ec:  slli     a3,a3,0x1                        # Integer
 106ee:  srli     a5,a6,0x1f                       # Integer
 106f2:  add      a4,a4,a2                         # Integer
 106f4:  or       a3,a3,a5                         # Integer
 106f6:  slli     a2,a6,0x1                        # Integer
 106fa:  srli     a5,a1,0x1f                       # Integer
 106fe:  add      a2,a2,a5                         # Integer
 10700:  or       a7,a0,a4                         # Integer
 10704:  mv       a5,a4                            # Integer
 10706:  addi     s3,s3,1                          # Integer
 10708:  slli     a1,a1,0x1                        # Integer
 1070a:  or       a0,a0,a3                         # Integer
 1070c:  mv       a6,a2                            # Integer
 1070e:  bltu     a7,s0,10736 <benchmark_body+0x456> # Sprung
```

### Block 8: `benchmark_body` (2,50 %)

15.609 Ausführungen × 8 Befehle = 124.872. Quelle: mont64.c:105–106

```asm
 105f0:  sltu     a1,a0,t3                         # Integer
 105f4:  sub      a5,a5,s0                         # Integer
 105f6:  sub      a1,a5,a1                         # Integer
 105fa:  addi     a5,a2,1                          # Integer
 105fe:  sltu     a3,a5,a2                         # Integer
 10602:  mv       a0,t3                            # Integer
 10604:  add      a3,a3,a4                         # Integer
 10606:  mv       a2,a5                            # Integer
```

### Block 9: `benchmark_body` (2,26 %)

16.082 Ausführungen × 7 Befehle = 112.574. Quelle: mont64.c:105–106

```asm
 103ce:  sltu     a1,a1,t4                         # Integer
 103d2:  sltu     a0,t3,a0                         # Integer
 103d6:  sub      a4,a4,s0                         # Integer
 103d8:  add      a2,a0,a3                         # Integer
 103dc:  sub      a5,a4,a1                         # Integer
 103e0:  mv       a0,t3                            # Integer
 103e2:  mv       a1,t4                            # Integer
```

### Block 10: `benchmark_body` (2,12 %)

13.244 Ausführungen × 8 Befehle = 105.952. Quelle: mont64.c:105–106

```asm
 1071e:  sltu     a5,a3,t3                         # Integer
 10722:  sub      a4,a4,s0                         # Integer
 10724:  sub      a5,a4,a5                         # Integer
 10728:  addi     a4,a1,1                          # Integer
 1072c:  sltu     a6,a4,a1                         # Integer
 10730:  mv       a3,t3                            # Integer
 10732:  add      a6,a6,a2                         # Integer
 10734:  mv       a1,a4                            # Integer
```

### Block 11: `benchmark_body` (2,10 %)

17.501 Ausführungen × 6 Befehle = 105.006. Quelle: mont64.c:190–195

```asm
 1052c:  slli     a4,a3,0x1f                       # Integer
 10530:  srli     a5,a2,0x1                        # Integer
 10534:  addi     s3,s3,-1                         # Integer
 10536:  add      a2,a4,a5                         # Integer
 1053a:  mv       a3,t4                            # Integer
 1053c:  beqz     s3,10592 <benchmark_body+0x2b2>  # Sprung
```

### Block 12: `benchmark_body` (2,05 %)

12.771 Ausführungen × 8 Befehle = 102.168. Quelle: mont64.c:190–203

```asm
 1057a:  sltu     a7,a5,a7                         # Integer
 1057e:  add      t3,t3,a4                         # Integer
 10580:  mv       a2,a5                            # Integer
 10582:  addi     s3,s3,-1                         # Integer
 10584:  add      a5,a1,s8                         # Integer
 10588:  add      a3,a7,t3                         # Integer
 1058c:  mv       a1,a5                            # Integer
 1058e:  bnez     s3,10540 <benchmark_body+0x260>  # Sprung
```

### Block 13: `benchmark_body` (1,90 %)

11.825 Ausführungen × 8 Befehle = 94.600. Quelle: mont64.c:105–106

```asm
 10656:  sltu     a3,a2,t5                         # Integer
 1065a:  sub      a5,a5,s0                         # Integer
 1065c:  sub      a3,a5,a3                         # Integer
 10660:  addi     a5,a7,1                          # Integer
 10664:  sltu     a6,a5,a7                         # Integer
 10668:  mv       a2,t5                            # Integer
 1066a:  add      a6,a6,a4                         # Integer
 1066c:  mv       a7,a5                            # Integer
```

### Block 14: `benchmark_body` (1,79 %)

12.771 Ausführungen × 7 Befehle = 89.397. Quelle: mont64.c:105–106

```asm
 10508:  sltu     t1,t1,a7                         # Integer
 1050c:  sltu     a5,a6,a5                         # Integer
 10510:  sub      a4,a4,s0                         # Integer
 10512:  add      a0,a5,a3                         # Integer
 10516:  sub      s1,a4,t1                         # Integer
 1051a:  mv       a5,a6                            # Integer
 1051c:  mv       t1,a7                            # Integer
```

### Block 15: `montmul` (1,62 %)

1.419 Ausführungen × 57 Befehle = 80.883. Quelle: mont64.c:67–135

```asm
 1019c:  mul      t1,a1,a2                         # Integer
 101a0:  mulhu    t3,a0,a2                         # Integer
 101a4:  mul      t4,a0,a3                         # Integer
 101a8:  add      t3,t3,t1                         # Integer
 101aa:  sltu     t1,t3,t1                         # Integer
 101ae:  mul      t5,a0,a2                         # Integer
 101b2:  add      t3,t3,t4                         # Integer
 101b4:  sltu     t6,t3,t4                         # Integer
 101b8:  mul      t0,t3,a6                         # Integer
 101bc:  mul      a7,a7,t5                         # Integer
 101c0:  mulhu    t4,a6,t5                         # Integer
 101c4:  add      a7,a7,t0                         # Integer
 101c6:  mulhu    a2,a1,a2                         # Integer
 101ca:  add      a7,a7,t4                         # Integer
 101cc:  mul      a6,a6,t5                         # Integer
 101d0:  add      t4,t1,a2                         # Integer
 101d4:  mul      t1,a1,a3                         # Integer
 101d8:  mulhu    a0,a0,a3                         # Integer
 101dc:  add      t1,t1,t4                         # Integer
 101de:  mul      a2,a7,a4                         # Integer
 101e2:  add      a0,a0,t6                         # Integer
 101e4:  sltu     t6,t1,t4                         # Integer
 101e8:  add      a0,a0,t1                         # Integer
 101ea:  sltu     t1,a0,t1                         # Integer
 101ee:  mulhu    t4,a6,a4                         # Integer
 101f2:  mulhu    a1,a1,a3                         # Integer
 101f6:  add      a3,a2,t4                         # Integer
 101fa:  sltu     a2,a3,a2                         # Integer
 101fe:  mul      t4,a6,a5                         # Integer
 10202:  add      t6,t6,a1                         # Integer
 10204:  add      t1,t1,t6                         # Integer
 10206:  mulhu    a1,a7,a4                         # Integer
 1020a:  add      t6,t4,a3                         # Integer
 1020e:  sltu     a3,t6,t4                         # Integer
 10212:  mul      t4,a7,a5                         # Integer
 10216:  add      a2,a2,a1                         # Integer
 10218:  mulhu    a7,a7,a5                         # Integer
 1021c:  add      a1,t4,a0                         # Integer
 10220:  add      a2,a2,a1                         # Integer
 10222:  sltu     t4,a1,t4                         # Integer
 10226:  sltu     a1,a2,a1                         # Integer
 1022a:  mulhu    t0,a6,a5                         # Integer
 1022e:  add      a7,a7,t1                         # Integer
 10230:  add      t4,t4,a7                         # Integer
 10232:  add      a1,a1,t4                         # Integer
 10234:  mul      a6,a6,a4                         # Integer
 10238:  add      a3,a3,t0                         # Integer
 1023a:  add      a3,a3,a2                         # Integer
 1023c:  sltu     a2,a3,a2                         # Integer
 10240:  add      a2,a2,a1                         # Integer
 10242:  mv       a7,a2                            # Integer
 10244:  mv       a1,a3                            # Integer
 10246:  add      t4,a6,t5                         # Integer
 1024a:  sltu     a6,t4,a6                         # Integer
 1024e:  add      a6,a6,t3                         # Integer
 10250:  add      a6,a6,t6                         # Integer
 10252:  bltu     a6,t3,102c2 <montmul+0x126>      # Sprung
```

### Block 16: `benchmark_body` (1,59 %)

11.352 Ausführungen × 7 Befehle = 79.464. Quelle: mont64.c:105–106

```asm
 1046a:  sltu     a5,a5,t4                         # Integer
 1046e:  sltu     a1,t3,a1                         # Integer
 10472:  sub      a4,a4,s0                         # Integer
 10474:  add      a7,a1,a2                         # Integer
 10478:  sub      a3,a4,a5                         # Integer
 1047c:  mv       a1,t3                            # Integer
 1047e:  mv       a5,t4                            # Integer
```
