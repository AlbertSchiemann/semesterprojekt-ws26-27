# nettle-aes

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 4.142.387 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `lw` | Load | 694.912 | 104.312 | 16,78 % | 16,78 % |
| `add` | Integer | 642.340 | 608.767 | 15,51 % | 32,28 % |
| `slli` | Integer | 610.459 | 594.826 | 14,74 % | 47,02 % |
| `xor` | Integer | 553.322 | 81.158 | 13,36 % | 60,38 % |
| `srli` | Integer | 502.348 | 46.200 | 12,13 % | 72,50 % |
| `andi` | Integer | 452.764 | 1 | 10,93 % | 83,43 % |
| `addi` | Integer | 344.666 | 68.121 | 8,32 % | 91,75 % |
| `lbu` | Load | 93.888 | 0 | 2,27 % | 94,02 % |
| `or` | Integer | 68.838 | 12.628 | 1,66 % | 95,68 % |
| `bne` | Sprung | 43.225 | 0 | 1,04 % | 96,73 % |
| `sb` | Store | 39.425 | 0 | 0,95 % | 97,68 % |
| `mv` | Integer | 20.263 | 20.260 | 0,49 % | 98,17 % |
| `sw` | Store | 20.208 | 12.145 | 0,49 % | 98,65 % |
| `beqz` | Sprung | 15.339 | 7.098 | 0,37 % | 99,02 % |
| `and` | Integer | 8.521 | 513 | 0,21 % | 99,23 % |
| `seqz` | Integer | 8.521 | 0 | 0,21 % | 99,44 % |
| `remu` | Integer | 8.008 | 0 | 0,19 % | 99,63 % |
| `beq` | Sprung | 7.164 | 0 | 0,17 % | 99,80 % |
| `bgeu` | Sprung | 2.696 | 0 | 0,07 % | 99,87 % |
| `lui` | Integer | 1.398 | 1.398 | 0,03 % | 99,90 % |
| `li` | Integer | 1.103 | 943 | 0,03 % | 99,93 % |
| `sub` | Integer | 1.056 | 2 | 0,03 % | 99,95 % |
| `bltu` | Sprung | 555 | 0 | 0,01 % | 99,97 % |
| `ret` | Sprung | 402 | 402 | 0,01 % | 99,98 % |
| `jal` | Sprung | 399 | 156 | 0,01 % | 99,99 % |
| `j` | Sprung | 237 | 237 | 0,01 % | 99,99 % |
| `xori` | Integer | 154 | 0 | 0,00 % | 100,00 % |
| `sltiu` | Integer | 154 | 0 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `bnez` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 3.223.924 | 77,83 % |
| Load | 788.800 | 19,04 % |
| Sprung | 70.030 | 1,69 % |
| Store | 59.633 | 1,44 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `_nettle_aes_encrypt.part.0` | 1.870.485 | 45,15 % |
| `_nettle_aes_decrypt.part.0` | 1.854.468 | 44,77 % |
| `_aes_set_key.part.0` | 261.801 | 6,32 % |
| `_nettle_aes_invert` | 147.917 | 3,57 % |

## 3. Hot Blocks (10 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `_nettle_aes_decrypt.part.0` | `0x107e4`–`0x10926` | 102 | 16.016 | 39,44 % | 39,44 % | 81 / 102 |
| 2 | `_nettle_aes_encrypt.part.0` | `0x10446`–`0x1051c` | 66 | 16.016 | 25,52 % | 64,96 % | 47 / 66 |
| 3 | `_nettle_aes_encrypt.part.0` | `0x103ce`–`0x1043e` | 36 | 16.016 | 13,92 % | 78,87 % | 35 / 36 |
| 4 | `_nettle_aes_encrypt.part.0` | `0x1052e`–`0x106d0` | 123 | 1.232 | 3,66 % | 82,53 % | 86 / 123 |
| 5 | `_nettle_aes_decrypt.part.0` | `0x10938`–`0x10ad6` | 123 | 1.232 | 3,66 % | 86,19 % | 86 / 123 |
| 6 | `_aes_set_key.part.0` | `0x1024a`–`0x10288` | 18 | 8.008 | 3,48 % | 89,67 % | 17 / 18 |
| 7 | `_nettle_aes_invert` | `0x10b48`–`0x10b9e` | 32 | 4.004 | 3,09 % | 92,76 % | 25 / 32 |
| 8 | `_nettle_aes_encrypt.part.0` | `0x1031c`–`0x103c6` | 49 | 1.232 | 1,46 % | 94,22 % | 28 / 49 |
| 9 | `_nettle_aes_decrypt.part.0` | `0x10730`–`0x107dc` | 49 | 1.232 | 1,46 % | 95,68 % | 28 / 49 |
| 10 | `_aes_set_key.part.0` | `0x10238`–`0x10246` | 7 | 7.084 | 1,20 % | 96,87 % | 4 / 7 |

