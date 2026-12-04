# crc32

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 3.854.665 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `addi` | Integer | 525.705 | 175.474 | 13,64 % | 13,64 % |
| `srli` | Integer | 525.314 | 350.208 | 13,63 % | 27,27 % |
| `lw` | Load | 350.260 | 175.147 | 9,09 % | 36,35 % |
| `lui` | Integer | 350.217 | 175.113 | 9,09 % | 45,44 % |
| `add` | Integer | 350.215 | 350.214 | 9,09 % | 54,52 % |
| `slli` | Integer | 350.213 | 350.211 | 9,09 % | 63,61 % |
| `xor` | Integer | 350.208 | 175.104 | 9,09 % | 72,69 % |
| `sw` | Store | 175.506 | 41 | 4,55 % | 77,25 % |
| `ret` | Sprung | 175.291 | 175.291 | 4,55 % | 81,80 % |
| `jal` | Sprung | 175.288 | 175.288 | 4,55 % | 86,34 % |
| `bnez` | Sprung | 175.109 | 4 | 4,54 % | 90,89 % |
| `andi` | Integer | 175.108 | 1 | 4,54 % | 95,43 % |
| `mul` | Integer | 175.104 | 0 | 4,54 % | 99,97 % |
| `li` | Integer | 707 | 530 | 0,02 % | 99,99 % |
| `bne` | Sprung | 345 | 0 | 0,01 % | 100,00 % |
| `beqz` | Sprung | 16 | 14 | 0,00 % | 100,00 % |
| `mv` | Integer | 11 | 11 | 0,00 % | 100,00 % |
| `bltu` | Sprung | 8 | 0 | 0,00 % | 100,00 % |
| `j` | Sprung | 7 | 7 | 0,00 % | 100,00 % |
| `auipc` | Integer | 6 | 0 | 0,00 % | 100,00 % |
| `sub` | Integer | 5 | 2 | 0,00 % | 100,00 % |
| `jalr` | Sprung | 5 | 4 | 0,00 % | 100,00 % |
| `beq` | Sprung | 3 | 0 | 0,00 % | 100,00 % |
| `seqz` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `not` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `lbu` | Load | 1 | 0 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bgeu` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `sb` | Store | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Integer | 2.802.821 | 72,71 % |
| Sprung | 526.076 | 13,65 % |
| Load | 350.261 | 9,09 % |
| Store | 175.507 | 4,55 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `rand_beebs` | 2.101.248 | 54,51 % |
| `benchmark_body` | 1.752.635 | 45,47 % |

## 3. Hot Blocks (5 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `rand_beebs` | `0x10232`–`0x10256` | 12 | 175.104 | 54,51 % | 54,51 % | 9 / 12 |
| 2 | `benchmark_body` | `0x101c2`–`0x101d6` | 9 | 175.104 | 40,88 % | 95,40 % | 7 / 9 |
| 3 | `benchmark_body` | `0x101c0`–`0x101c0` | 1 | 175.104 | 4,54 % | 99,94 % | 0 / 1 |
| 4 | `benchmark_body` | `0x101b6`–`0x101b8` | 2 | 171 | 0,01 % | 99,95 % | 1 / 2 |
| 5 | `benchmark_body` | `0x101ba`–`0x101be` | 2 | 171 | 0,01 % | 99,96 % | 2 / 2 |

### Block 1: `rand_beebs` (54,51 %)

175.104 Ausführungen × 12 Befehle = 2.101.248. Quelle: beebsc.c:45–47

```asm
 10232:  lw       a0,-1756(gp) # 11b34 <seed>      # Load
 10236:  lui      a5,0x41c65                       # Integer
 1023a:  addi     a5,a5,-403 # 41c64e6d <__global_pointer$+0x41c52c5d> # Integer
 1023e:  mul      a0,a0,a5                         # Integer
 10242:  lui      a5,0x3                           # Integer
 10244:  addi     a5,a5,57 # 3039 <exit-0xd07b>    # Integer
 10248:  add      a0,a0,a5                         # Integer
 1024a:  slli     a0,a0,0x1                        # Integer
 1024c:  srli     a5,a0,0x1                        # Integer
 10250:  sw       a5,-1756(gp) # 11b34 <seed>      # Store
 10254:  srli     a0,a0,0x11                       # Integer
 10256:  ret                                       # Sprung
```

### Block 2: `benchmark_body` (40,88 %)

175.104 Ausführungen × 9 Befehle = 1.575.936. Quelle: crc_32.c:158–160

```asm
 101c2:  xor      a5,s0,a0                         # Integer
 101c6:  zext.b   a5,a5                            # Integer
 101ca:  slli     a5,a5,0x2                        # Integer
 101cc:  add      a5,a5,s1                         # Integer
 101ce:  lw       a5,0(a5)                         # Load
 101d0:  srli     s0,s0,0x8                        # Integer
 101d2:  addi     s6,s6,-1                         # Integer
 101d4:  xor      s0,s0,a5                         # Integer
 101d6:  bnez     s6,101c0 <benchmark_body+0x2c>   # Sprung
```

### Block 3: `benchmark_body` (4,54 %)

175.104 Ausführungen × 1 Befehle = 175.104. Quelle: crc_32.c:160

```asm
 101c0:  jal      10232 <rand_beebs>               # Sprung
```

### Block 4: `benchmark_body` (0,01 %)

171 Ausführungen × 2 Befehle = 342. Quelle: crc_32.c:199

```asm
 101b6:  li       a0,0                             # Integer
 101b8:  jal      10258 <srand_beebs>              # Sprung
```

### Block 5: `benchmark_body` (0,01 %)

171 Ausführungen × 2 Befehle = 342. Quelle: crc_32.c:156–199

```asm
 101ba:  li       s6,1024                          # Integer
 101be:  li       s0,-1                            # Integer
```
