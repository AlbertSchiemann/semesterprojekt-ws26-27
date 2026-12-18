# Compiler-Profile und Bitmanipulation

## Profile
Embench legt keinen Compiler fest; unser Tool übergibt ihn an `scons` (`idtool/konfig.py`).

| Profil | Compiler | Bibliotheken und Linker |
| --- | --- | --- |
| `gcc1610` (Standard) | GCC 16.1.0, `/opt/riscv/bin` | eigene |
| `gcc1510` | GCC 15.1.0, `~/opt/riscv/bin` | von GCC 16.1.0 |
| `clang18` | Clang 18.1.8, `/usr/lib/llvm-18` | von GCC 16.1.0 |

Ohne Endung `-march=rv32gc_zifencei`, mit Endung `zb` `rv32gc_zba_zbb_zbs_zifencei`.
Zba = Adressrechnung (`sh2add`), Zbb = Grundoperationen (`andn`, `rori`, `max`),
Zbs = einzelne Bits (`bext`). Zbc und Zknh sind nicht dabei.

## Schritte
```bash
cd ~/Desktop/Semesterprojekt/Identifikations-Tool
PROFIL=gcc1610zb ./identifikation.py alles   # ein Profil neu bauen und auswerten
./identifikation.py vergleich                # Tabelle, auch profile/vergleich.csv
```

## Beispiel `nettle-sha256`: Rotation um 17
Ohne Zb drei Befehle (`profile/gcc1610/ergebnisse/nettle-sha256/programm.objdump`):
```
106f2:  slli t2,s8,0xf      # s8 << 15
106f6:  srli s10,s8,0x11    # s8 >> 17   (0x11 hex = 17 dezimal)
106fe:  add  s10,s10,t2     # zusammensetzen
```
Mit Zb ein Befehl, `rori rd,s8,0x11`:
```bash
grep -P '\trori\t\w+,s8,0x11$' profile/gcc1610zb/ergebnisse/nettle-sha256/programm.objdump
```
Ganzes Programm: (4.544.023 − 3.225.476) / 4.544.023 = **29,0 % weniger Befehle**.

## Zahlen (Stand 11.12.2026)
Ausgeführte Befehle / Speedup mit bis zu 4 neuen Befehlen. Der Speedup bezieht sich auf die
Befehlszahl des jeweiligen Profils; Annahme 1 Takt je Befehl.

```
Programm                  gcc1610         gcc1610zb           gcc1510         gcc1510zb           clang18         clang18zb
aha-mont64         4989818  1.322    4625135  1.226    4985563  1.322    4620880  1.226    6310925  1.443    6296727  1.444
crc32              3854665  1.375    3504457  1.250    3854665  1.375    3504457  1.250    3855181  1.466    3504973  1.333
depthconv          3618544  1.062    3613624  1.062    3510304  1.064    3505384  1.081    2723126  1.132    2570606  1.168
edn                3266961  1.023    3241459  1.016    3270485  1.023    3241785  1.016    3515114  1.082    3343652  1.039
huffbench          2316117  1.034    2228913  1.014    2318217  1.033    2230665  1.014    2545721  1.040    2472893  1.012
matmult-int        2780994  1.000    2780194  1.000    2782594  1.000    2781794  1.000    1187232  1.001    1187270  1.001
md5sum             2704043  1.033    2411320  1.000    2687293  1.033    2394570  1.000    2651798  1.140    2325910  1.000
nettle-aes         4142387  1.309    3564964  1.367    4127297  1.311    3549951  1.369    3538546  1.275    3251336  1.273
nettle-sha256      4544023  2.126    3225476  1.587    4545712  2.125    3227165  1.587    4537246  2.199    3257546  1.618
nsichneu           2244648  1.000    2244645  1.000    2244645  1.000    2244642  1.000    2010323  1.000    2010323  1.000
picojpeg           3372528  1.122    3287358  1.133    3374604  1.129    3284304  1.134    3444062  1.096    3299372  1.077
qrduino            3334953  1.096    3172149  1.059    3343935  1.095    3180471  1.062    3575118  1.120    3326058  1.092
sglib-combined     2670325  1.044    2582087  1.026    2583927  1.041    2505195  1.021    2774337  1.071    2609978  1.037
slre               2744970  1.042    2735390  1.042    2650083  1.028    2637461  1.028    2995112  1.016    2985986  1.016
statemate          1826381  1.002    1826381  1.002    1826383  1.002    1826383  1.002    1866491  1.002    1866491  1.002
tarfind            1110370  1.195    1146464  1.234    1110370  1.195    1146464  1.234    1170925  1.228    1134735  1.190
ud                 2594456  1.005    2549806  1.006    2560522  1.005    2549806  1.006    2564139  1.018    2562353  1.065
wikisort           1806153  1.010    1797251  1.007    1806582  1.010    1796925  1.007    1127881  1.042    1108201  1.018
xgboost            7013504  1.089    6646940  1.032    7013504  1.089    6646940  1.032    6775484  1.031    6771018  1.031
```
