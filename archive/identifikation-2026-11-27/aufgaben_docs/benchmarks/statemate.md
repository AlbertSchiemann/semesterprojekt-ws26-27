# statemate

Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.

**Ausgeführte Befehle:** 1.826.381 (nur Programmcode, inklusive Initialisierung, Warm-up und Ergebnisprüfung). Befehle sind keine Takte.

## 1. Befehlsfrequenz

`c.`-Befehle sind mit der Langform zusammengefasst.

| Befehl | Kategorie | Anzahl | davon komprimiert | Anteil | kumuliert |
| --- | --- | --- | --- | --- | --- |
| `sb` | Store | 652.877 | 0 | 35,75 % | 35,75 % |
| `lbu` | Load | 413.189 | 0 | 22,62 % | 58,37 % |
| `sw` | Store | 206.823 | 43.357 | 11,32 % | 69,69 % |
| `lw` | Load | 126.630 | 43.343 | 6,93 % | 76,63 % |
| `beqz` | Sprung | 73.298 | 46.648 | 4,01 % | 80,64 % |
| `li` | Integer | 56.654 | 46.655 | 3,10 % | 83,74 % |
| `addi` | Integer | 53.484 | 20.147 | 2,93 % | 86,67 % |
| `bnez` | Sprung | 46.641 | 13.330 | 2,55 % | 89,23 % |
| `beq` | Sprung | 40.103 | 0 | 2,20 % | 91,42 % |
| `mv` | Integer | 39.984 | 39.984 | 2,19 % | 93,61 % |
| `ret` | Sprung | 26.665 | 26.665 | 1,46 % | 95,07 % |
| `jal` | Sprung | 26.662 | 26.650 | 1,46 % | 96,53 % |
| `andi` | Integer | 13.328 | 3.332 | 0,73 % | 97,26 % |
| `bne` | Sprung | 10.002 | 0 | 0,55 % | 97,81 % |
| `j` | Sprung | 6.669 | 6.669 | 0,37 % | 98,17 % |
| `add` | Integer | 6.668 | 3.336 | 0,37 % | 98,54 % |
| `sub` | Integer | 6.667 | 2 | 0,37 % | 98,90 % |
| `sh` | Store | 6.662 | 0 | 0,36 % | 99,27 % |
| `bltu` | Sprung | 3.341 | 0 | 0,18 % | 99,45 % |
| `auipc` | Integer | 3.337 | 0 | 0,18 % | 99,63 % |
| `jalr` | Sprung | 3.336 | 4 | 0,18 % | 99,82 % |
| `bgeu` | Sprung | 3.332 | 0 | 0,18 % | 100,00 % |
| `or` | Integer | 10 | 10 | 0,00 % | 100,00 % |
| `lui` | Integer | 7 | 7 | 0,00 % | 100,00 % |
| `slli` | Integer | 3 | 1 | 0,00 % | 100,00 % |
| `seqz` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `srai` | Integer | 2 | 0 | 0,00 % | 100,00 % |
| `and` | Integer | 1 | 1 | 0,00 % | 100,00 % |
| `ecall` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `bltz` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `blt` | Sprung | 1 | 0 | 0,00 % | 100,00 % |
| `sll` | Integer | 1 | 0 | 0,00 % | 100,00 % |

| Kategorie | Anzahl | Anteil |
| --- | --- | --- |
| Store | 866.362 | 47,44 % |
| Load | 539.819 | 29,56 % |
| Sprung | 240.052 | 13,14 % |
| Integer | 180.148 | 9,86 % |

## 2. Funktionen (ab 0,5 %)

| Funktion | Befehle | Anteil |
| --- | --- | --- |
| `FH_DU` | 1.455.647 | 79,70 % |
| `memset` | 126.859 | 6,95 % |
| `interface` | 69.951 | 3,83 % |
| `init` | 66.620 | 3,65 % |
| `benchmark_body.isra.0` | 40.012 | 2,19 % |
| `generic_BLOCK_ERKENNUNG_CTRL` | 39.972 | 2,19 % |
| `generic_EINKLEMMSCHUTZ_CTRL` | 26.648 | 1,46 % |

## 3. Hot Blocks (16 Stück: alle ab 1% Anteil, mindestens 5)

Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, die weder Speicherzugriff noch Sprung sind.

