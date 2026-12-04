# depthconv

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 3.618.544 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 1.169.439 | 372.374 | 32,32 % | 32,32 % |
| `lb` | Load | 419.904 | 0 | 11,60 % | 43,92 % |
| `add` | Integer | 419.846 | 419.845 | 11,60 % | 55,52 % |
| `bne` | Sprung | 264.043 | 0 | 7,30 % | 62,82 % |
| `mul` | Integer | 262.400 | 0 | 7,25 % | 70,07 % |
| `lw` | Load | 218.163 | 8.234 | 6,03 % | 76,10 % |
| `li` | Integer | 168.943 | 164.017 | 4,67 % | 80,77 % |
| `sub` | Integer | 104.965 | 2 | 2,90 % | 83,67 % |
| `bltz` | Sprung | 104.961 | 0 | 2,90 % | 86,57 % |
| `sll` | Integer | 104.961 | 0 | 2,90 % | 89,47 % |
| `bge` | Sprung | 104.960 | 0 | 2,90 % | 92,37 % |
| `mv` | Integer | 52.488 | 52.488 | 1,45 % | 93,82 % |
| `sb` | Store | 52.481 | 0 | 1,45 % | 95,27 % |
| `sra` | Integer | 52.480 | 0 | 1,45 % | 96,72 % |
| `sltu` | Integer | 52.480 | 0 | 1,45 % | 98,18 % |
| `mulh` | Integer | 52.480 | 0 | 1,45 % | 99,63 % |
| `sw` | Store | 8.461 | 8.232 | 0,23 % | 99,86 % |
| `ret` | Sprung | 1.657 | 1.657 | 0,05 % | 99,91 % |
| `jal` | Sprung | 1.654 | 1.654 | 0,05 % | 99,95 % |
| `lui` | Integer | 1.647 | 1.647 | 0,05 % | 100,00 % |
| `beq` | Sprung | 67 | 0 | 0,00 % | 100,00 % |
| `beqz` | Sprung | 16 | 14 | 0,00 % | 100,00 % |
| `bltu` | Sprung | 10 | 0 | 0,00 % | 100,00 % |
| `j` | Sprung | 7 | 7 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `bnez` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `andi` | Integer | 4 | 1 | 0,00 % | 100,00 % |
| `slli` | Integer | 3 | 1 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `lbu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `seqz` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 2.442.146 | 67,49 % |
| Load | 638.068 | 17,63 % |
| Sprung | 477.388 | 13,19 % |
| Store | 60.942 | 1,68 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `DepthwiseConvPerChannel.constprop.0` | 3.612.920 | 99,84 % |

## 3. Hot Blocks (9 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `DepthwiseConvPerChannel.constprop.0` | `0x101d6`–`0x101f0` | 8 | 209.920 | 46,41 % | 46,41 % | 5 / 8 |
| 2 | `DepthwiseConvPerChannel.constprop.0` | `0x101f4`–`0x1021c` | 12 | 52.480 | 17,40 % | 63,81 % | 7 / 12 |
| 3 | `DepthwiseConvPerChannel.constprop.0` | `0x10250`–`0x10262` | 9 | 52.480 | 13,05 % | 76,87 % | 7 / 9 |
| 4 | `DepthwiseConvPerChannel.constprop.0` | `0x10226`–`0x10238` | 7 | 52.480 | 10,15 % | 87,02 % | 6 / 7 |
| 5 | `DepthwiseConvPerChannel.constprop.0` | `0x101ce`–`0x101d4` | 3 | 52.480 | 4,35 % | 91,37 % | 3 / 3 |
| 6 | `DepthwiseConvPerChannel.constprop.0` | `0x10220`–`0x10224` | 2 | 52.480 | 2,90 % | 94,27 % | 2 / 2 |
| 7 | `DepthwiseConvPerChannel.constprop.0` | `0x1023c`–`0x1023c` | 1 | 52.480 | 1,45 % | 95,72 % | 1 / 1 |
| 8 | `DepthwiseConvPerChannel.constprop.0` | `0x10240`–`0x10240` | 1 | 52.480 | 1,45 % | 97,17 % | 0 / 1 |
| 9 | `DepthwiseConvPerChannel.constprop.0` | `0x10248`–`0x10248` | 1 | 52.480 | 1,45 % | 98,62 % | 0 / 1 |

### Block 1: `DepthwiseConvPerChannel.constprop.0` (46,41 %)

209.920 Ausführungen × 8 Befehle = 1.679.360. Quelle: depthconv.c:156–189

```asm
 101d6:  lb       a5,0(a3)                         # Load
 101da:  lb       s2,0(s1)                         # Load
 101de:  addi     a3,a3,32                         # Integer
 101e2:  addi     a5,a5,128                        # Integer
 101e6:  mul      a5,a5,s2                         # Integer
 101ea:  addi     s1,s1,32                         # Integer
 101ee:  add      a4,a4,a5                         # Integer
 101f0:  bne      a3,a2,101d6 <DepthwiseConvPerChannel.constprop.0+0x42> # Sprung
