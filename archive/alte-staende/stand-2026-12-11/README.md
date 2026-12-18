# Identifikations-Tool

Führt ein RV32-Programm in Spike aus, findet die Befehlsfolgen, die ein neuer Befehl ersetzen
sollte, und schreibt sie als Liste und als Verilog. Python, nur Standardbibliothek.

**Neu hier? Zuerst [ANLEITUNG.md](ANLEITUNG.md) lesen.**

```bash
cd ~/Desktop/Semesterprojekt/Identifikations-Tool
./identifikation.py compiler          # womit wird gebaut?
./identifikation.py alles crc32       # ausführen, auswerten, Liste und Verilog
./identifikation.py vergleich         # alle Compiler-Profile nebeneinander
```

## Ordner

```
identifikation.py        Startprogramm
idtool/                  Python-Module
benchmarks/embench-iot/  Quelltexte (Kopie, Commit 09c2ed8)
profile/<profil>/        je Compiler-Profil
    programme/           ELF-Dateien und build_info.txt
    traces/              gepackte Spike-Traces
    ergebnisse/<name>/   Auswertung je Programm
    build/               Zwischendateien (entsteht beim Bauen, löschbar)
profile/vergleich.csv    alle Profile nebeneinander
docs/                    Planung und Erklärungen, Übersicht in docs/README.md
einstellungen.json       gewähltes Profil
```

Profile: `gcc1610` (Standard), `gcc1510`, `clang18`, jeweils auch mit Endung `zb`.

## Ablauf

| Schritt | Module | Was passiert |
| --- | --- | --- |
| 1 Bauen | `bauen.py`, `compiler.py` | scons übersetzt Embench mit dem Profil |
| 2 Trace | `trace.py`, `disassembly.py` | `spike -l`, nur Befehle des Programms |
| 3 Zählen | `histogramm.py`, `hotblocks.py`, `bericht.py` | CSV-Dateien, Hot Blocks |
| 4 Suchen | `kandidaten.py`, `rv32.py`, `datenfluss.py`, `lebendig.py`, `muster.py`, `familien.py`, `pruefung.py` | Muster suchen, bewerten, prüfen |
| 5 Ausgabe | `verilog.py`, `cfunktionen.py` | Verilog mit Testbench, C-Funktionen |
| optional | `vergleich.py`, `arise.py`, `arise_helfer.py` | Profile bzw. ARISE vergleichen |

`konfig.py` enthält Profile, Pfade und Grenzwerte.

## Dateien je Programm (`profile/<profil>/ergebnisse/<name>/`)

| Datei | Inhalt |
| --- | --- |
| `liste.csv` | zu optimierende Befehle (ab 1 % Einsparung), nach Gewinn und Aufwand, mit C-Funktion |
| `befehle.c`, `befehle.v`, `befehle_tb.v` | C-Funktionen, Verilog-Module, Testbench |
| `kandidaten.csv` | alle gefundenen Muster |
| `pc_histogramm.csv`, `befehle.csv`, `funktionen.csv` | wie oft lief was |
| `hot_blocks.csv`, `hot_blocks.txt` | Basic Blocks und ihr Assembler |
| `programm.objdump` | Disassembly |

Benötigt: die Compiler der Profile, RISC-V-binutils, Spike mit Proxy-Kernel, scons.
Zum Simulieren Vivado (`xvlog`, `xelab`, `xsim`). Nur für `arise`: `../extern/ROT/analysis`,
`../extern/venv-arise`, `llvm-objdump`.

## Von Hand nachprüfen (`aha-mont64`, Block `0x1038a`–`0x103ba`, Profil `gcc1610`)

```bash
E=profile/gcc1610/ergebnisse/aha-mont64
awk -F, '$1=="0x1038a"{print $3}' $E/pc_histogramm.csv                  # 30272 Ausführungen
awk -F, 'NR>1{s+=$3} END{print s}' $E/pc_histogramm.csv                 # 4989818 Befehle gesamt
sed -n '/^ *1038a:/,/^ *103ba:/p' $E/programm.objdump | grep -c ':'     # 17 Befehle im Block
grep -P '\t(b\w*|j|jal)\t.*\b1038a <' $E/programm.objdump               # bne ... 1038a (Schleife)
zcat profile/gcc1610/traces/aha-mont64.trace.gz | grep -m1 -n '0x0001038a'
```
Rechnung: 17 × 30.272 = 514.624; 514.624 / 4.989.818 = **10,31 %**.