| Rang | Funktion | PC-Bereich | Befehle | Ausführungen | Anteil | kumuliert | Integer |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | `FH_DU` | `0x10d60`–`0x10e88` | 75 | 6.662 | 27,36 % | 27,36 % | 1 / 75 |
| 2 | `FH_DU` | `0x10cfc`–`0x10d5e` | 26 | 6.662 | 9,48 % | 36,84 % | 1 / 26 |
| 3 | `FH_DU` | `0x10c40`–`0x10c90` | 21 | 6.662 | 7,66 % | 44,50 % | 0 / 21 |
| 4 | `FH_DU` | `0x10be6`–`0x10c20` | 16 | 6.662 | 5,84 % | 50,34 % | 1 / 16 |
| 5 | `FH_DU` | `0x10aea`–`0x10b40` | 30 | 3.331 | 5,47 % | 55,81 % | 4 / 30 |
| 6 | `FH_DU` | `0x10cc8`–`0x10cfa` | 14 | 6.662 | 5,11 % | 60,92 % | 1 / 14 |
| 7 | `init` | `0x1093e`–`0x1098a` | 20 | 3.331 | 3,65 % | 64,56 % | 0 / 20 |
| 8 | `memset` | `0x111d4`–`0x11218` | 18 | 3.339 | 3,29 % | 67,85 % | 1 / 18 |
| 9 | `FH_DU` | `0x10b9c`–`0x10bb6` | 8 | 6.662 | 2,92 % | 70,77 % | 2 / 8 |
| 10 | `FH_DU` | `0x10f54`–`0x10f70` | 15 | 3.331 | 2,74 % | 73,51 % | 1 / 15 |
| 11 | `FH_DU` | `0x10b42`–`0x10b52` | 6 | 6.662 | 2,19 % | 75,70 % | 2 / 6 |
| 12 | `FH_DU` | `0x10bba`–`0x10bca` | 5 | 6.662 | 1,82 % | 77,52 % | 0 / 5 |
| 13 | `FH_DU` | `0x10e8c`–`0x10e9a` | 7 | 3.331 | 1,28 % | 78,80 % | 5 / 7 |
| 14 | `memset` | `0x1117c`–`0x1118e` | 6 | 3.332 | 1,09 % | 79,89 % | 5 / 6 |
| 15 | `generic_EINKLEMMSCHUTZ_CTRL` | `0x1098c`–`0x10994` | 3 | 6.662 | 1,09 % | 80,99 % | 1 / 3 |
| 16 | `generic_BLOCK_ERKENNUNG_CTRL` | `0x109ea`–`0x109f2` | 3 | 6.662 | 1,09 % | 82,08 % | 1 / 3 |

### Block 1: `FH_DU` (27,36 %)

6.662 Ausführungen × 75 Befehle = 499.650. Quelle: libstatemate.c:1159–1422