### Block 1: `_nettle_aes_decrypt.part.0` (39,44 %)

16.016 Ausführungen × 102 Befehle = 1.633.632. Quelle: nettle-aes.c:998–1003

```asm
 107e4:  srli     t0,a6,0x18                       # Integer
 107e8:  zext.b   s9,t1                            # Integer
 107ec:  zext.b   a5,a3                            # Integer
 107f0:  addi     t0,t0,832                        # Integer
 107f4:  srli     s8,a3,0x18                       # Integer
 107f8:  srli     a1,t1,0x18                       # Integer
 107fc:  zext.b   t2,a6                            # Integer
 10800:  srli     t3,a6,0x8                        # Integer
 10804:  srli     t5,a3,0x8                        # Integer
 10808:  srli     t4,t1,0x8                        # Integer
 1080c:  srli     a3,a3,0x10                       # Integer
 1080e:  srli     t1,t1,0x10                       # Integer
 10812:  slli     s9,s9,0x2                        # Integer
 10814:  srli     a6,a6,0x10                       # Integer
 10818:  slli     a5,a5,0x2                        # Integer
 1081a:  slli     t0,t0,0x2                        # Integer
 1081c:  zext.b   a4,a7                            # Integer
 10820:  srli     s10,a7,0x18                      # Integer
 10824:  add      s9,s9,a2                         # Integer
 10826:  zext.b   a6,a6                            # Integer
 1082a:  zext.b   s11,a3                           # Integer
 1082e:  add      t0,t0,a2                         # Integer
 10830:  zext.b   a3,t1                            # Integer
 10834:  addi     a1,a1,832                        # Integer
 10838:  add      a5,a5,a2                         # Integer
 1083a:  lw       t1,256(s9)                       # Load
 1083e:  lw       a5,256(a5)                       # Load
 10842:  addi     s9,a6,576                        # Integer
 10846:  addi     s10,s10,832                      # Integer
 1084a:  lw       a6,0(t0)                         # Load
 1084e:  slli     a1,a1,0x2                        # Integer
 10850:  slli     a4,a4,0x2                        # Integer
 10852:  addi     a3,a3,576                        # Integer
 10856:  slli     s10,s10,0x2                      # Integer
 10858:  slli     t2,t2,0x2                        # Integer
 1085a:  add      a1,a1,a2                         # Integer
 1085c:  add      a4,a4,a2                         # Integer
 1085e:  slli     a3,a3,0x2                        # Integer
 10860:  lw       a1,0(a1)                         # Load
 10862:  add      a3,a3,a2                         # Integer
 10864:  lw       a4,256(a4)                       # Load
 10868:  addi     s8,s8,832                        # Integer
 1086c:  add      s10,s10,a2                       # Integer
 1086e:  add      t2,t2,a2                         # Integer
 10870:  xor      a6,a5,a6                         # Integer
 10874:  lw       s10,0(s10)                       # Load
 10878:  lw       a5,0(a3)                         # Load
 1087a:  srli     t6,a7,0x8                        # Integer
 1087e:  lw       a3,12(a0)                        # Load
 10880:  lw       t2,256(t2)                       # Load
 10884:  slli     s8,s8,0x2                        # Integer
 10886:  srli     a7,a7,0x10                       # Integer
 1088a:  zext.b   t6,t6                            # Integer
 1088e:  zext.b   t3,t3                            # Integer
 10892:  zext.b   t5,t5                            # Integer
 10896:  zext.b   t4,t4                            # Integer
 1089a:  add      s8,s8,a2                         # Integer
 1089c:  zext.b   a7,a7                            # Integer
 108a0:  xor      a4,a4,a1                         # Integer
 108a2:  lw       s8,0(s8)                         # Load
... 42 weitere Befehle, siehe results/nettle-aes/hot_blocks.txt
```

