# huffbench

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 2.316.117 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 583.328 | 571.979 | 25,19 % | 25,19 % |
| `lw` | Load | 270.474 | 118.497 | 11,68 % | 36,86 % |
| `add` | Integer | 168.894 | 98.333 | 7,29 % | 44,16 % |
| `lbu` | Load | 161.413 | 0 | 6,97 % | 51,12 % |
| `bltu` | Sprung | 154.737 | 0 | 6,68 % | 57,81 % |
| `slli` | Integer | 153.615 | 70.861 | 6,63 % | 64,44 % |
| `sw` | Store | 120.245 | 84.922 | 5,19 % | 69,63 % |
| `bgeu` | Sprung | 105.422 | 0 | 4,55 % | 74,18 % |
| `beq` | Sprung | 93.651 | 0 | 4,04 % | 78,22 % |
| `sb` | Store | 86.653 | 0 | 3,74 % | 81,97 % |
| `beqz` | Sprung | 78.869 | 78.759 | 3,41 % | 85,37 % |
| `bnez` | Sprung | 72.089 | 71.692 | 3,11 % | 88,48 % |
| `and` | Integer | 61.801 | 59.857 | 2,67 % | 91,15 % |
| `srli` | Integer | 59.196 | 58.068 | 2,56 % | 93,71 % |
| `li` | Integer | 29.487 | 25.617 | 1,27 % | 94,98 % |
| `bne` | Sprung | 26.924 | 0 | 1,16 % | 96,14 % |
| `mv` | Integer | 24.770 | 24.767 | 1,07 % | 97,21 % |
| `j` | Sprung | 22.806 | 22.806 | 0,98 % | 98,20 % |
| `ori` | Integer | 16.008 | 0 | 0,69 % | 98,89 % |
| `sll` | Integer | 6.397 | 0 | 0,28 % | 99,17 % |
| `blt` | Sprung | 6.001 | 0 | 0,26 % | 99,42 % |
| `sub` | Integer | 3.977 | 2.522 | 0,17 % | 99,60 % |
| `or` | Integer | 3.084 | 0 | 0,13 % | 99,73 % |
| `bgez` | Sprung | 1.944 | 0 | 0,08 % | 99,81 % |
| `ret` | Sprung | 1.266 | 1.266 | 0,05 % | 99,87 % |
| `jal` | Sprung | 1.263 | 1.260 | 0,05 % | 99,92 % |
| `srai` | Integer | 1.130 | 0 | 0,05 % | 99,97 % |
| `andi` | Integer | 364 | 85 | 0,02 % | 99,99 % |
| `lui` | Integer | 210 | 210 | 0,01 % | 100,00 % |
| `auipc` | Integer | 30 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 29 | 4 | 0,00 % | 100,00 % |
| `seqz` | Integer | 26 | 0 | 0,00 % | 100,00 % |
| `sltiu` | Integer | 12 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 1.112.329 | 48,03 % |
| Sprung | 565.003 | 24,39 % |
| Load | 431.887 | 18,65 % |
| Store | 206.898 | 8,93 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `compdecomp` | 2.206.345 | 95,26 % |
| `heap_adjust` | 75.048 | 3,24 % |
| `memset` | 29.117 | 1,26 % |

## 3. Hot Blocks (20 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `compdecomp` | `0x10598`–`0x105a8` | 7 | 67.692 | 20,46 % | 20,46 % | 3 / 7 |
| 2 | `compdecomp` | `0x10612`–`0x10618` | 4 | 92.940 | 16,05 % | 36,51 % | 2 / 4 |
| 3 | `compdecomp` | `0x1049a`–`0x104ac` | 7 | 29.928 | 9,05 % | 45,55 % | 5 / 7 |
| 4 | `compdecomp` | `0x10600`–`0x1060e` | 5 | 29.928 | 6,46 % | 52,02 % | 3 / 5 |
| 5 | `compdecomp` | `0x10590`–`0x10594` | 2 | 70.752 | 6,11 % | 58,13 % | 0 / 2 |
| 6 | `compdecomp` | `0x104b2`–`0x104b8` | 3 | 29.928 | 3,88 % | 62,00 % | 1 / 3 |
| 7 | `compdecomp` | `0x105f4`–`0x105fa` | 3 | 29.928 | 3,88 % | 65,88 % | 1 / 3 |
| 8 | `compdecomp` | `0x10652`–`0x1066a` | 10 | 6.000 | 2,59 % | 68,47 % | 5 / 10 |
| 9 | `compdecomp` | `0x10496`–`0x10498` | 2 | 26.196 | 2,26 % | 70,73 % | 2 / 2 |
| 10 | `compdecomp` | `0x102be`–`0x102ce` | 8 | 6.000 | 2,07 % | 72,80 % | 4 / 8 |
| 11 | `compdecomp` | `0x10676`–`0x1067a` | 3 | 13.920 | 1,80 % | 74,61 % | 2 / 3 |
| 12 | `compdecomp` | `0x105fc`–`0x105fe` | 2 | 16.008 | 1,38 % | 75,99 % | 2 / 2 |
| 13 | `compdecomp` | `0x10492`–`0x10492` | 1 | 29.928 | 1,29 % | 77,28 % | 0 / 1 |
| 14 | `compdecomp` | `0x1061c`–`0x1061c` | 1 | 29.928 | 1,29 % | 78,57 % | 0 / 1 |
| 15 | `compdecomp` | `0x10626`–`0x10626` | 1 | 29.928 | 1,29 % | 79,86 % | 0 / 1 |
| 16 | `heap_adjust` | `0x101f0`–`0x10212` | 11 | 2.508 | 1,19 % | 81,06 % | 8 / 11 |
| 17 | `compdecomp` | `0x105aa`–`0x105c0` | 9 | 3.060 | 1,19 % | 82,25 % | 6 / 9 |
| 18 | `compdecomp` | `0x10624`–`0x10624` | 1 | 26.196 | 1,13 % | 83,38 % | 1 / 1 |
| 19 | `compdecomp` | `0x1047c`–`0x10488` | 4 | 6.000 | 1,04 % | 84,41 % | 1 / 4 |
| 20 | `compdecomp` | `0x10620`–`0x10620` | 1 | 23.928 | 1,03 % | 85,45 % | 0 / 1 |