```asm
 10d60:  lw       a1,-1632(gp) # 12610 <FH_TUERMODUL__POSITION> # Load
 10d64:  lbu      a3,-1692(gp) # 125d4 <FH_TUERMODUL__FT> # Load
 10d68:  lbu      a4,-1688(gp) # 125d8 <FH_TUERMODUL__KL_50> # Load
 10d6c:  sw       a1,-1652(gp) # 125fc <FH_DU__POSITION> # Store
 10d70:  lw       a1,-1616(gp) # 12620 <FH_TUERMODUL_CTRL__N> # Load
 10d74:  sb       a3,-1710(gp) # 125c2 <FH_DU__FT> # Store
 10d78:  lw       a3,-1648(gp) # 12600 <FH_DU__MFH_copy> # Load
 10d7c:  sb       a4,-1707(gp) # 125c5 <FH_DU__KL_50> # Store
 10d80:  lw       a4,-1636(gp) # 1260c <FH_TUERMODUL__I_EIN> # Load
 10d84:  addi     a5,gp,-1552 # 12660 <Bitlist>    # Integer
 10d88:  sw       a1,-1620(gp) # 1261c <FH_TUERMODUL_CTRL__N_old> # Store
 10d8c:  lbu      a1,-1705(gp) # 125c7 <FH_TUERMODUL__EKS_LEISTE_AKTIV> # Load
 10d90:  lbu      t2,-1684(gp) # 125dc <FH_TUERMODUL__SFHA_ZENTRAL> # Load
 10d94:  lbu      a0,-1682(gp) # 125de <FH_TUERMODUL__SFHZ_MEC> # Load
 10d98:  lbu      t5,-1680(gp) # 125e0 <FH_TUERMODUL__SFHZ_ZENTRAL> # Load
 10d9c:  sw       a3,-1644(gp) # 12604 <FH_DU__MFH> # Store
 10da0:  lbu      t4,10(a5)                        # Load
 10da4:  lbu      a3,-1686(gp) # 125da <FH_TUERMODUL__SFHA_MEC> # Load
 10da8:  lbu      t3,16(a5)                        # Load
 10dac:  lbu      a7,13(a5)                        # Load
 10db0:  lbu      t1,19(a5)                        # Load
 10db4:  sw       a4,-1640(gp) # 12608 <FH_TUERMODUL__I_EIN_old> # Store
 10db8:  sw       a4,-1656(gp) # 125f8 <FH_DU__I_EIN> # Store
 10dbc:  sw       a4,-1660(gp) # 125f4 <FH_DU__I_EIN_old> # Store
 10dc0:  sb       a1,-1711(gp) # 125c1 <FH_DU__EKS_LEISTE_AKTIV> # Store
 10dc4:  sb       a3,-1722(gp) # 125b6 <FH_DU__S_FH_AUFDISC> # Store
 10dc8:  sb       t2,-1709(gp) # 125c3 <FH_DU__S_FH_FTAUF> # Store
 10dcc:  sb       a0,-1721(gp) # 125b7 <FH_DU__S_FH_ZUDISC> # Store
 10dd0:  sb       t5,-1708(gp) # 125c4 <FH_DU__S_FH_FTZU> # Store
 10dd4:  sb       t4,11(a5)                        # Store
 10dd8:  sb       a7,14(a5)                        # Store
 10ddc:  sb       t3,17(a5)                        # Store
 10de0:  sb       t1,20(a5)                        # Store
 10de4:  lw       a4,-1668(gp) # 125ec <BLOCK_ERKENNUNG_CTRL__N> # Load
 10de8:  lbu      t6,-1694(gp) # 125d2 <FH_TUERMODUL__SFHZ_copy> # Load
 10dec:  sw       a4,-1672(gp) # 125e8 <BLOCK_ERKENNUNG_CTRL__N_old> # Store
 10df0:  lbu      t0,-1697(gp) # 125cf <FH_TUERMODUL__SFHA_copy> # Load
 10df4:  sb       t5,-1681(gp) # 125df <FH_TUERMODUL__SFHZ_ZENTRAL_old> # Store
 10df8:  sb       a0,-1683(gp) # 125dd <FH_TUERMODUL__SFHZ_MEC_old> # Store
 10dfc:  lbu      a6,-1690(gp) # 125d6 <FH_TUERMODUL__BLOCK_copy> # Load
 10e00:  sb       t2,-1685(gp) # 125db <FH_TUERMODUL__SFHA_ZENTRAL_old> # Store
 10e04:  lbu      a4,-1713(gp) # 125bf <FH_DU__S_FH_TMBFAUFCAN> # Load
 10e08:  lbu      a0,-1703(gp) # 125c9 <FH_TUERMODUL__MFHA_copy> # Load
 10e0c:  sb       a3,-1687(gp) # 125d9 <FH_TUERMODUL__SFHA_MEC_old> # Store
 10e10:  lbu      a3,-1715(gp) # 125bd <FH_DU__S_FH_TMBFZUCAN> # Load
 10e14:  sb       a6,-1689(gp) # 125d7 <FH_TUERMODUL__BLOCK> # Store
 10e18:  sb       a1,-1706(gp) # 125c6 <FH_TUERMODUL__EKS_LEISTE_AKTIV_old> # Store
 10e1c:  sb       a6,-1691(gp) # 125d5 <FH_TUERMODUL__BLOCK_old> # Store
 10e20:  sb       t6,-1693(gp) # 125d3 <FH_TUERMODUL__SFHZ> # Store
 10e24:  sb       a0,-1702(gp) # 125ca <FH_TUERMODUL__MFHA> # Store
 10e28:  sb       a1,-1712(gp) # 125c0 <FH_DU__EKS_LEISTE_AKTIV_old> # Store
 10e2c:  lbu      t5,-1700(gp) # 125cc <FH_TUERMODUL__MFHZ_copy> # Load
 10e30:  sb       t6,-1695(gp) # 125d1 <FH_TUERMODUL__SFHZ_old> # Store
 10e34:  sb       a0,-1704(gp) # 125c8 <FH_TUERMODUL__MFHA_old> # Store
 10e38:  lbu      a1,-1717(gp) # 125bb <FH_DU__S_FH_TMBFZUDISC> # Load
 10e3c:  sb       t0,-1696(gp) # 125d0 <FH_TUERMODUL__SFHA> # Store
 10e40:  lbu      a6,-1719(gp) # 125b9 <FH_DU__S_FH_TMBFAUFDISC> # Load
 10e44:  sb       a4,-1714(gp) # 125be <FH_DU__S_FH_TMBFAUFCAN_old> # Store
 10e48:  lbu      t6,-1725(gp) # 125b3 <FH_DU__BLOCK_copy> # Load
 10e4c:  sb       t0,-1698(gp) # 125ce <FH_TUERMODUL__SFHA_old> # Store
... 15 weitere Befehle, siehe results/statemate/hot_blocks.txt
```