### Block 2: `_nettle_aes_encrypt.part.0` (25,52 %)

16.016 Ausführungen × 66 Befehle = 1.057.056. Quelle: nettle-aes.c:946–951

```asm
 10446:  lw       t4,0(t4)                         # Load
 1044a:  srli     t5,t1,0x8                        # Integer
 1044e:  addi     a7,a6,576                        # Integer
 10452:  lw       s8,0(s8)                         # Load
 10456:  lw       a6,256(s7)                       # Load
 1045a:  lw       t2,256(t2)                       # Load
 1045e:  slli     a4,a4,0x2                        # Integer
 10460:  slli     a5,a5,0x2                        # Integer
 10462:  srli     t1,t1,0x10                       # Integer
 10466:  addi     a3,a3,576                        # Integer
 1046a:  addi     t3,t3,576                        # Integer
 1046e:  zext.b   t0,t0                            # Integer
 10472:  zext.b   t6,t6                            # Integer
 10476:  zext.b   t5,t5                            # Integer
 1047a:  add      a4,a4,a2                         # Integer
 1047c:  add      a5,a5,a2                         # Integer
 1047e:  zext.b   t1,t1                            # Integer
 10482:  slli     s11,s11,0x2                      # Integer
 10484:  slli     a7,a7,0x2                        # Integer
 10486:  slli     a3,a3,0x2                        # Integer
 10488:  slli     t3,t3,0x2                        # Integer
 1048a:  lw       a4,0(a4)                         # Load
 1048c:  add      s11,s11,a2                       # Integer
 1048e:  add      a7,a7,a2                         # Integer
 10490:  add      a3,a3,a2                         # Integer
 10492:  add      t3,t3,a2                         # Integer
 10494:  lw       a5,256(a5)                       # Load
 10498:  slli     t0,t0,0x2                        # Integer
 1049a:  slli     t6,t6,0x2                        # Integer
 1049c:  addi     t1,t1,576                        # Integer
 104a0:  slli     t5,t5,0x2                        # Integer
 104a2:  lw       s7,1280(s11)                     # Load
 104a6:  xor      s8,s9,s8                         # Integer
 104aa:  lw       s11,0(a7)                        # Load
 104ae:  lw       s9,0(a1)                         # Load
 104b2:  lw       a7,0(a3)                         # Load
 104b6:  xor      a6,a6,s10                        # Integer
 104ba:  lw       a3,0(t3)                         # Load
 104be:  lw       s10,4(a1)                        # Load
 104c2:  lw       t3,8(a1)                         # Load
 104c6:  xor      t2,t2,t4                         # Integer
 104ca:  add      t0,t0,a2                         # Integer
 104cc:  lw       t4,12(a1)                        # Load
 104d0:  add      t6,t6,a2                         # Integer
 104d2:  slli     t1,t1,0x2                        # Integer
 104d4:  add      t5,t5,a2                         # Integer
 104d6:  add      t1,t1,a2                         # Integer
 104d8:  lw       t0,1280(t0)                      # Load
 104dc:  lw       t6,1280(t6)                      # Load
 104e0:  lw       t5,1280(t5)                      # Load
 104e4:  xor      a5,a5,a4                         # Integer
 104e6:  lw       a4,0(t1)                         # Load
 104ea:  xor      s9,s8,s9                         # Integer
 104ee:  xor      a6,a6,s10                        # Integer
 104f2:  xor      a5,a5,t3                         # Integer
 104f6:  xor      t2,t2,t4                         # Integer
 104fa:  xor      s9,s9,s7                         # Integer
 104fe:  xor      a6,a6,t0                         # Integer
 10502:  xor      a5,a5,t6                         # Integer
 10506:  xor      t2,t2,t5                         # Integer
... 6 weitere Befehle, siehe results/nettle-aes/hot_blocks.txt
```