### Block 1: `compdecomp` (20,46 %)

67.692 Ausführungen × 7 Befehle = 473.844. Quelle: libhuffbench.c:395–398

```asm
 10598:  lbu      a1,-1(a4)                        # Load
 1059c:  sw       a2,0(a5)                         # Store
 1059e:  addi     a3,a3,-1                         # Integer
 105a0:  sb       a1,0(a4)                         # Store
 105a4:  addi     a5,a5,-4                         # Integer
 105a6:  addi     a4,a4,-1                         # Integer
 105a8:  bnez     a3,10590 <compdecomp+0x35e>      # Sprung
```

### Block 2: `compdecomp` (16,05 %)

92.940 Ausführungen × 4 Befehle = 371.760. Quelle: libhuffbench.c:425–426

```asm
 10612:  lw       a3,0(a5)                         # Load
 10614:  addi     a5,a5,4                          # Integer
 10616:  addi     a4,a4,1                          # Integer
 10618:  bltu     a3,a2,10612 <compdecomp+0x3e0>   # Sprung
```

### Block 3: `compdecomp` (9,05 %)

29.928 Ausführungen × 7 Befehle = 209.496. Quelle: libhuffbench.c:303–327

```asm
 1049a:  slli     a5,a0,0x2                        # Integer
 1049e:  add      a5,a5,t5                         # Integer
 104a0:  lw       a5,-2048(a5)                     # Load
 104a4:  add      a6,t3,a0                         # Integer
 104a8:  addi     a2,a2,1                          # Integer
 104aa:  and      a5,a5,a4                         # Integer
 104ac:  beqz     a5,104b2 <compdecomp+0x280>      # Sprung
```

### Block 4: `compdecomp` (6,46 %)

29.928 Ausführungen × 5 Befehle = 149.640. Quelle: libhuffbench.c:425

```asm
 10600:  slli     a5,a4,0x2                        # Integer
 10604:  add      a3,t1,a5                         # Integer
 10608:  lw       a3,-1024(a3)                     # Load
 1060c:  add      a5,a5,t6                         # Integer
 1060e:  bgeu     a3,a2,1061c <compdecomp+0x3ea>   # Sprung
```

### Block 5: `compdecomp` (6,11 %)

70.752 Ausführungen × 2 Befehle = 141.504. Quelle: libhuffbench.c:395

```asm
 10590:  lw       a2,-4(a5)                        # Load
 10594:  bgeu     a0,a2,105aa <compdecomp+0x378>   # Sprung
```

### Block 6: `compdecomp` (3,88 %)

29.928 Ausführungen × 3 Befehle = 89.784. Quelle: libhuffbench.c:303–330

```asm
 104b2:  lbu      a5,512(a6)                       # Load
 104b6:  srli     a4,a4,0x1                        # Integer
 104b8:  bltu     a2,a5,10492 <compdecomp+0x260>   # Sprung
```

### Block 7: `compdecomp` (3,88 %)

29.928 Ausführungen × 3 Befehle = 89.784. Quelle: libhuffbench.c:421

```asm
 105f4:  lbu      a5,0(a7)                         # Load
 105f8:  and      a5,a5,a0                         # Integer
 105fa:  beqz     a5,10676 <compdecomp+0x444>      # Sprung
```

### Block 8: `compdecomp` (2,59 %)

6.000 Ausführungen × 10 Befehle = 60.000. Quelle: libhuffbench.c:431–439

```asm
 10652:  add      a4,a4,t3                         # Integer
 10654:  lbu      a5,768(a4)                       # Load
 10658:  lw       a3,12(sp)                        # Load
 1065a:  addi     a6,a6,1                          # Integer
 1065c:  mv       a4,a1                            # Integer
 1065e:  sb       a5,0(a3)                         # Store
 10662:  addi     a5,a3,1                          # Integer
 10666:  sw       a5,12(sp)                        # Store
 10668:  li       a2,0                             # Integer
 1066a:  bne      a0,t4,10624 <compdecomp+0x3f2>   # Sprung
```