### Block 2: `FH_DU` (9,48 %)

6.662 Ausführungen × 26 Befehle = 173.212. Quelle: libstatemate.c:1351–1369

```asm
 10cfc:  lbu      a1,-1702(gp) # 125ca <FH_TUERMODUL__MFHA> # Load
 10d00:  lw       a4,-1636(gp) # 1260c <FH_TUERMODUL__I_EIN> # Load
 10d04:  lbu      a3,-1699(gp) # 125cd <FH_TUERMODUL__MFHZ> # Load
 10d08:  sw       a4,-1656(gp) # 125f8 <FH_DU__I_EIN> # Store
 10d0c:  sb       a1,-1730(gp) # 125ae <FH_DU__MFHA> # Store
 10d10:  lbu      a4,-1692(gp) # 125d4 <FH_TUERMODUL__FT> # Load
 10d14:  lbu      a1,-1705(gp) # 125c7 <FH_TUERMODUL__EKS_LEISTE_AKTIV> # Load
 10d18:  sb       a3,-1727(gp) # 125b1 <FH_DU__MFHZ> # Store
 10d1c:  lw       a3,-1632(gp) # 12610 <FH_TUERMODUL__POSITION> # Load
 10d20:  sb       a1,-1711(gp) # 125c1 <FH_DU__EKS_LEISTE_AKTIV> # Store
 10d24:  sw       a3,-1652(gp) # 125fc <FH_DU__POSITION> # Store
 10d28:  lbu      a1,-1686(gp) # 125da <FH_TUERMODUL__SFHA_MEC> # Load
 10d2c:  lbu      a3,-1684(gp) # 125dc <FH_TUERMODUL__SFHA_ZENTRAL> # Load
 10d30:  sb       a4,-1710(gp) # 125c2 <FH_DU__FT> # Store
 10d34:  lbu      a4,-1682(gp) # 125de <FH_TUERMODUL__SFHZ_MEC> # Load
 10d38:  sb       a1,-1722(gp) # 125b6 <FH_DU__S_FH_AUFDISC> # Store
 10d3c:  sb       a3,-1709(gp) # 125c3 <FH_DU__S_FH_FTAUF> # Store
 10d40:  lbu      a1,-1680(gp) # 125e0 <FH_TUERMODUL__SFHZ_ZENTRAL> # Load
 10d44:  lbu      a3,-1688(gp) # 125d8 <FH_TUERMODUL__KL_50> # Load
 10d48:  sb       a4,-1721(gp) # 125b7 <FH_DU__S_FH_ZUDISC> # Store
 10d4c:  lbu      a4,-1689(gp) # 125d7 <FH_TUERMODUL__BLOCK> # Load
 10d50:  mv       s10,t5                           # Integer
 10d52:  sb       a1,-1708(gp) # 125c4 <FH_DU__S_FH_FTZU> # Store
 10d56:  sb       a3,-1707(gp) # 125c5 <FH_DU__KL_50> # Store
 10d5a:  sb       a4,-1724(gp) # 125b4 <FH_DU__BLOCK> # Store
 10d5e:  jal      109ea <generic_BLOCK_ERKENNUNG_CTRL> # Sprung
```

### Block 3: `FH_DU` (7,66 %)

6.662 Ausführungen × 21 Befehle = 139.902. Quelle: libstatemate.c:483–1322