### Block 3: `_nettle_aes_encrypt.part.0` (13,92 %)

16.016 Ausführungen × 36 Befehle = 576.576. Quelle: nettle-aes.c:948–951

```asm
 103ce:  srli     s8,a3,0x18                       # Integer
 103d2:  srli     s10,t1,0x18                      # Integer
 103d6:  srli     t4,a7,0x18                       # Integer
 103da:  zext.b   s9,t1                            # Integer
 103de:  zext.b   s7,a6                            # Integer
 103e2:  srli     a4,a6,0x18                       # Integer
 103e6:  zext.b   t2,a3                            # Integer
 103ea:  srli     t3,a6,0x10                       # Integer
 103ee:  addi     s8,s8,832                        # Integer
 103f2:  srli     a6,a6,0x8                        # Integer
 103f6:  addi     s10,s10,832                      # Integer
 103fa:  addi     t4,t4,832                        # Integer
 103fe:  zext.b   a5,a7                            # Integer
 10402:  srli     t0,a7,0x8                        # Integer
 10406:  srli     t6,a3,0x8                        # Integer
 1040a:  zext.b   a6,a6                            # Integer
 1040e:  srli     a7,a7,0x10                       # Integer
 10412:  slli     s9,s9,0x2                        # Integer
 10414:  slli     s8,s8,0x2                        # Integer
 10416:  slli     s10,s10,0x2                      # Integer
 10418:  slli     s7,s7,0x2                        # Integer
 1041a:  srli     a3,a3,0x10                       # Integer
 1041c:  slli     t4,t4,0x2                        # Integer
 1041e:  slli     t2,t2,0x2                        # Integer
 10420:  mv       s11,a6                           # Integer
 10422:  add      s7,s7,a2                         # Integer
 10424:  zext.b   a6,a7                            # Integer
 10428:  addi     a4,a4,832                        # Integer
 1042c:  add      s9,s9,a2                         # Integer
 1042e:  add      s8,s8,a2                         # Integer
 10430:  add      s10,s10,a2                       # Integer
 10432:  zext.b   a3,a3                            # Integer
 10436:  zext.b   t3,t3                            # Integer
 1043a:  add      t4,t4,a2                         # Integer
 1043c:  add      t2,t2,a2                         # Integer
 1043e:  lw       s9,256(s9)                       # Load
```

### Block 4: `_nettle_aes_encrypt.part.0` (3,66 %)

1.232 Ausführungen × 123 Befehle = 151.536. Quelle: nettle-aes.c:932–972

