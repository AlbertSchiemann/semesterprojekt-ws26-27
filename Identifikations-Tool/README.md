# Identifikations-Tool

Findet in RV32-Programmen die Hot Blocks, aus denen später Custom Instructions entstehen sollen.
Das Tool arbeitet nur auf dem fertigen ELF und seinem Trace. Python, nur Standardbibliothek
(später Übersetzung nach Rust).

**Neu hier? Zuerst [ANLEITUNG.md](ANLEITUNG.md) lesen.**

## Benutzung

```bash
cd ~/Desktop/Semesterprojekt/Identifikations-Tool
./identifikation.py alles                 # bauen, Trace, Analyse für alle Programme
./identifikation.py alles aha-mont64      # nur ein Programm (ohne neu zu bauen)
./identifikation.py analyse crc32         # nur auswerten, Trace ist schon da
./identifikation.py alles /pfad/zu/x.elf  # eigenes RV32-ELF
```

Anderer Compiler oder andere Flags (nur mit dem GCC-Standard getestet):

```bash
./identifikation.py alles --cc /pfad/zum/compiler --cflags="-O3 -g ..." --ldflags="..."
```

`bauen` (auch in `alles` ohne Namen) übersetzt alle Benchmarks neu und überschreibt `programme/`.
Werkzeugpfade lassen sich mit `RISCV_PRAEFIX`, `RISCV_CC`, `SPIKE`, `PK` ändern (`idtool/konfig.py`).
Benötigt: RISC-V-GCC und binutils, Spike mit Proxy-Kernel, scons (nur zum Bauen).
Nur für `arise` zusätzlich: `../extern/ROT/analysis`, `../extern/venv-arise`, `llvm-objdump`.

## Ordner

| Ordner | Inhalt |
| --- | --- |
| `identifikation.py` | Startprogramm |
| `idtool/` | Python-Module, je Schritt eines |
| `benchmarks/embench-iot/` | Quelltexte (Kopie, Commit `09c2ed8`) |
| `programme/` | kompilierte ELF-Dateien, `build_info.txt` |
| `ergebnisse/<name>/` | Auswertung je Programm |
| `traces/` | gepackte Spike-Traces |
| `build/` | Zwischendateien, löschbar |
| `docs/` | Kandidaten, Übergabe, Protokolle |

## Ablauf

| Schritt | Modul | Was passiert |
| --- | --- | --- |
| 1 Bauen | `bauen.py` | scons übersetzt Embench |
| 2 Trace | `trace.py` | `spike -l`; behalten wird, was im Disassembly des Programms steht |
| 3 Histogramm | `histogramm.py` | Ausführungen je Adresse und je Befehl zählen |
| 4 Hot Blocks | `hotblocks.py` | Basic Blocks bilden, Gewicht = Ausführungen × Befehle |
| 5 Bericht | `bericht.py` | CSV-Dateien und `bericht.md` |
| 6 Kandidaten | `kandidaten.py` mit `rv32.py`, `datenfluss.py`, `lebendig.py`, `muster.py`, `familien.py`, `pruefung.py` | Muster suchen, wählbares `k` bilden, bewerten, prüfen |
| 7 Vergleich (optional) | `arise.py`, `arise_helfer.py` | ARISE ausführen und seine Treffer prüfen |

Kandidatensuche: `./identifikation.py kandidaten [NAME]` → `ergebnisse/<name>/kandidaten.md`.
Erklärung: [docs/handanalyse_0x1038a.md](docs/handanalyse_0x1038a.md), [docs/automatisierung.md](docs/automatisierung.md).

`disassembly.py` liest die Ausgabe von `objdump -d`, `konfig.py` enthält Pfade und Grenzwerte.

## Dateien je Programm (`ergebnisse/<name>/`)

| Datei | Inhalt |
| --- | --- |
| `bericht.md` | Befehlsfrequenz, Funktionen, Hot Blocks mit Assembler |
| `pc_histogramm.csv` | je ausgeführter Adresse: `pc_hex`, `pc_dez`, `anzahl`, `anteil`, Funktion, Befehl |
| `befehle.csv` | Anzahl je Befehl (`c.`-Form mit Langform zusammengefasst) |
| `funktionen.csv` | Anteil je Funktion |
| `hot_blocks.csv` | alle ausgeführten Basic Blocks, schwerster zuerst |
| `hot_blocks.txt` | vollständiger Assembler der Blöcke im Bericht |
| `programm.objdump` | Disassembly |

Begriffe: **PC** = Adresse eines Befehls (`pc_hex` hexadezimal, `pc_dez` dezimal).
**Basic Block** = Befehle, die immer nacheinander ohne Sprung hinein oder heraus laufen.
**Anteil** = Bruchteil aller ausgeführten Befehle (0,10 = 10 %). Befehle sind keine Takte.

## Von Hand nachprüfen (Beispiel `aha-mont64`, Block `0x1038a`–`0x103ba`)

```bash
H=ergebnisse/aha-mont64/pc_histogramm.csv
D=ergebnisse/aha-mont64/programm.objdump
```

1. Wie oft lief die erste Adresse? Ergebnis `30272`.
   ```bash
   awk -F, '$1=="0x1038a"{print $3}' $H
   ```
2. Wie viele Befehle liefen insgesamt? Ergebnis `4989818`.
   ```bash
   awk -F, 'NR>1{s+=$3} END{print s}' $H
   ```
3. Wie viele Befehle hat der Block? Ergebnis `17`.
   ```bash
   sed -n '/^ *1038a:/,/^ *103ba:/p' $D | grep -c ':'
   ```
4. Wer springt auf den Blockanfang? Ergebnis: `103e4: bne t1,s6,1038a`, ein Rückwärtssprung, also eine Schleife.
   ```bash
   grep -P '\t(b\w*|j|jal)\t.*\b1038a <' $D
   ```
5. Rechnung: 17 × 30.272 = 514.624 Befehle; 514.624 / 4.989.818 = **10,31 %**.
6. Im Trace ansehen (erster Treffer in Zeile 398):
   ```bash
   zcat traces/aha-mont64.trace.gz | grep -m1 -n '0x0001038a'
   ```

## Stand

Schritte 1–7 sind fertig. Für alle 19 Programme stimmen PC-Histogramm, Befehlszahlen, Funktionen
und Hot Blocks mit der früheren Auswertung über isaac-toolkit überein (geprüft am 04.12.2026).
ARISE-Vergleich: `docs/vergleich_arise.md` (alle 19 Programme). Noch offen: VHDL. Siehe `docs/naechste_sitzung.md`.