```asm
 10c40:  lbu      t0,-1702(gp) # 125ca <FH_TUERMODUL__MFHA> # Load
 10c44:  lbu      t6,-1699(gp) # 125cd <FH_TUERMODUL__MFHZ> # Load
 10c48:  lbu      t4,-1705(gp) # 125c7 <FH_TUERMODUL__EKS_LEISTE_AKTIV> # Load
 10c4c:  lw       t5,-1636(gp) # 1260c <FH_TUERMODUL__I_EIN> # Load
 10c50:  lbu      t1,-1692(gp) # 125d4 <FH_TUERMODUL__FT> # Load
 10c54:  lw       t3,-1632(gp) # 12610 <FH_TUERMODUL__POSITION> # Load
 10c58:  lbu      a7,-1688(gp) # 125d8 <FH_TUERMODUL__KL_50> # Load
 10c5c:  lbu      a6,-1689(gp) # 125d7 <FH_TUERMODUL__BLOCK> # Load
 10c60:  sw       t5,-1656(gp) # 125f8 <FH_DU__I_EIN> # Store
 10c64:  sb       a0,-1722(gp) # 125b6 <FH_DU__S_FH_AUFDISC> # Store
 10c68:  sb       a4,-1709(gp) # 125c3 <FH_DU__S_FH_FTAUF> # Store
 10c6c:  sb       a1,-1721(gp) # 125b7 <FH_DU__S_FH_ZUDISC> # Store
 10c70:  sb       a3,-1708(gp) # 125c4 <FH_DU__S_FH_FTZU> # Store
 10c74:  sb       t0,-1730(gp) # 125ae <FH_DU__MFHA> # Store
 10c78:  sb       t6,-1727(gp) # 125b1 <FH_DU__MFHZ> # Store
 10c7c:  sb       t4,-1711(gp) # 125c1 <FH_DU__EKS_LEISTE_AKTIV> # Store
 10c80:  sw       t3,-1652(gp) # 125fc <FH_DU__POSITION> # Store
 10c84:  sb       t1,-1710(gp) # 125c2 <FH_DU__FT> # Store
 10c88:  sb       a7,-1707(gp) # 125c5 <FH_DU__KL_50> # Store
 10c8c:  sb       a6,-1724(gp) # 125b4 <FH_DU__BLOCK> # Store
 10c90:  beqz     t2,10eca <FH_DU+0x3e0>           # Sprung
```

### Block 4: `FH_DU` (5,84 %)

6.662 Ausführungen × 16 Befehle = 106.592. Quelle: libstatemate.c:280–1307

```asm
 10be6:  lbu      a0,18(a5)                        # Load
 10bea:  lbu      a1,21(a5)                        # Load
 10bee:  lbu      a6,12(a5)                        # Load
 10bf2:  lbu      t2,15(a5)                        # Load
 10bf6:  sb       a0,16(a5)                        # Store
 10bfa:  sb       a1,19(a5)                        # Store
 10bfe:  lbu      a0,-1722(gp) # 125b6 <FH_DU__S_FH_AUFDISC> # Load
 10c02:  lbu      a1,-1721(gp) # 125b7 <FH_DU__S_FH_ZUDISC> # Load
 10c06:  sb       a4,-1684(gp) # 125dc <FH_TUERMODUL__SFHA_ZENTRAL> # Store
 10c0a:  sb       a3,-1680(gp) # 125e0 <FH_TUERMODUL__SFHZ_ZENTRAL> # Store
 10c0e:  sb       a6,10(a5)                        # Store
 10c12:  sb       t2,13(a5)                        # Store
 10c16:  sb       a0,-1686(gp) # 125da <FH_TUERMODUL__SFHA_MEC> # Store
 10c1a:  sb       a1,-1682(gp) # 125de <FH_TUERMODUL__SFHZ_MEC> # Store
 10c1e:  mv       s10,t4                           # Integer
 10c20:  beqz     a6,10c40 <FH_DU+0x156>           # Sprung
```

### Block 5: `FH_DU` (5,47 %)

3.331 Ausführungen × 30 Befehle = 99.930. Quelle: libstatemate.c:1155–1284