```asm
 1052e:  srli     a1,a3,0x18                       # Integer
 10532:  zext.b   s8,t1                            # Integer
 10536:  add      a1,a1,a2                         # Integer
 10538:  lbu      a1,0(a1)                         # Load
 1053c:  add      s8,s8,a2                         # Integer
 1053e:  lbu      s9,0(s8)                         # Load
 10542:  srli     a5,a6,0x8                        # Integer
 10546:  srli     a4,t1,0x18                       # Integer
 1054a:  slli     a1,a1,0x18                       # Integer
 1054c:  or       a1,a1,s9                         # Integer
 10550:  zext.b   a5,a5                            # Integer
 10554:  zext.b   s9,a6                            # Integer
 10558:  add      a4,a4,a2                         # Integer
 1055a:  lbu      a4,0(a4)                         # Load
 1055e:  add      a5,a5,a2                         # Integer
 10560:  add      s9,s9,a2                         # Integer
 10562:  lbu      s8,0(a5)                         # Load
 10566:  lbu      s9,0(s9)                         # Load
 1056a:  slli     a4,a4,0x18                       # Integer
 1056c:  srli     s10,a7,0x8                       # Integer
 10570:  or       a4,a4,s9                         # Integer
 10574:  srli     t4,a6,0x18                       # Integer
 10578:  srli     s9,a3,0x10                       # Integer
 1057c:  slli     s8,s8,0x8                        # Integer
 1057e:  or       s8,a1,s8                         # Integer
 10582:  zext.b   s10,s10                          # Integer
 10586:  zext.b   a1,a7                            # Integer
 1058a:  add      t4,t4,a2                         # Integer
 1058c:  zext.b   s9,s9                            # Integer
 10590:  lbu      t4,0(t4)                         # Load
 10594:  add      s10,s10,a2                       # Integer
 10596:  add      s9,s9,a2                         # Integer
 10598:  add      a1,a1,a2                         # Integer
 1059a:  lbu      a5,0(s10)                        # Load
 1059e:  lbu      s10,0(s9)                        # Load
 105a2:  lbu      s9,0(a1)                         # Load
 105a6:  srli     t3,a7,0x10                       # Integer
 105aa:  srli     a7,a7,0x18                       # Integer
 105ae:  srli     t2,a3,0x8                        # Integer
 105b2:  slli     t4,t4,0x18                       # Integer
 105b4:  add      a7,a7,a2                         # Integer
 105b6:  lbu      a1,0(a7)                         # Load
 105ba:  zext.b   t2,t2                            # Integer
 105be:  or       a7,t4,s9                         # Integer
 105c2:  srli     t4,t1,0x10                       # Integer
 105c6:  srli     t1,t1,0x8                        # Integer
 105ca:  zext.b   t3,t3                            # Integer
 105ce:  add      t2,t2,a2                         # Integer
 105d0:  srli     a6,a6,0x10                       # Integer
 105d4:  zext.b   a3,a3                            # Integer
 105d8:  zext.b   t4,t4                            # Integer
 105dc:  zext.b   t1,t1                            # Integer
 105e0:  lbu      t2,0(t2)                         # Load
 105e4:  add      t3,t3,a2                         # Integer
 105e6:  zext.b   a6,a6                            # Integer
 105ea:  add      a3,a3,a2                         # Integer
 105ec:  add      t4,t4,a2                         # Integer
 105ee:  add      t1,t1,a2                         # Integer
 105f0:  lbu      a3,0(a3)                         # Load
 105f4:  lbu      t3,0(t3)                         # Load
... 63 weitere Befehle, siehe results/nettle-aes/hot_blocks.txt
```

### Block 5: `_nettle_aes_decrypt.part.0` (3,66 %)

1.232 Ausführungen × 123 Befehle = 151.536. Quelle: nettle-aes.c:984–1024

