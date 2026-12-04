# Anleitung zum Identifikations-Tool

**Inhalt:** [Worum geht es](#worum-geht-es) · [Schnellstart](#schnellstart) ·
[Welcher Befehl wann](#welcher-befehl-wann) · [Alle Befehle](#alle-befehle) ·
[Alle Optionen](#alle-optionen) · [Ergebnisse lesen](#ergebnisse-lesen) ·
[Eigenes Programm](#ein-eigenes-c-programm-untersuchen) · [Fehler](#wenn-etwas-nicht-klappt)

## Worum geht es
Das Tool führt ein Programm in einem simulierten RISC-V-Prozessor aus, zählt mit, welche Befehle
wie oft liefen, und schlägt neue Befehle vor, die mehrere alte ersetzen könnten.

```
C-Programm → Compiler → ELF → Spike → Trace → Hot Blocks → Datenflussgraph → Kandidaten
```

| Wort | Bedeutung |
| --- | --- |
| Benchmark | Beispielprogramm zum Messen (hier aus der Sammlung Embench) |
| ELF | das fertig übersetzte Programm |
| Spike | Simulator, der einen RISC-V-Prozessor nachbildet |
| Trace | Protokoll aller ausgeführten Befehle |
| PC | Adresse eines Befehls, z. B. `0x1038a` (hexadezimal) |
| Hot Block | zusammenhängende Befehle mit besonders großem Anteil an der Laufzeit |
| Datenflussgraph | zeigt, welcher Befehl das Ergebnis welches anderen liest |
| Kandidat | Vorschlag für einen neuen Befehl: höchstens 2 Register hinein, 1 heraus, kein Speicherzugriff |
| Speedup | geschätzter Beschleunigungsfaktor (1,300 = 1,3-mal so schnell), Annahme 1 Takt je Befehl |

## Schnellstart
Terminal öffnen (`Strg` + `Alt` + `T`). Einfügen im Terminal: `Strg` + `Shift` + `V`.

```bash
cd ~/Desktop/Semesterprojekt/Identifikations-Tool
./identifikation.py pruefen                 # 1. ist alles installiert?
./identifikation.py bauen                   # 2. nur beim ersten Mal
./identifikation.py alles aha-mont64        # 3. ausführen und auswerten
./identifikation.py kandidaten aha-mont64   # 4. neue Befehle suchen
less ergebnisse/aha-mont64/kandidaten.md    # 5. lesen (blättern: Pfeiltasten, beenden: q)
```
**Alle Befehle werden im Ordner `Identifikations-Tool` eingegeben.**

## Welcher Befehl wann

| Ich möchte ... | Befehl |
| --- | --- |
| wissen, ob alles installiert ist | `pruefen` |
| sehen, welche Programme es gibt | `liste` |
| die Benchmarks (neu) übersetzen | `bauen` |
| ein Programm ausführen und auswerten (Normalfall) | `alles NAME` |
| nur den Trace neu aufzeichnen | `trace NAME` |
| nur die Auswertung neu erzeugen, Trace ist schon da | `analyse NAME` |
| Vorschläge für neue Befehle | `kandidaten NAME` |
| verstehen, wie die Befehle eines Blocks zusammenhängen | `graph NAME ADRESSE` |
| unsere Ergebnisse mit ARISE vergleichen | `arise NAME` |

`NAME` ist ein Name aus `liste` (z. B. `crc32`) oder der Pfad zu einer eigenen ELF-Datei.

Reihenfolge: `bauen` → `alles` → (`kandidaten`, `graph`, `arise`). `alles` ist `trace` + `analyse`.

## Alle Befehle
Jeder Befehl beginnt mit `./identifikation.py`. `./identifikation.py` ohne Zusatz zeigt die Kurzhilfe.

### `pruefen`
**Ist alles da?**
- **Macht:** sucht Compiler, `objdump`, `addr2line`, Spike, Proxy-Kernel, `scons` und die Teile für ARISE.
- **Wann:** beim ersten Mal, auf einem neuen Rechner oder bei unerklärlichen Fehlern.
- **Verändert:** nichts.
```bash
./identifikation.py pruefen
```
Jede Zeile soll mit `OK` beginnen. Unter "Optional" soll `alles vorhanden` stehen.

### `liste`
**Welche Programme gibt es?**
- **Macht:** zeigt alle Programme in `programme/` und ob sie schon ausgewertet sind.
- **Wann:** um die richtige Schreibweise eines Namens zu finden.
- **Verändert:** nichts.
```bash
./identifikation.py liste
```

### `bauen`
**Benchmarks übersetzen.**
- **Macht:** übersetzt alle 19 Embench-Benchmarks mit dem RISC-V-Compiler.
- **Wann:** beim ersten Mal, nach Änderungen am Quelltext oder um andere Compiler-Flags zu testen.
- **Schreibt:** `programme/*.elf` und `programme/build_info.txt` (womit gebaut wurde). Überschreibt die alten.
```bash
./identifikation.py bauen
```
Erwartet: `19 Programme in .../programme`.

**Achtung:** Nach `bauen` passen die alten Ergebnisse nicht mehr zu den neuen Programmen. Danach
immer wieder `alles`, `kandidaten` und ggf. `arise` ausführen.

### `alles`
**Ausführen und auswerten (Normalfall).**
- **Macht:** `trace` und danach `analyse`. Ohne Namen vorher auch `bauen`.
- **Wann:** immer, wenn man ein Programm neu untersuchen will.
- **Schreibt:** `traces/<name>.trace.gz` und `ergebnisse/<name>/`.
```bash
./identifikation.py alles aha-mont64          # ein Programm
./identifikation.py alles crc32 edn md5sum    # mehrere
./identifikation.py alles                     # alle (baut vorher neu)
```
Ausgabe: `aha-mont64  4989818 Befehle, schwerster Block 10.31 %`, also 4.989.818 ausgeführte
Befehle, davon 10,31 % im größten Hot Block.

### `trace`
**Nur ausführen.**
- **Macht:** startet das Programm in Spike und speichert jeden ausgeführten Befehl des Programms.
- **Wann:** wenn nur der Trace gebraucht wird oder er fehlt.
- **Schreibt:** `traces/<name>.trace.gz`, `ergebnisse/<name>/programm.objdump` (Disassembly).
```bash
./identifikation.py trace crc32
```

### `analyse`
**Nur auswerten.**
- **Macht:** zählt den Trace aus: Histogramme, Hot Blocks, Bericht.
- **Wann:** nach Änderungen am Auswertungscode oder an Grenzwerten, ohne neu zu simulieren.
- **Braucht:** vorher `trace` oder `alles` mit demselben Programm.
- **Schreibt:** `bericht.md`, `pc_histogramm.csv`, `befehle.csv`, `funktionen.csv`, `hot_blocks.csv`, `hot_blocks.txt`.
```bash
./identifikation.py analyse crc32
./identifikation.py analyse           # alle
```

### `kandidaten`
**Neue Befehle suchen.**
- **Macht:** sucht in allen Hot Blocks Befehlsfolgen, die ein neuer Befehl ersetzen kann, berechnet
  den Gewinn und prüft das Ergebnis mit Zufallswerten.
- **Wann:** nach `alles`.
- **Schreibt:** `ergebnisse/<name>/kandidaten.md` (beste 10) und `kandidaten.csv` (alle).
```bash
./identifikation.py kandidaten aha-mont64
./identifikation.py kandidaten                # alle ausgewerteten Programme
```
Ausgabe: `aha-mont64  6 Muster, Speedup zusammen 1.322, 8 Blöcke geprüft`
- `6 Muster`: so viele verschiedene Kandidaten,
- `Speedup zusammen 1.322`: mit bis zu 4 neuen Befehlen gleichzeitig,
- `8 Blöcke geprüft`: so viele veränderte Blöcke rechneten im Zufallstest wie vorher.

### `graph`
**Einen Block als Datenflussgraph ansehen.**
- **Macht:** zeigt je Befehl, von wem er liest und wer sein Ergebnis liest.
- **Wann:** um einen Kandidaten nachzuvollziehen oder selbst ein Muster zu suchen.
- **Braucht:** vorher `alles`. `ADRESSE` ist der **Anfang** eines Hot Blocks (aus `bericht.md`).
- **Schreibt:** `ergebnisse/<name>/graph_<adresse>.dot` (für Graphviz; auf diesem Rechner nicht installiert).
```bash
./identifikation.py graph aha-mont64 0x1038a
```
`#6` heißt "Befehl Nummer 6 dieses Blocks", `a1(Eingang)` "der Wert kommt von außerhalb des Blocks".

### `arise`
**Mit ARISE vergleichen (optional).**
- **Macht:** führt das fremde Werkzeug ARISE aus, prüft jeden seiner 32-Bit-Treffer und meldet, was
  ARISE findet und wir nicht.
- **Wann:** für den Vergleich im Bericht oder um Lücken in unserer Suche zu finden.
- **Braucht:** vorher `alles`; mindestens ein Name.
- **Schreibt:** `ergebnisse/<name>/arise/` (vor allem `vergleich.md`).
```bash
./identifikation.py arise aha-mont64
less ergebnisse/aha-mont64/arise/vergleich.md
```
**Wichtig:** "Gewinn laut ARISE" nicht übernehmen. Maßgeblich sind "davon gültig" und "gültiger
Gewinn": Nur diese Treffer lassen sich wirklich zu einem Befehl machen. `bei uns fehlend: 0` heißt,
dass in den Hot Blocks keine Lücke gefunden wurde.

## Alte Dateien werden ersetzt
Jeder neue Lauf überschreibt seine alten Dateien, es sammelt sich nichts an.

| Befehl | ersetzt | löscht zusätzlich, weil veraltet |
| --- | --- | --- |
| `bauen` | `programme/`, `build/` | – |
| `trace`, `analyse`, `alles` | Trace bzw. Auswertung des Programms | `kandidaten.*`, `graph_*.dot`, `arise/` dieses Programms |
| `kandidaten` | `kandidaten.md`, `kandidaten.csv` | – |
| `graph` | die `.dot`-Datei dieses Blocks | – |
| `arise` | Dateien in `arise/` | – |

Danach also `kandidaten` (und ggf. `graph`, `arise`) neu ausführen. Wer ein Ergebnis behalten will,
kopiert es vorher an einen anderen Ort.

## Alle Optionen
Optionen werden hinten angehängt, z. B. `./identifikation.py kandidaten crc32 --befehle 8`.

| Option | Gilt für | Standard | Wirkung | Wann |
| --- | --- | --- | --- | --- |
| `-h`, `--help` | alle | – | Kurzhilfe | Befehl vergessen |
| `-j N`, `--jobs N` | `trace`, `analyse`, `alles`, `kandidaten` | 4 | N Programme gleichzeitig | `-j 1` bei wenig Speicher oder zur Fehlersuche |
| `--befehle N` | `kandidaten` | 4 | bis zu N neue Befehle gemeinsam bewerten | "Wie viel bringen 2 oder 8 Befehle?" |
| `--max-groesse N` | `kandidaten`, `arise` | 12 | höchstens N alte Befehle je neuem Befehl | kleine Hardware: z. B. 4 |
| `--feste-konstanten` | `kandidaten` | aus | kein wählbares `k`, jede Zahl ist ein eigener Befehl | wenn keine Zahl im Befehlswort erlaubt ist |
| `--cc PFAD` | `bauen`, `alles` ohne Namen | RISC-V-GCC | anderer Compiler | Compilervergleich |
| `--cflags="..."` | `bauen`, `alles` ohne Namen | `-O2 -g ...` | ersetzt **alle** Compiler-Flags | z. B. `-O3` testen |
| `--ldflags="..."` | `bauen`, `alles` ohne Namen | `-march=...` | ersetzt alle Linker-Flags | zusammen mit `--cflags` |

Beispiel `-O3` (das `=` ist nötig, weil der Wert mit `-` beginnt):
```bash
./identifikation.py bauen --cflags="-O3 -g -std=gnu17 -march=rv32gc_zifencei -mabi=ilp32d" --ldflags="-march=rv32gc_zifencei -mabi=ilp32d"
./identifikation.py alles crc32
```
Zurück zum Standard: `./identifikation.py alles` und danach `./identifikation.py kandidaten`.
Getestet ist bisher nur GCC, noch kein anderer Compiler.

### Andere Werkzeugpfade (Umgebungsvariablen)
Nur nötig, wenn `pruefen` etwas nicht findet. Die Variable steht vor dem Befehl:
```bash
SPIKE=$HOME/.local/bin/spike ./identifikation.py pruefen
```

| Variable | Werkzeug |
| --- | --- |
| `RISCV_PRAEFIX` | gemeinsamer Anfang von gcc, objdump, addr2line |
| `RISCV_CC` | Compiler |
| `RISCV_OBJDUMP` | Disassembler |
| `RISCV_ADDR2LINE` | Zuordnung Adresse → Quellzeile |
| `SPIKE` | Simulator |
| `PK` | Proxy-Kernel |
| `ARISE` | Ordner mit `generator.py` (nur für `arise`) |
| `ARISE_PYTHON` | Python mit den Paketen für ARISE (nur für `arise`) |
| `LLVM_OBJDUMP` | `llvm-objdump` (nur für `arise`) |

Weitere Einstellungen stehen in `idtool/konfig.py`, etwa ab welchem Anteil ein Block als Hot Block
gilt (`MIN_ANTEIL` = 1 %, mindestens `MIN_BLOCKS` = 5).

## Ergebnisse lesen
Ordner im Dateimanager öffnen: `xdg-open ergebnisse/aha-mont64`.
CSV-Dateien mit LibreOffice Calc öffnen (Trennzeichen: Komma).

| Datei in `ergebnisse/<name>/` | Inhalt | Erzeugt von |
| --- | --- | --- |
| `bericht.md` | **hier anfangen:** Befehlsfrequenz, Funktionen, Hot Blocks | `analyse` |
| `pc_histogramm.csv` | wie oft lief jede Adresse | `analyse` |
| `befehle.csv` | wie oft lief jede Befehlsart | `analyse` |
| `funktionen.csv` | Anteil je Funktion | `analyse` |
| `hot_blocks.csv`, `hot_blocks.txt` | Blöcke und ihr Assembler | `analyse` |
| `programm.objdump` | Disassembly des ganzen Programms | `trace` |
| `kandidaten.md`, `kandidaten.csv` | Vorschläge für neue Befehle | `kandidaten` |
| `graph_<adresse>.dot` | Datenflussgraph | `graph` |
| `arise/vergleich.md` | Vergleich mit ARISE | `arise` |

### Die Hot-Block-Tabelle (`bericht.md`)
| Spalte | Bedeutung |
| --- | --- |
| Rang | 1 = größter Anteil |
| Funktion | Funktion im C-Programm |
| PC-Bereich | erste und letzte Adresse |
| Befehle | Länge des Blocks |
| Ausführungen | wie oft der Block lief |
| Anteil | Befehle × Ausführungen, geteilt durch alle Befehle |
| kumuliert | Anteile bis zu dieser Zeile zusammengezählt |
| Integer | Befehle, die weder Speicherzugriff noch Sprung sind |

### Die Kandidaten-Tabelle (`kandidaten.md`)
Beispiel, erste Zeile bei `aha-mont64`:

| Teil | Bedeutung |
| --- | --- |
| `rs1`, `rs2` | die zwei Register, die der neue Befehl liest |
| `rd` | das Register, in das er schreibt |
| `k` | eine Zahl, die fest im Befehlswort steht (hier 1 oder 31) |
| `rd = (rs1 << k) \| (rs2 >> (32 - k));` | was der Befehl rechnet, als C-Code |
| Speedup 1.312 | geschätzt 1,312-mal so schnell |
| 3 → 1 | drei alte Befehle werden zu einem |
| Stellen | an so vielen Stellen im Code anwendbar |
| Aufwand (Stufen) | grobe Hardware-Einstufung; Stufen = hintereinander liegende Rechenschritte |

- Die Gewinne in "Beste 10" **nicht addieren**: Viele Vorschläge ersetzen dieselben Befehle.
  Dafür gibt es die Tabelle "Zusammen".
- `f1`, `f2` statt `k1`, `k2` in "Zusammen" heißt: Ohne wählbares `k` war es besser.
- In `kandidaten.csv`: `gespart` = eingesparte Befehle, `folge` = ersetzte Befehle,
  `pcs` = Adressen einer Beispielstelle.
- Mit `li` kann ein Vorschlag auch einem vorhandenen Befehl entsprechen (z. B. `rs1 + 5` = `addi`).

## Ein eigenes C-Programm untersuchen
Das Programm braucht eine `main`-Funktion, die mit `return 0;` endet.
```bash
/opt/riscv/bin/riscv32-unknown-elf-gcc -O2 -g -march=rv32gc_zifencei -mabi=ilp32d meinprogramm.c -o meinprogramm.elf
./identifikation.py alles meinprogramm.elf
./identifikation.py kandidaten meinprogramm
./identifikation.py arise meinprogramm.elf      # optional; hier wieder mit Pfad
```
Das Ergebnis steht in `ergebnisse/meinprogramm/`. **Nicht denselben Namen wie ein Benchmark
verwenden**, sonst werden dessen Ergebnisse überschrieben.

## Wenn etwas nicht klappt
| Meldung | Lösung |
| --- | --- |
| `No such file or directory: ./identifikation.py` | in den Ordner wechseln (siehe Schnellstart) |
| `Programm nicht gefunden` | Schreibweise mit `liste` prüfen; ggf. erst `bauen` |
| `kein Trace vorhanden`, `Erst ausführen: ...` | zuerst `alles <name>` |
| `... ist kein Anfang eines Hot Blocks` | Anfangsadresse aus `bericht.md` nehmen |
| `Spike endete mit Code ...` | das Programm selbst ist fehlgeschlagen (Rückgabewert nicht 0) |
| `FEHLT` bei `pruefen` | Werkzeug fehlt oder liegt woanders (Umgebungsvariablen) |
| `Für ARISE fehlt: ...` | nur `arise` geht nicht, alles andere funktioniert |
| `Gegenprobe ... fehlgeschlagen` | Fehler im Tool: Ergebnis nicht verwenden, im Team melden |

## Mehr verstehen
- [docs/handanalyse_0x1038a.md](docs/handanalyse_0x1038a.md): ein Kandidat Schritt für Schritt von Hand
- [docs/automatisierung.md](docs/automatisierung.md): wie das Tool das macht und warum
- [docs/vergleich_arise.md](docs/vergleich_arise.md): Vergleich mit ARISE
- [README.md](README.md): Aufbau des Codes