```

### Block 2: `DepthwiseConvPerChannel.constprop.0` (17,40 %)

52.480 Ausführungen × 12 Befehle = 629.760. Quelle: depthconv.c:97–197

```asm
 101f4:  lw       a3,0(t1) # 1018a <frame_dummy+0x10> # Load
 101f8:  lw       s1,0(a6)                         # Load
 101fc:  lw       s4,0(a7)                         # Load
 10200:  add      a3,a3,a4                         # Integer
 10202:  lw       a4,0(a7)                         # Load
 10206:  sub      a5,s0,s1                         # Integer
 1020a:  addi     s3,a5,-32                        # Integer
 1020e:  mul      a4,a3,a4                         # Integer
 10212:  sll      a5,t5,a5                         # Integer
 10216:  li       s2,0                             # Integer
 10218:  mulh     a3,a3,s4                         # Integer
 1021c:  bltz     s3,10226 <DepthwiseConvPerChannel.constprop.0+0x92> # Sprung
```

### Block 3: `DepthwiseConvPerChannel.constprop.0` (13,05 %)

52.480 Ausführungen × 9 Befehle = 472.320. Quelle: depthconv.c:148–204

```asm
 10250:  sb       a5,0(a0)                         # Store
 10254:  addi     t3,t3,1                          # Integer
 10256:  addi     t1,t1,4                          # Integer
 10258:  addi     a7,a7,4                          # Integer
 1025a:  addi     a6,a6,4                          # Integer
 1025c:  addi     a0,a0,1                          # Integer
 1025e:  addi     a1,a1,1                          # Integer
 10260:  addi     a2,a2,1                          # Integer
 10262:  bne      t3,t6,101ce <DepthwiseConvPerChannel.constprop.0+0x3a> # Sprung
```

### Block 4: `DepthwiseConvPerChannel.constprop.0` (10,15 %)

52.480 Ausführungen × 7 Befehle = 367.360. Quelle: depthconv.c:96–99

```asm
 10226:  add      a5,a5,a4                         # Integer
 10228:  sub      s1,t4,s1                         # Integer
 1022c:  add      a3,a3,s2                         # Integer
 1022e:  sltu     a4,a5,a4                         # Integer
 10232:  addi     s2,s1,-32                        # Integer
 10236:  add      a4,a4,a3                         # Integer
 10238:  bltz     s2,10274 <DepthwiseConvPerChannel.constprop.0+0xe0> # Sprung
```

### Block 5: `DepthwiseConvPerChannel.constprop.0` (4,35 %)

52.480 Ausführungen × 3 Befehle = 157.440. Quelle: depthconv.c:148–156

```asm
 101ce:  addi     a3,a2,-128                       # Integer
 101d2:  mv       s1,a1                            # Integer
 101d4:  li       a4,0                             # Integer
```

### Block 6: `DepthwiseConvPerChannel.constprop.0` (2,90 %)

52.480 Ausführungen × 2 Befehle = 104.960. Quelle: depthconv.c:97

```asm
 10220:  sll      s2,t5,s3                         # Integer
 10224:  li       a5,0                             # Integer
```

### Block 7: `DepthwiseConvPerChannel.constprop.0` (1,45 %)

52.480 Ausführungen × 1 Befehle = 52.480. Quelle: depthconv.c:99

```asm
 1023c:  sra      a5,a4,s2                         # Integer
```

### Block 8: `DepthwiseConvPerChannel.constprop.0` (1,45 %)

52.480 Ausführungen × 1 Befehle = 52.480. Quelle: depthconv.c:201

```asm
 10240:  bge      a5,t2,10248 <DepthwiseConvPerChannel.constprop.0+0xb4> # Sprung
```

### Block 9: `DepthwiseConvPerChannel.constprop.0` (1,45 %)

52.480 Ausführungen × 1 Befehle = 52.480. Quelle: depthconv.c:202

```asm
 10248:  bge      t0,a5,10250 <DepthwiseConvPerChannel.constprop.0+0xbc> # Sprung
```