```asm
 10938:  srli     a1,a3,0x18                       # Integer
 1093c:  srli     a5,a7,0x8                        # Integer
 10940:  zext.b   a4,t1                            # Integer
 10944:  add      a1,a1,a2                         # Integer
 10946:  zext.b   a5,a5                            # Integer
 1094a:  lbu      a1,0(a1)                         # Load
 1094e:  add      a4,a4,a2                         # Integer
 10950:  add      a5,a5,a2                         # Integer
 10952:  lbu      s10,0(a4)                        # Load
 10956:  srli     t0,t1,0x8                        # Integer
 1095a:  lbu      a4,0(a5)                         # Load
 1095e:  srli     t3,a3,0x8                        # Integer
 10962:  srli     a0,a6,0x10                       # Integer
 10966:  zext.b   t0,t0                            # Integer
 1096a:  zext.b   t3,t3                            # Integer
 1096e:  zext.b   a0,a0                            # Integer
 10972:  add      t0,t0,a2                         # Integer
 10974:  add      t3,t3,a2                         # Integer
 10976:  add      a0,a0,a2                         # Integer
 10978:  slli     a1,a1,0x18                       # Integer
 1097a:  lbu      a5,0(t0)                         # Load
 1097e:  or       a1,a1,s10                        # Integer
 10982:  lbu      t0,0(t3)                         # Load
 10986:  srli     s9,a6,0x18                       # Integer
 1098a:  lbu      t3,0(a0)                         # Load
 1098e:  srli     t4,a7,0x18                       # Integer
 10992:  add      a0,s2,t2                         # Integer
 10996:  add      t6,t6,s2                         # Integer
 10998:  add      t5,t5,s2                         # Integer
 1099a:  slli     a4,a4,0x8                        # Integer
 1099c:  lw       t2,0(t6)                         # Load
 109a0:  or       a4,a4,a1                         # Integer
 109a2:  lw       t6,0(t5)                         # Load
 109a6:  zext.b   a1,a6                            # Integer
 109aa:  lw       t5,0(a0)                         # Load
 109ae:  add      s9,s9,a2                         # Integer
 109b0:  zext.b   a0,a3                            # Integer
 109b4:  add      t4,t4,a2                         # Integer
 109b6:  lbu      s9,0(s9)                         # Load
 109ba:  lbu      t4,0(t4)                         # Load
 109be:  add      a0,a0,a2                         # Integer
 109c0:  add      a1,a1,a2                         # Integer
 109c2:  lbu      s10,0(a0)                        # Load
 109c6:  lbu      a1,0(a1)                         # Load
 109ca:  srli     a6,a6,0x8                        # Integer
 109ce:  zext.b   a6,a6                            # Integer
 109d2:  slli     s9,s9,0x18                       # Integer
 109d4:  slli     t4,t4,0x18                       # Integer
 109d6:  srli     a3,a3,0x10                       # Integer
 109d8:  add      a6,a6,a2                         # Integer
 109da:  zext.b   a0,a3                            # Integer
 109de:  or       a3,s9,s10                        # Integer
 109e2:  lbu      s10,0(a6)                        # Load
 109e6:  srli     s9,a7,0x10                       # Integer
 109ea:  or       a6,t4,a1                         # Integer
 109ee:  srli     t4,t1,0x10                       # Integer
 109f2:  srli     t1,t1,0x18                       # Integer
 109f6:  add      t1,t1,a2                         # Integer
 109f8:  zext.b   s9,s9                            # Integer
 109fc:  zext.b   a7,a7                            # Integer
... 63 weitere Befehle, siehe results/nettle-aes/hot_blocks.txt
```

### Block 6: `_aes_set_key.part.0` (3,48 %)

8.008 Ausführungen × 18 Befehle = 144.144. Quelle: nettle-aes.c:742–745

```asm
 1024a:  remu     a7,t3,a1                         # Integer
 1024e:  srli     a3,a4,0x8                        # Integer
 10252:  slli     a5,a4,0x18                       # Integer
 10256:  add      a5,a5,a3                         # Integer
 10258:  srli     a0,a5,0x18                       # Integer
 1025c:  srli     a3,a5,0x8                        # Integer
 10260:  zext.b   a3,a3                            # Integer
 10264:  add      t2,t1,a0                         # Integer
 10268:  zext.b   a0,a5                            # Integer
 1026c:  add      t0,t1,a0                         # Integer
 10270:  srli     a5,a5,0x10                       # Integer
 10272:  add      a0,t1,a3                         # Integer
 10276:  zext.b   a5,a5                            # Integer
 1027a:  add      a5,a5,t1                         # Integer
 1027c:  addi     a3,a7,-4                         # Integer
 10280:  seqz     a3,a3                            # Integer
 10284:  and      a3,t5,a3                         # Integer
 10288:  beqz     a7,10212 <_aes_set_key.part.0+0x64> # Sprung
```

### Block 7: `_nettle_aes_invert` (3,09 %)

4.004 Ausführungen × 32 Befehle = 128.128. Quelle: nettle-aes.c:901–902