### Block 9: `compdecomp` (2,26 %)

26.196 Ausführungen × 2 Befehle = 52.392. Quelle: libhuffbench.c:323–324

```asm
 10496:  addi     a1,a1,1                          # Integer
 10498:  slli     a3,a3,0x1                        # Integer
```

### Block 10: `compdecomp` (2,07 %)

6.000 Ausführungen × 8 Befehle = 48.000. Quelle: libhuffbench.c:186–189

```asm
 102be:  lbu      a5,0(a4)                         # Load
 102c2:  addi     a4,a4,1                          # Integer
 102c4:  slli     a5,a5,0x2                        # Integer
 102c6:  add      a5,a5,s0                         # Integer
 102c8:  lw       a3,0(a5)                         # Load
 102ca:  addi     a3,a3,1                          # Integer
 102cc:  sw       a3,0(a5)                         # Store
 102ce:  bne      a2,a4,102be <compdecomp+0x8c>    # Sprung
```

### Block 11: `compdecomp` (1,80 %)

13.920 Ausführungen × 3 Befehle = 41.760. Quelle: libhuffbench.c:419

```asm
 10676:  slli     a2,a2,0x1                        # Integer
 10678:  addi     a2,a2,1                          # Integer
 1067a:  j        10600 <compdecomp+0x3ce>         # Sprung
```

### Block 12: `compdecomp` (1,38 %)

16.008 Ausführungen × 2 Befehle = 32.016. Quelle: libhuffbench.c:422

```asm
 105fc:  addi     a2,a2,1                          # Integer
 105fe:  slli     a2,a2,0x1                        # Integer
```

### Block 13: `compdecomp` (1,29 %)

29.928 Ausführungen × 1 Befehle = 29.928. Quelle: libhuffbench.c:305

```asm
 10492:  beq      a1,t4,10544 <compdecomp+0x312>   # Sprung
```

### Block 14: `compdecomp` (1,29 %)

29.928 Ausführungen × 1 Befehle = 29.928. Quelle: libhuffbench.c:429

```asm
 1061c:  beq      a2,a3,10652 <compdecomp+0x420>   # Sprung
```

### Block 15: `compdecomp` (1,29 %)

29.928 Ausführungen × 1 Befehle = 29.928. Quelle: libhuffbench.c:417

```asm
 10626:  bltu     a6,s1,105f4 <compdecomp+0x3c2>   # Sprung
```

### Block 16: `heap_adjust` (1,19 %)

2.508 Ausführungen × 11 Befehle = 27.588. Quelle: libhuffbench.c:140–145

```asm
 101f0:  slli     a5,a3,0x3                        # Integer
 101f4:  add      a5,a5,a1                         # Integer
 101f6:  lw       t1,0(a5)                         # Load
 101fa:  slli     a4,a3,0x1                        # Integer
 101fe:  addi     t3,a4,1                          # Integer
 10202:  slli     a7,t1,0x2                        # Integer
 10206:  slli     a6,t3,0x2                        # Integer
 1020a:  add      a7,a7,a0                         # Integer
 1020c:  lw       a7,0(a7)                         # Load
 10210:  add      a6,a6,a1                         # Integer
 10212:  blt      a4,a2,101c2 <heap_adjust+0x22>   # Sprung
```

### Block 17: `compdecomp` (1,19 %)

3.060 Ausführungen × 9 Befehle = 27.540. Quelle: libhuffbench.c:389–403

```asm
 105aa:  slli     a5,a3,0x2                        # Integer
 105ae:  add      a5,a5,t4                         # Integer
 105b0:  add      a3,a3,t5                         # Integer
 105b2:  addi     a7,a7,1                          # Integer
 105b4:  sw       a0,-1024(a5)                     # Store
 105b8:  sb       t3,768(a3)                       # Store
 105bc:  addi     t1,t1,4                          # Integer
 105be:  addi     a6,a6,1                          # Integer
 105c0:  bne      a7,t0,10582 <compdecomp+0x350>   # Sprung
```

### Block 18: `compdecomp` (1,13 %)

26.196 Ausführungen × 1 Befehle = 26.196. Quelle: libhuffbench.c:440

```asm
 10624:  srli     a0,a0,0x1                        # Integer
```

### Block 19: `compdecomp` (1,04 %)

6.000 Ausführungen × 4 Befehle = 24.000. Quelle: libhuffbench.c:300–303

```asm
 1047c:  lbu      a0,0(t6)                         # Load
 10480:  add      a5,t3,a0                         # Integer
 10484:  lbu      a5,512(a5)                       # Load
 10488:  beqz     a5,104bc <compdecomp+0x28a>      # Sprung
```

### Block 20: `compdecomp` (1,03 %)

23.928 Ausführungen × 1 Befehle = 23.928. Quelle: libhuffbench.c:439

```asm
 10620:  beq      a0,t4,1066e <compdecomp+0x43c>   # Sprung
```