```asm
 10aea:  lbu      a3,-1715(gp) # 125bd <FH_DU__S_FH_TMBFZUCAN> # Load
 10aee:  lbu      t5,-1716(gp) # 125bc <FH_DU__S_FH_TMBFZUCAN_old> # Load
 10af2:  addi     sp,sp,-64                        # Integer
 10af4:  lbu      a6,-1719(gp) # 125b9 <FH_DU__S_FH_TMBFAUFDISC> # Load
 10af8:  sw       s0,56(sp)                        # Store
 10afa:  sw       s1,52(sp)                        # Store
 10afc:  sw       s2,48(sp)                        # Store
 10afe:  sw       s3,44(sp)                        # Store
 10b00:  sw       s4,40(sp)                        # Store
 10b02:  sw       s5,36(sp)                        # Store
 10b04:  sw       s6,32(sp)                        # Store
 10b06:  sw       s7,28(sp)                        # Store
 10b08:  sw       s8,24(sp)                        # Store
 10b0a:  sw       s9,20(sp)                        # Store
 10b0c:  sw       s11,12(sp)                       # Store
 10b0e:  sw       ra,60(sp)                        # Store
 10b10:  sw       s10,16(sp)                       # Store
 10b12:  addi     a5,gp,-1552 # 12660 <Bitlist>    # Integer
 10b16:  lbu      t2,-1720(gp) # 125b8 <FH_DU__S_FH_TMBFAUFDISC_old> # Load
 10b1a:  lbu      t0,-1714(gp) # 125be <FH_DU__S_FH_TMBFAUFCAN_old> # Load
 10b1e:  lbu      a1,-1717(gp) # 125bb <FH_DU__S_FH_TMBFZUDISC> # Load
 10b22:  lbu      t4,10(a5)                        # Load
 10b26:  lbu      t3,16(a5)                        # Load
 10b2a:  lbu      t1,19(a5)                        # Load
 10b2e:  lbu      a7,13(a5)                        # Load
 10b32:  lbu      a4,-1713(gp) # 125bf <FH_DU__S_FH_TMBFAUFCAN> # Load
 10b36:  lbu      t6,-1718(gp) # 125ba <FH_DU__S_FH_TMBFZUDISC_old> # Load
 10b3a:  li       a2,1                             # Integer
 10b3c:  sw       a2,-1736(gp) # 125a8 <time>      # Store
 10b40:  li       a0,0                             # Integer
```

### Block 6: `FH_DU` (5,11 %)

6.662 Ausführungen × 14 Befehle = 93.268. Quelle: libstatemate.c:1331–1349

```asm
 10cc8:  mv       s10,a2                           # Integer
 10cca:  sb       t4,-1711(gp) # 125c1 <FH_DU__EKS_LEISTE_AKTIV> # Store
 10cce:  sb       t0,-1730(gp) # 125ae <FH_DU__MFHA> # Store
 10cd2:  sw       t5,-1656(gp) # 125f8 <FH_DU__I_EIN> # Store
 10cd6:  sb       a0,-1722(gp) # 125b6 <FH_DU__S_FH_AUFDISC> # Store
 10cda:  sb       t6,-1727(gp) # 125b1 <FH_DU__MFHZ> # Store
 10cde:  sw       t3,-1652(gp) # 125fc <FH_DU__POSITION> # Store
 10ce2:  sb       t1,-1710(gp) # 125c2 <FH_DU__FT> # Store
 10ce6:  sb       a4,-1709(gp) # 125c3 <FH_DU__S_FH_FTAUF> # Store
 10cea:  sb       a1,-1721(gp) # 125b7 <FH_DU__S_FH_ZUDISC> # Store
 10cee:  sb       a3,-1708(gp) # 125c4 <FH_DU__S_FH_FTZU> # Store
 10cf2:  sb       a7,-1707(gp) # 125c5 <FH_DU__KL_50> # Store
 10cf6:  sb       a6,-1724(gp) # 125b4 <FH_DU__BLOCK> # Store
 10cfa:  jal      1098c <generic_EINKLEMMSCHUTZ_CTRL> # Sprung
```

### Block 7: `init` (3,65 %)

3.331 Ausführungen × 20 Befehle = 66.620. Quelle: libstatemate.c:251–273