```asm
 10b48:  lw       a5,0(a1)                         # Load
 10b4a:  addi     a1,a1,4                          # Integer
 10b4c:  srli     a2,a5,0x18                       # Integer
 10b50:  srli     a3,a5,0x6                        # Integer
 10b54:  slli     a2,a2,0x2                        # Integer
 10b56:  add      a2,a2,a0                         # Integer
 10b58:  zext.b   a4,a5                            # Integer
 10b5c:  andi     a3,a3,1020                       # Integer
 10b60:  srli     a5,a5,0xe                        # Integer
 10b62:  lw       a7,0(a2)                         # Load
 10b66:  add      a3,a3,a0                         # Integer
 10b68:  slli     a4,a4,0x2                        # Integer
 10b6a:  andi     a5,a5,1020                       # Integer
 10b6e:  lw       a2,0(a3)                         # Load
 10b70:  add      a4,a4,a0                         # Integer
 10b72:  add      a5,a5,a0                         # Integer
 10b74:  lw       a3,0(a5)                         # Load
 10b76:  lw       t1,0(a4)                         # Load
 10b7a:  srli     a5,a7,0x8                        # Integer
 10b7e:  slli     a7,a7,0x18                       # Integer
 10b80:  srli     a4,a2,0x18                       # Integer
 10b84:  add      a5,a5,a7                         # Integer
 10b86:  slli     a2,a2,0x8                        # Integer
 10b88:  add      a2,a2,a4                         # Integer
 10b8a:  xor      a5,a5,t1                         # Integer
 10b8e:  srli     a4,a3,0x10                       # Integer
 10b92:  slli     a3,a3,0x10                       # Integer
 10b94:  xor      a5,a5,a2                         # Integer
 10b96:  add      a4,a4,a3                         # Integer
 10b98:  xor      a5,a5,a4                         # Integer
 10b9a:  sw       a5,-4(a1)                        # Store
 10b9e:  bne      a6,a1,10b48 <_nettle_aes_invert+0x46> # Sprung
```

### Block 8: `_nettle_aes_encrypt.part.0` (1,46 %)

1.232 Ausführungen × 49 Befehle = 60.368. Quelle: nettle-aes.c:941–946

```asm
 1031c:  lbu      a4,1(s1)                         # Load
 10320:  lbu      a5,5(s1)                         # Load
 10324:  lbu      s9,9(s1)                         # Load
 10328:  lbu      s8,13(s1)                        # Load
 1032c:  lbu      t6,0(s1)                         # Load
 10330:  lbu      t5,4(s1)                         # Load
 10334:  lbu      s7,2(s1)                         # Load
 10338:  lbu      t2,6(s1)                         # Load
 1033c:  lbu      s11,8(s1)                        # Load
 10340:  lbu      t0,10(s1)                        # Load
 10344:  lbu      s10,12(s1)                       # Load
 10348:  lbu      a1,14(s1)                        # Load
 1034c:  lbu      t1,3(s1)                         # Load
 10350:  lbu      a6,7(s1)                         # Load
 10354:  lbu      a7,11(s1)                        # Load
 10358:  lbu      a3,15(s1)                        # Load
 1035c:  slli     t4,a4,0x8                        # Integer
 10360:  slli     t3,a5,0x8                        # Integer
 10364:  slli     s9,s9,0x8                        # Integer
 10366:  slli     s8,s8,0x8                        # Integer
 10368:  or       a4,t4,t6                         # Integer
 1036c:  or       a5,t3,t5                         # Integer
 10370:  lw       t6,0(a0)                         # Load
 10374:  lw       t5,4(a0)                         # Load
 10378:  lw       t4,8(a0)                         # Load
 1037c:  lw       t3,12(a0)                        # Load
 10380:  slli     s7,s7,0x10                       # Integer
 10382:  slli     t2,t2,0x10                       # Integer
 10384:  or       s9,s9,s11                        # Integer
 10388:  slli     t0,t0,0x10                       # Integer
 1038a:  or       s8,s8,s10                        # Integer
 1038e:  slli     a1,a1,0x10                       # Integer
 10390:  or       s7,s7,a4                         # Integer
 10394:  or       t2,t2,a5                         # Integer
 10398:  slli     t1,t1,0x18                       # Integer
 1039a:  slli     a6,a6,0x18                       # Integer
 1039c:  or       a4,t0,s9                         # Integer
 103a0:  slli     a7,a7,0x18                       # Integer
 103a2:  or       a5,a1,s8                         # Integer
 103a6:  slli     a3,a3,0x18                       # Integer
 103a8:  or       t1,t1,s7                         # Integer
 103ac:  or       a6,a6,t2                         # Integer
 103b0:  or       a7,a7,a4                         # Integer
 103b4:  or       a3,a3,a5                         # Integer
 103b6:  xor      t1,t1,t6                         # Integer
 103ba:  xor      a6,a6,t5                         # Integer
 103be:  xor      a7,a7,t4                         # Integer
 103c2:  xor      a3,a3,t3                         # Integer
 103c6:  bgeu     s6,s4,106f0 <_nettle_aes_encrypt.part.0+0x408> # Sprung
```

