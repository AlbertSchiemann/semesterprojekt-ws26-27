# Fortschritt am 27.11.2026

## Erledigt
- **Ordner:** neu strukturiert (`hardware/`, `fpga-demos/`, `archive/`), `CLAUDE.md` im Projektordner angelegt.
- **Alte Doku:** Hotspot-Zahlen in `aufgabe_3_identifikation.md` korrigiert.
- **Build:** alle 19 Embench-Benchmarks für RV32 gebaut, alle in Spike mit Exit-Code 0 (`build_embench.sh`).
- **Umgebung:** `venv-isaac/` neu erstellt.
- **Traces:** je Benchmark Trace und isaac-toolkit-Session, nur Programmcode (`run_traces.sh`).
- **Berichte:** je Benchmark Befehlsfrequenz und Hot Blocks, ab 1 % Anteil, mindestens 5 (`report_benchmark.py`).
- **Tutorial:** Hot Blocks von Hand finden (`tutorial_traces.md`).

## Verstanden
| Begriff | Kurz |
| --- | --- |
| `instrs_hist.csv` | Häufigkeit je Befehlsname (`count` absolut, `rel_count` Anteil) |
| `pcs_hist.csv` | Häufigkeit je Adresse (`pc` dezimal, im Disassembly hex) |
| Basic Block | beginnt am Funktionsanfang, Sprungziel oder nach einem Sprung; endet mit Sprung oder vor Sprungziel |
| Gewicht | Ausführungen × Befehle; Anteil = Gewicht / alle Befehle |
| Schleife | Rückwärtssprung (Ziel hat kleinere Adresse) |
| Schnittstelle | höchstens 2 × 32 Bit Eingang, 1 × 32 Bit Ergebnis, kein Speicherzugriff |

Ein Hot Block wird nicht als Ganzes zu einem Befehl. Ersetzt werden kleine Muster darin.

## Ergebnisse `aha-mont64` (4.989.818 Befehle)
- 7 Blöcke zu je 17 Befehlen × 30.272 = **72,19 %**; 16 Blöcke ab 1 % = **90,13 %**.
- Die 7 großen Blöcke liegen in Schleifen.
- Erste Kandidaten (Details: `kandidaten_aha-mont64.md`):

| Name | Operanden | Funktion in C | Erwarteter Gewinn |
| --- | --- | --- | --- |
| `fsl1` | rs1, rs2 → rd | `rd = (rs1 << 1) \| (rs2 >> 31);` | Speedup bis 1,28 |
| `fsr1` | rs1, rs2 → rd | `rd = (rs1 >> 1) \| (rs2 << 31);` | Speedup bis 1,03 |
| beide | | | bis 1,33 (gesichert 1,30) |

Annahme: 1 Takt je Befehl. Noch **nicht** mit ARISE verglichen.
