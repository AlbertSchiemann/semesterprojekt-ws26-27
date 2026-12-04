# Nächste Sitzung: Einstieg (Stand 27.11.2026)

Diese Datei zuerst lesen. Rückblick: [fortschritt_2026-11-27.md](fortschritt_2026-11-27.md).

## Arbeitsregeln
- **Nur ausführen, was konkret verlangt wird.** Bei Fragen nur antworten.
- Alles nachvollziehbar erklären: Schritte, Datei, getesteter Befehl, Beispiel mit echten Zahlen
  (siehe „Arbeitsweise“ in `CLAUDE.md`).

## Wo wir stehen
Hot Blocks sind für alle 19 Benchmarks erfasst. Als Nächstes: **Kandidaten bestimmen und notieren.**

## Plan
1. Block `0x1038a`–`0x103ba` (`aha-mont64`) von Hand als **Datenflussgraph** zeichnen.
2. Muster darin suchen und die Schnittstelle prüfen; werden Zwischenwerte später noch gebraucht?
3. `fsl1` nachvollziehen, Häufigkeit zählen, Speedup selbst nachrechnen.
4. README von ROT und ARISE-Paper lesen: Wie entsteht der Graph, welche Eingabe braucht ARISE?
5. isaac-toolkit für die Mustersuche ausprobieren, danach mit ARISE vergleichen.
6. Weitere Blöcke und Benchmarks (Vorschlag: `nettle-sha256`, `nettle-aes`), Kandidaten nach
   Gewinn und Hardwareaufwand ordnen.

Ergebnisformat: Name, Operanden, Funktion in C, erwarteter Gewinn.

## Offen oder ungeprüft
- ARISE wurde noch nicht ausgeführt; Eingabeformat unbekannt.
- `venv-rot/` zeigt auf den alten Pfad `~/identifikation`; CMake-Build in `src/ROT/llvm-pass-plugin` ebenfalls.
- `src/ROT` hat lokale, nicht committete Änderungen. Nicht verwerfen.
- Memgraph-Container lief am 27.11.; vor Nutzung mit `docker ps` prüfen.
- Gemeinsame Docker-Umgebung (Memgraph, LLVM, ETISS, Seal5): Stand nicht geprüft.
- Das Skript der `fsl1`/`fsr1`-Zählung wurde **nicht** im Projekt gespeichert (nur temporär).
- Nicht ausgearbeitete Idee: Hot Block in `nettle-sha256` enthält vermutlich SHA-256 σ1
  (vgl. Zknh `sha256sig1`).
- Aufräumen nach Absprache: `venv-isaac.alt/`, doppelte Repos `isaac-toolkit/` und `embench-iot/` in der Wurzel.

## Wichtige Dateien (in `identifikation/`)
| Pfad | Inhalt |
| --- | --- |
| `aufgaben_docs/benchmarks/<name>.md` | Bericht je Benchmark |
| `aufgaben_docs/tutorial_traces.md` | Anleitung, inkl. Hot Blocks von Hand |
| `aufgaben_docs/kandidaten_aha-mont64.md` | erste Kandidaten |
| `results/<name>/hot_blocks.csv`, `hot_blocks.txt` | Blöcke und Assembler |
| `sessions/rv32/<name>/`, `traces/rv32/` | isaac-Sessions, Traces, Disassembly |