### Block 9: `_nettle_aes_decrypt.part.0` (1,46 %)

1.232 Ausführungen × 49 Befehle = 60.368. Quelle: nettle-aes.c:993–998

```asm
 10730:  lbu      a4,1(s1)                         # Load
 10734:  lbu      a5,5(s1)                         # Load
 10738:  lbu      s9,9(s1)                         # Load
 1073c:  lbu      s8,13(s1)                        # Load
 10740:  lbu      t5,0(s1)                         # Load
 10744:  lbu      t4,4(s1)                         # Load
 10748:  lbu      t2,2(s1)                         # Load
 1074c:  lbu      t0,6(s1)                         # Load
 10750:  lbu      s11,8(s1)                        # Load
 10754:  lbu      t6,10(s1)                        # Load
 10758:  lbu      s10,12(s1)                       # Load
 1075c:  lbu      a1,14(s1)                        # Load
 10760:  lbu      t1,3(s1)                         # Load
 10764:  lbu      a3,7(s1)                         # Load
 10768:  lbu      a6,11(s1)                        # Load
 1076c:  lbu      a7,15(s1)                        # Load
 10770:  slli     t3,a4,0x8                        # Integer
 10774:  slli     a0,a5,0x8                        # Integer
 10778:  slli     s9,s9,0x8                        # Integer
 1077a:  slli     s8,s8,0x8                        # Integer
 1077c:  or       a4,t3,t5                         # Integer
 10780:  or       a5,a0,t4                         # Integer
 10784:  lw       t5,0(s2)                         # Load
 10788:  lw       t4,4(s2)                         # Load
 1078c:  lw       t3,8(s2)                         # Load
 10790:  lw       a0,12(s2)                        # Load
 10794:  slli     t2,t2,0x10                       # Integer
 10796:  slli     t0,t0,0x10                       # Integer
 10798:  or       s9,s9,s11                        # Integer
 1079c:  slli     t6,t6,0x10                       # Integer
 1079e:  or       s8,s8,s10                        # Integer
 107a2:  slli     a1,a1,0x10                       # Integer
 107a4:  or       t2,t2,a4                         # Integer
 107a8:  or       t0,t0,a5                         # Integer
 107ac:  slli     t1,t1,0x18                       # Integer
 107ae:  slli     a3,a3,0x18                       # Integer
 107b0:  or       a4,t6,s9                         # Integer
 107b4:  slli     a6,a6,0x18                       # Integer
 107b6:  or       a5,a1,s8                         # Integer
 107ba:  slli     a7,a7,0x18                       # Integer
 107bc:  or       t1,t1,t2                         # Integer
 107c0:  or       a3,a3,t0                         # Integer
 107c4:  or       a6,a6,a4                         # Integer
 107c8:  or       a7,a7,a5                         # Integer
 107cc:  xor      t1,t1,t5                         # Integer
 107d0:  xor      a3,a3,t4                         # Integer
 107d4:  xor      a6,a6,t3                         # Integer
 107d8:  xor      a7,a7,a0                         # Integer
 107dc:  bgeu     s7,s5,10af6 <_nettle_aes_decrypt.part.0+0x3fa> # Sprung
```

### Block 10: `_aes_set_key.part.0` (1,20 %)

7.084 Ausführungen × 7 Befehle = 49.588. Quelle: nettle-aes.c:739–748

```asm
 10238:  lw       a3,0(a2)                         # Load
 1023a:  add      a5,a2,t6                         # Integer
 1023e:  addi     t3,t3,1                          # Integer
 10240:  xor      a4,a4,a3                         # Integer
 10242:  sw       a4,0(a5)                         # Store
 10244:  addi     a2,a2,4                          # Integer
 10246:  beq      a6,t3,102e6 <_aes_set_key.part.0+0x138> # Sprung
```