```asm
 1093e:  sw       zero,-1592(gp) # 12638 <tm_entered_EINSCHALTSTROM_MESSEN_BLOCK_ERKENNUNG_CTRLch_BLOCK_ERKENNUNG_CTRL__N_copy> # Store
 10942:  sw       zero,-1596(gp) # 12634 <tm_entered_WIEDERHOLSPERRE_FH_TUERMODUL_CTRLexited_BEREIT_FH_TUERMODUL_CTRL> # Store
 10946:  sw       zero,-1600(gp) # 12630 <tm_entered_WIEDERHOLSPERRE_FH_TUERMODUL_CTRL> # Store
 1094a:  sb       zero,-1741(gp) # 125a3 <NICHT_INITIALISIERT_NICHT_INITIALISIERT_next_state> # Store
 1094e:  sb       zero,-1742(gp) # 125a2 <ZENTRAL_KINDERSICHERUNG_CTRL_next_state> # Store
 10952:  sb       zero,-1743(gp) # 125a1 <MEC_KINDERSICHERUNG_CTRL_next_state> # Store
 10956:  sb       zero,-1744(gp) # 125a0 <KINDERSICHERUNG_CTRL_KINDERSICHERUNG_CTRL_next_state> # Store
 1095a:  sb       zero,-1745(gp) # 1259f <B_FH_TUERMODUL_CTRL_next_state> # Store
 1095e:  sb       zero,-1746(gp) # 1259e <A_FH_TUERMODUL_CTRL_next_state> # Store
 10962:  sb       zero,-1747(gp) # 1259d <WIEDERHOLSPERRE_FH_TUERMODUL_CTRL_next_state> # Store
 10966:  sb       zero,-1748(gp) # 1259c <INITIALISIERT_FH_TUERMODUL_CTRL_next_state> # Store
 1096a:  sb       zero,-1749(gp) # 1259b <TIPP_SCHLIESSEN_FH_TUERMODUL_CTRL_next_state> # Store
 1096e:  sb       zero,-1750(gp) # 1259a <MANUELL_SCHLIESSEN_FH_TUERMODUL_CTRL_next_state> # Store
 10972:  sb       zero,-1751(gp) # 12599 <OEFFNEN_FH_TUERMODUL_CTRL_next_state> # Store
 10976:  sb       zero,-1752(gp) # 12598 <SCHLIESSEN_FH_TUERMODUL_CTRL_next_state> # Store
 1097a:  sb       zero,-1753(gp) # 12597 <FH_STEUERUNG_DUMMY_FH_STEUERUNG_DUMMY_next_state> # Store
 1097e:  sb       zero,-1754(gp) # 12596 <EINKLEMMSCHUTZ_CTRL_EINKLEMMSCHUTZ_CTRL_next_state> # Store
 10982:  sb       zero,-1755(gp) # 12595 <BEWEGUNG_BLOCK_ERKENNUNG_CTRL_next_state> # Store
 10986:  sb       zero,-1756(gp) # 12594 <BLOCK_ERKENNUNG_CTRL_BLOCK_ERKENNUNG_CTRL_next_state> # Store
 1098a:  ret                                       # Sprung
```

### Block 8: `memset` (3,29 %)

3.339 Ausführungen × 18 Befehle = 60.102. Quelle: keine Debug-Information

```asm
 111d4:  sw       a1,64(a3)                        # Store
 111d8:  sw       a1,68(a3)                        # Store
 111dc:  sw       a1,72(a3)                        # Store
 111e0:  sw       a1,76(a3)                        # Store
 111e4:  sw       a1,80(a3)                        # Store
 111e8:  sw       a1,84(a3)                        # Store
 111ec:  sw       a1,88(a3)                        # Store
 111f0:  sw       a1,92(a3)                        # Store
 111f4:  sw       a1,96(a3)                        # Store
 111f8:  sw       a1,100(a3)                       # Store
 111fc:  sw       a1,104(a3)                       # Store
 11200:  sw       a1,108(a3)                       # Store
 11204:  sw       a1,112(a3)                       # Store
 11208:  sw       a1,116(a3)                       # Store
 1120c:  sw       a1,120(a3)                       # Store
 11210:  sw       a1,124(a3)                       # Store
 11214:  addi     a3,a3,128                        # Integer
 11218:  bltu     a3,t1,11194 <memset+0x6c>        # Sprung
```

### Block 9: `FH_DU` (2,92 %)

6.662 Ausführungen × 8 Befehle = 53.296. Quelle: libstatemate.c:1241–1249

```asm
 10b9c:  sw       zero,-1616(gp) # 12620 <FH_TUERMODUL_CTRL__N> # Store
 10ba0:  li       a7,2                             # Integer
 10ba2:  sb       a7,-1745(gp) # 1259f <B_FH_TUERMODUL_CTRL_next_state> # Store
 10ba6:  sb       a2,-1746(gp) # 1259e <A_FH_TUERMODUL_CTRL_next_state> # Store
 10baa:  li       a0,256                           # Integer
 10bae:  sh       a0,4(a5)                         # Store
 10bb2:  sb       zero,6(a5)                       # Store
 10bb6:  sb       a2,-1747(gp) # 1259d <WIEDERHOLSPERRE_FH_TUERMODUL_CTRL_next_state> # Store
```

