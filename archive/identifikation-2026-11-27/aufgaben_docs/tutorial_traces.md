# Tutorial: Von Embench zur Befehlsfrequenz

Ziel: **jedes Programm einzeln** in Spike ausführen, seinen Ausführungstrace aufzeichnen und daraus
seine Befehlsfrequenz und Hot Blocks bestimmen. Die Hot Blocks sind die Stellen, die später durch
eigene Befehle in Hardware verkürzt werden sollen. Alle Befehle gelten für diesen Rechner.

```bash
cd ~/Desktop/Semesterprojekt/identifikation
```

**Hot Blocks von Hand finden:** [Schritt für Schritt](#hot-blocks-selbst-finden-schritt-für-schritt).

## Kurzfassung (ein Programm)

```bash
./build_embench.sh               # 1. bauen und in Spike prüfen (nur einmal)
./run_traces.sh crc32            # 2. Trace, Analyse und Bericht für dieses Programm
```

Ergebnis: `aufgaben_docs/benchmarks/crc32.md`. Alle Berichte: [benchmarks/README.md](benchmarks/README.md).
Ohne Namen bearbeitet `./run_traces.sh` alle Programme nacheinander, jedes getrennt.

## 0. Voraussetzungen

| Werkzeug | Ort |
| --- | --- |
| RISC-V-GCC 16.1.0 | `/opt/riscv/bin/` |
| Spike | `~/.local/bin/spike` |
| Proxy-Kernel (RV32) | `~/.local/riscv32-unknown-elf/bin/pk` |
| scons | `/usr/bin/scons` |
| Python 3.12 | `~/miniforge3/bin/python3.12` |
| Repos | `src/embench-iot`, `src/isaac-toolkit` (Commit `5e4a364`) |

Diese Werkzeuge waren schon installiert. Ihre Installation ist hier nicht beschrieben.

### Python-Umgebung (nur einmal)

Nur nötig, wenn `venv-isaac/` fehlt oder der Projektordner verschoben wurde
(venvs enthalten absolute Pfade).

```bash
~/miniforge3/bin/python3.12 -m venv venv-isaac      # vorhandenen Ordner vorher umbenennen
venv-isaac/bin/pip install -r requirements-isaac.lock.txt
venv-isaac/bin/pip install -e src/isaac-toolkit --no-deps
venv-isaac/bin/python -c "import isaac_toolkit; print(isaac_toolkit.__file__)"
```

## 1. Benchmarks bauen

`./build_embench.sh` baut mit scons nach `embench/bd-rv32/` und startet jedes Programm in Spike.
Jede Zeile muss `OK` zeigen. Details: [embench_build.md](embench_build.md).

Wichtig: `GLOBAL_SCALE_FACTOR` und `WARMUP_HEAT` sind Makros. scons setzt sie über `gsf=1` und
`warmup_heat=1`; beim direkten Aufruf von `gcc` braucht man `-D...`.

## 2. Trace aufzeichnen und analysieren

```bash
./run_traces.sh                  # alle
./run_traces.sh crc32 edn        # nur einzelne
```

Eine vorhandene Session in `sessions/rv32/<name>/` wird dabei **gelöscht und neu erzeugt**.

### Dieselben Schritte von Hand (Beispiel `crc32`)

```bash
export PATH=/opt/riscv/bin:$HOME/.local/bin:$PATH MPLBACKEND=Agg
N=crc32
ELF=embench/bd-rv32/src/$N/$N
TRACE=traces/rv32/$N.spike.trace
SESS=sessions/rv32/$N
PY=venv-isaac/bin/python
mkdir -p traces/rv32 sessions/rv32

# Trace: -l protokolliert jeden Befehl auf stderr
spike -l --isa=rv32gc_zifencei ~/.local/riscv32-unknown-elf/bin/pk $ELF 2>&1 >/dev/null |
  LC_ALL=C awk '/^core +[0-9]+: 0x/ && $3 >= "0x00010000" && $3 < "0x80000000"' > $TRACE
riscv32-unknown-elf-objdump -d $ELF > traces/rv32/$N.objdump

# Session anlegen (vorhandene vorher entfernen) und Daten laden
$PY -m isaac_toolkit.session.create             --session $SESS
$PY -m isaac_toolkit.frontend.elf.riscv         $ELF   --session $SESS
$PY -m isaac_toolkit.frontend.disass.objdump    traces/rv32/$N.objdump --session $SESS
$PY -m isaac_toolkit.analysis.static.dwarf      --session $SESS
$PY -m isaac_toolkit.frontend.instr_trace.spike $TRACE --session $SESS

# Analysen
$PY -m isaac_toolkit.analysis.dynamic.histogram.instr    --session $SESS
$PY -m isaac_toolkit.analysis.dynamic.histogram.opcode   --session $SESS
$PY -m isaac_toolkit.analysis.dynamic.histogram.pc       --session $SESS
$PY -m isaac_toolkit.analysis.dynamic.trace.basic_blocks --session $SESS
```

Die Tabellen liegen danach als `.pkl` in `$SESS/table/`. `run_traces.sh` exportiert sie zusätzlich
als CSV:

```bash
$PY -c "import pandas as pd; pd.read_pickle('$SESS/table/instrs_hist.pkl').to_csv('$SESS/instrs_hist.csv', index=False)"
```

### Warum der `awk`-Filter?

Ohne ihn enthält der Trace auch Spike-BootROM (`0x1000`) und Proxy-Kernel (ab `0x80000000`),
bei `matmult-int` rund 8 %. Diese Befehle gehören nicht zum Programm.

## 3. Bericht je Programm

`run_traces.sh` ruft das am Ende selbst auf. Einzeln:

```bash
venv-isaac/bin/python report_benchmark.py crc32
```

| Datei | Inhalt (jeweils nur dieses Programm) |
| --- | --- |
| `aufgaben_docs/benchmarks/<name>.md` | Befehlsfrequenz, Funktionen, Hot Blocks ab 1 % Anteil (mindestens 5) mit Assembler |
| `results/<name>/befehle.csv` | alle Befehle mit Anzahl und Anteil |
| `results/<name>/funktionen.csv` | Anteil je Funktion |
| `results/<name>/hot_blocks.csv` | alle ausgeführten Basic Blocks |
| `results/<name>/hot_blocks.txt` | vollständiger Assembler derselben Hot Blocks |

## Hot Blocks selbst finden (Schritt für Schritt)

Beispiel `aha-mont64`. Voraussetzung: `./run_traces.sh aha-mont64` ist gelaufen.
Alle Befehle im selben Terminal ausführen.

```bash
cd ~/Desktop/Semesterprojekt/identifikation
N=aha-mont64
H=sessions/rv32/$N/pcs_hist.csv     # wie oft lief jede Adresse (pc dezimal)
D=traces/rv32/$N.objdump            # Disassembly (Adressen hexadezimal)
O=results/$N
mkdir -p $O
```

### Schritt 1: Häufige PCs in `pcs_hist.csv` suchen

```bash
tail -n +2 $H | sort -t, -k2,2nr -k1,1n | head        # Spalten: pc,count,rel_count
```

Wir starten mit `66442` (30.272 Ausführungen).

### Schritt 2: Dezimal in Hex umrechnen

```bash
printf '%x\n' 66442                  # -> 1038a
```

### Schritt 3: Zahlen neben das Disassembly schreiben

```bash
awk 'FNR==NR {split($0,f,","); if (FNR>1) n[sprintf("%x",f[1])]=f[2]; next}
     /^ *[0-9a-f]+:\t/ {a=$1; sub(/:$/,"",a); printf "%8d %s\n", n[a], $0; next}
     {print}' $H $D > $O/annotiert.txt

grep -B6 -A22 ' 1038a:' $O/annotiert.txt
```

Links steht jetzt die Ausführungszahl (0 = nie ausgeführt).

### Schritt 4: Blockgrenzen bestimmen

Von der Startadresse aus Zeile für Zeile nach oben und unten gehen. Ein Block

- **beginnt** an einem Funktionsanfang, an einem Sprungziel oder nach einem Sprungbefehl,
- **endet** mit einem Sprungbefehl (`b...`, `j`, `jr`, `jal`, `jalr`, `ret`, `ecall`) oder vor dem nächsten Sprungziel,
- hat überall **dieselbe Ausführungszahl**.

Im Beispiel: oben springt die Zahl bei `10388` auf 473, unten steht bei `103ba` ein `bltu`.
Vermutung: Block `1038a` bis `103ba`.

### Schritt 5: Sprungziele prüfen

Gibt es Sprünge auf eine Adresse innerhalb des vermuteten Blocks?

```bash
START=1038a; ENDE=103ba
sed -n "/^ *$START:/,/^ *$ENDE:/p" $D | grep -oP '^ *\K[0-9a-f]+(?=:)' |
  while read a; do grep -P "\t(b\w*|j|jal)\t.*\b$a <" $D || true; done
```

- Treffer auf **`START`**: bestätigt den Blockanfang.
- Treffer auf eine **spätere** Adresse: dort beginnt ein neuer Block, der erste endet davor.

Ausgabe im Beispiel: nur `103e4: bne t1,s6,1038a`. Der Block stimmt.

### Schritt 6: Schleife erkennen

Steht der Sprung aus Schritt 5 an einer **höheren** Adresse als sein Ziel (`103e4` > `1038a`),
ist es ein Rückwärtssprung, also eine Schleife.

### Schritt 7: Gewicht und Anteil berechnen

```bash
LAENGE=$(sed -n "/^ *$START:/,/^ *$ENDE:/p" $D | grep -cP '^ *[0-9a-f]+:\t')
FREQ=$(awk -F, -v p=$((16#$START)) '$1==p {print $2}' $H)
GESAMT=$(awk -F, 'NR>1 {s+=$2} END {print s}' $H)
awk -v l=$LAENGE -v f=$FREQ -v g=$GESAMT \
  'BEGIN {printf "%d Befehle x %d = %d  (%.2f %% von %d)\n", l, f, l*f, 100*l*f/g, g}'
```

Erwartet: `17 Befehle x 30272 = 514624  (10.31 % von 4989818)`

### Schritt 8: Weitere Blöcke und Kontrolle

Die Schritte 1–7 für weitere häufige Adressen wiederholen, die noch in keinem Block liegen.
Der häufigste PC liegt nicht zwingend im schwersten Block, entscheidend ist das **Gewicht**.
Vergleich mit dem Skript, das alle Blöcke nach denselben Regeln bestimmt:

```bash
head $O/hot_blocks.csv
```

### Optional: Ablauf im Trace ansehen

```bash
T=traces/rv32/$N.spike.trace
grep -n -m3 "0x000$START " $T        # Hex in Kleinbuchstaben; passt für fünfstellige Adressen
sed -n '395,421p' $T                 # Zeilennummern um den ersten Treffer
```

## 4. Ergebnisse richtig lesen

- **Befehlsfrequenz aus `instrs_hist`,** nicht aus `opcodes_hist`: Letzteres ordnet komprimierte Befehle teils falsch zu.
- **Hot Blocks aus `report_benchmark.py`:** Sie werden aus den exakten PC-Zählern (`pcs_hist`) und dem
  Disassembly gebildet und überlappen nicht. Die Blöcke in `pc2bb` von isaac-toolkit können sich
  überlappen und zeigen Schleifen dadurch kleiner an (`matmult-int`: 87,5 % statt 92,05 %).
- **Befehle sind keine Takte.** Ein Speedup daraus ist eine Schätzung (1 Takt je Befehl).
- **Der Trace umfasst den ganzen Programmlauf,** also auch Initialisierung, Warm-up und Prüfung.
- **Hilfscode zählt mit:** Bei `crc32` und `tarfind` entfällt viel auf den Zufallsgenerator `rand_beebs`.
- Die Werte hängen von Compiler und Flags ab. Beides bei jedem Ergebnis angeben.

### Kontrolle

Die Summe in `instrs_hist.csv` muss der Zeilenzahl des Traces entsprechen:

```bash
wc -l < $TRACE
awk -F, 'NR>1 {s+=$2} END {print s}' $SESS/instrs_hist.csv
```

## 5. Fehlersuche

| Problem | Ursache und Lösung |
| --- | --- |
| `'GLOBAL_SCALE_FACTOR' undeclared` | `-DGLOBAL_SCALE_FACTOR=1 -DWARMUP_HEAT=1` fehlt |
| `wikisort`: `two or more data types` | mit `-std=gnu17` bauen |
| `No module named isaac_toolkit` oder `bad interpreter` | venv neu anlegen (Abschnitt 0) |
| Fehler in `run_traces.sh` | Log in `traces/rv32/<name>.isaac.log` |
| `Pandas4Warning` im Log | nur eine Warnung |

## Nächster Schritt

Je Programm: aus seinen Hot Blocks Datenflussgraphen bilden, Muster mit höchstens zwei Eingängen, einem
Ergebnis und ohne Speicherzugriff suchen und mit ARISE vergleichen.
