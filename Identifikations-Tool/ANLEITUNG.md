# Anleitung für Einsteiger

## Was macht das Tool?
Es führt ein Programm in einem simulierten RISC-V-Prozessor aus und zählt mit, welche Befehle wie
oft liefen. So findet man die Stellen, an denen die meiste Zeit verbraucht wird (**Hot Blocks**).
Für diese Stellen sollen später eigene Befehle in Hardware entstehen.

| Wort | Bedeutung |
| --- | --- |
| Benchmark | Beispielprogramm zum Messen (hier aus der Sammlung Embench) |
| ELF | das fertig übersetzte Programm |
| Spike | Simulator, der einen RISC-V-Prozessor nachbildet |
| Trace | Protokoll aller ausgeführten Befehle |
| PC | Adresse eines Befehls, z. B. `0x1038a` (hexadezimal) |
| Hot Block | zusammenhängende Befehle, die besonders viel Anteil haben |

## 1. Terminal öffnen und in den Ordner wechseln
Terminal öffnen mit `Strg` + `Alt` + `T`, dann diese Zeile einfügen und `Enter` drücken:
```bash
cd ~/Desktop/Semesterprojekt/Identifikations-Tool
```
Alle weiteren Befehle werden in diesem Ordner eingegeben. Einfügen im Terminal: `Strg` + `Shift` + `V`.

## 2. Prüfen, ob alles installiert ist
```bash
./identifikation.py pruefen
```
Jede Zeile muss mit `OK` beginnen. Steht irgendwo `FEHLT`, hilft jemand aus dem Team.

## 3. Benchmarks übersetzen (nur beim ersten Mal)
```bash
./identifikation.py bauen
```
Erwartet: `19 Programme in .../programme`.

## 4. Ansehen, welche Benchmarks es gibt
```bash
./identifikation.py liste
```

## 5. Einen Benchmark ausführen
Den Namen aus der Liste hinten anhängen:
```bash
./identifikation.py alles aha-mont64
```
Erwartet:
```
aha-mont64          4989818 Befehle, schwerster Block 10.31 %
```
Das heißt: Das Programm hat 4.989.818 Befehle ausgeführt, 10,31 % davon im größten Hot Block.

Mehrere auf einmal:
```bash
./identifikation.py alles crc32 edn md5sum
```
Alle 19 (übersetzt vorher neu, dauert etwa eine halbe Minute):
```bash
./identifikation.py alles
```

## 6. Ergebnisse ansehen
Bericht im Terminal lesen (blättern mit den Pfeiltasten, beenden mit `q`):
```bash
less ergebnisse/aha-mont64/bericht.md
```
Oder den Ordner im Dateimanager öffnen:
```bash
xdg-open ergebnisse/aha-mont64
```
| Datei | Wofür | Öffnen mit |
| --- | --- | --- |
| `bericht.md` | **hier anfangen**: Übersicht und Hot Blocks | Texteditor |
| `pc_histogramm.csv` | wie oft lief jede Adresse | LibreOffice Calc (Trennzeichen: Komma) |
| `hot_blocks.csv` | alle Blöcke, schwerster zuerst | LibreOffice Calc |
| `hot_blocks.txt` | Assembler der Hot Blocks | Texteditor |
| `befehle.csv` | wie oft lief jede Befehlsart | LibreOffice Calc |

### So liest man die Hot-Block-Tabelle
| Spalte | Bedeutung |
| --- | --- |
| Rang | 1 = größter Anteil |
| Funktion | Name der Funktion im C-Programm |
| PC-Bereich | erste und letzte Adresse des Blocks |
| Befehle | Länge des Blocks |
| Ausführungen | wie oft der Block lief |
| Anteil | Befehle × Ausführungen, geteilt durch alle Befehle |

## 7. Vorschläge für neue Befehle suchen
Nach Schritt 5:
```bash
./identifikation.py kandidaten aha-mont64
less ergebnisse/aha-mont64/kandidaten.md
```
Jede Zeile ist ein möglicher neuer Befehl: `rs1`, `rs2` sind die zwei Eingaben, `rd` das Ergebnis.
**Speedup 1,279** heißt: Das Programm wäre schätzungsweise 1,279-mal so schnell.
Ohne Namen (`./identifikation.py kandidaten`) werden alle Programme durchsucht.
Wie das funktioniert: [docs/handanalyse_0x1038a.md](docs/handanalyse_0x1038a.md).

## 8. Ein eigenes C-Programm untersuchen
Das Programm braucht eine `main`-Funktion. Erst übersetzen, dann auswerten
(`meinprogramm.c` liegt im aktuellen Ordner):
```bash
/opt/riscv/bin/riscv32-unknown-elf-gcc -O2 -g -march=rv32gc_zifencei -mabi=ilp32d meinprogramm.c -o meinprogramm.elf
./identifikation.py alles meinprogramm.elf
```
Das Ergebnis steht in `ergebnisse/meinprogramm/`. Das Programm muss mit `return 0;` enden,
sonst meldet das Tool einen Fehler.

## Wenn etwas nicht klappt
| Meldung | Lösung |
| --- | --- |
| `No such file or directory: ./identifikation.py` | Schritt 1 wiederholen (falscher Ordner) |
| `Programm nicht gefunden` | Schreibweise mit `liste` prüfen; ggf. erst `bauen` |
| `kein Trace vorhanden` | `alles <name>` statt `analyse <name>` verwenden |
| `Spike endete mit Code ...` | Das Programm selbst ist fehlgeschlagen (Rückgabewert nicht 0) |
| `FEHLT` bei `pruefen` | Werkzeug ist nicht installiert oder liegt woanders |

Übersicht aller Befehle: `./identifikation.py` ohne Zusatz.