### Block 10: `FH_DU` (2,74 %)

3.331 Ausführungen × 15 Befehle = 49.965. Quelle: libstatemate.c:1427

```asm
 10f54:  lw       ra,60(sp)                        # Load
 10f56:  lw       s0,56(sp)                        # Load
 10f58:  lw       s1,52(sp)                        # Load
 10f5a:  lw       s2,48(sp)                        # Load
 10f5c:  lw       s3,44(sp)                        # Load
 10f5e:  lw       s4,40(sp)                        # Load
 10f60:  lw       s5,36(sp)                        # Load
 10f62:  lw       s6,32(sp)                        # Load
 10f64:  lw       s7,28(sp)                        # Load
 10f66:  lw       s8,24(sp)                        # Load
 10f68:  lw       s9,20(sp)                        # Load
 10f6a:  lw       s10,16(sp)                       # Load
 10f6c:  lw       s11,12(sp)                       # Load
 10f6e:  addi     sp,sp,64                         # Integer
 10f70:  ret                                       # Sprung
```

### Block 11: `FH_DU` (2,19 %)

6.662 Ausführungen × 6 Befehle = 39.972. Quelle: libstatemate.c:1161–1164

```asm
 10b42:  addi     a0,a0,1                          # Integer
 10b44:  sb       a0,-1740(gp) # 125a4 <step>      # Store
 10b48:  lbu      a0,-1753(gp) # 12597 <FH_STEUERUNG_DUMMY_FH_STEUERUNG_DUMMY_next_state> # Load
 10b4c:  sb       a2,-1739(gp) # 125a5 <stable>    # Store
 10b50:  li       s10,2                            # Integer
 10b52:  beq      a0,s10,10f12 <FH_DU+0x428>       # Sprung
```

### Block 12: `FH_DU` (1,82 %)

6.662 Ausführungen × 5 Befehle = 33.310. Quelle: libstatemate.c:1252–1257

```asm
 10bba:  sb       a2,11(a5)                        # Store
 10bbe:  sb       a2,17(a5)                        # Store
 10bc2:  sb       a2,20(a5)                        # Store
 10bc6:  sb       a2,14(a5)                        # Store
 10bca:  beq      a3,t5,10e9c <FH_DU+0x3b2>        # Sprung
```

### Block 13: `FH_DU` (1,28 %)

3.331 Ausführungen × 7 Befehle = 23.317. Quelle: libstatemate.c:1162

```asm
 10e8c:  lbu      a0,-1740(gp) # 125a4 <step>      # Load
 10e90:  mv       t6,a1                            # Integer
 10e92:  mv       t0,a4                            # Integer
 10e94:  mv       t2,a6                            # Integer
 10e96:  mv       t5,a3                            # Integer
 10e98:  li       a2,1                             # Integer
 10e9a:  j        10b42 <FH_DU+0x58>               # Sprung
```

### Block 14: `memset` (1,09 %)

3.332 Ausführungen × 6 Befehle = 19.992. Quelle: keine Debug-Information

```asm
 1117c:  neg      t0,t0                            # Integer
 11180:  addi     t0,t0,128                        # Integer
 11184:  sub      a3,a3,t0                         # Integer
 11188:  auipc    t2,0x0                           # Integer
 1118c:  add      t2,t2,t0                         # Integer
 1118e:  jr       12(t2) # 11194 <memset+0x6c>     # Sprung
```

### Block 15: `generic_EINKLEMMSCHUTZ_CTRL` (1,09 %)

6.662 Ausführungen × 3 Befehle = 19.986. Quelle: libstatemate.c:987

```asm
 1098c:  addi     a5,gp,-1552 # 12660 <Bitlist>    # Integer
 10990:  lbu      a4,16(a5)                        # Load
 10994:  beqz     a4,109be <generic_EINKLEMMSCHUTZ_CTRL+0x32> # Sprung
```

### Block 16: `generic_BLOCK_ERKENNUNG_CTRL` (1,09 %)

6.662 Ausführungen × 3 Befehle = 19.986. Quelle: libstatemate.c:1032

```asm
 109ea:  addi     a5,gp,-1552 # 12660 <Bitlist>    # Integer
 109ee:  lbu      a4,19(a5)                        # Load
 109f2:  beqz     a4,10a48 <generic_BLOCK_ERKENNUNG_CTRL+0x5e> # Sprung
```
