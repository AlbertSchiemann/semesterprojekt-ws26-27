# Dynamische Profiling-Analyse: `matmult-int` mit `isaac-toolkit`

## 1. Einordnung im Gesamt-Workflow (ISE-Identifikation)

Im Rahmen der Identifikation von Custom Instructions (Instruction Set Extensions, ISE) für RISC-V bildet dieser Durchlauf den **Start-Meilenstein** vor dem Abgleich mit dem **ARISE-Tool** (aus dem ROT-Repository):

1. **Kompilierung & Simulation (Erledigt):** Das Embench-Programm `matmult-int` wurde für RISC-V kompiliert (`ELF`) und im Simulator **Spike** ausgeführt, wobei der vollständige Ausführungstrace aufgezeichnet wurde.
2. **Häufigkeitsanalyse (Erledigt):** Mithilfe von `isaac-toolkit` wurden alle ausgeführten Instruktionen (`instrs_hist`), Programmzähler (`pc_hist`) und Opcodes (`opcodes_hist`) ausgezählt.
   * *Methodischer Hinweis:* Für die ISE-Bewertung wird **`instrs_hist`** anstelle von `opcodes_hist` verwendet, da `opcodes_hist` nur grobe 7-Bit-Opcode-Familien erfasst und 16-Bit komprimierte RISC-V-Instruktionen (`RVC`, z. B. `c.add`) falsch zuordnen kann (z. B. als `JALR`).
3. **Hot-Spot- & Basic-Block-Erkennung (Erledigt):** Aus dem Trace und den DWARF-Debug-Symbolen wurden alle ausgeführten Basic Blocks (`pc2bb`) rekonstruiert und nach Laufzeitgewicht sortiert.
4. **Datenflussgraph & Kandidatenauswahl (Nächster Schritt):** Überführung der heißen Basic Blocks in einen Datenflussgraphen (CDFG) und Vergleich der ISE-Kandidaten mit **ARISE**.

---

## 2. Zusammenfassung der Kennzahlen (`pc2bb.csv`)

Die Auswertung des Spike-Traces von `matmult-int` ergab folgende Gesamtwerte:

* **Eindeutige Basic Blocks:** 828 (verteilt auf 23 benannte Funktionen sowie unbenannte System-/Laufzeitbereiche)
* **Gesamtzahl der Block-Ausführungen (`freq`):** 396.363
* **Gesamtzahl ausgeführter Instruktionen (`weight`):** 3.016.448
* **Blockgröße (`num_instrs`):** Median **4 Instruktionen** (Mittelwert: 6,07 | Min: 0 | Max: 44 | Std: 6,60)
* **Ausführungshäufigkeit (`freq`):** Extrem rechtsschief – Median **2** (75 %-Quantil: 10), Maximum **304.000**

### Aufteilung nach Adressraum

| Adressbereich | Zuordnung | Anzahl Basic Blocks | Instruktionen (`weight`) | Anteil an Gesamtlaufzeit |
| :--- | :--- | :---: | :---: | :---: |
| `< 0x80000000` | Benchmark-ELF (`matmult-int`) | 110 | 2.781.001 | **92,19 %** |
| `>= 0x80000000` | Spike BootROM / Proxy-Kernel / Traps (`NaN`) | 718 | 235.447 | **7,81 %** |

---

## 3. Top-Hotspots (Basic Blocks & Funktionen)

![Laufzeit pro Funktion](../sessions/matmult-int/plots/runtime_per_func.jpg)

### Top 8 Basic Blocks nach Laufzeitgewicht (`weight = freq × num_instrs`)

| Rang | Funktion | Start-PC | End-PC | Instruktionen | Ausführungen (`freq`) | Gewicht (`weight`) | Anteil (`rel_weight`) | Kumuliert |
| :---: | :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **1** | `Multiply` | `0x000101b8` | `0x000101d0` | 8 | 304.000 | 2.432.000 | **80,62 %** | 80,62 % |
| **2** | `Multiply` | `0x000101ac` | `0x000101d0` | 12 | 15.200 | 182.400 | **6,05 %** | 86,67 % |
| **3** | `Multiply` | `0x000101d4` | `0x000101da` | 3 | 16.000 | 48.000 | **1,59 %** | 88,26 % |
| **4** | `benchmark_body.isra.0` | `0x00010258` | `0x00010270` | 11 | 3.960 | 43.560 | **1,44 %** | 89,71 % |
| **5** | `benchmark_body.isra.0` | `0x00010232` | `0x0001024e` | 11 | 3.960 | 43.560 | **1,44 %** | 91,15 % |
| **6** | `NaN` (Runtime/Trap) | `0x8000a0d4` | `0x8000a0da` | 3 | 12.547 | 37.641 | **1,25 %** | 92,40 % |
| **7** | `NaN` (Runtime/Trap) | `0x80003aa8` | `0x80003ab2` | 4 | 6.368 | 25.472 | **0,84 %** | 93,24 % |
| **8** | `NaN` (Runtime/Trap) | `0x8000a0fc` | `0x8000a118` | 10 | 2.333 | 23.330 | **0,77 %** | 94,02 % |

### Top-Funktionen nach Gesamtgewicht

| Funktion | Basic Blocks | Ausführungen (`freq`) | Gewicht (`weight`) | Anteil (`rel_weight`) |
| :--- | :---: | :---: | :---: | :---: |
| `Multiply` | 7 | 336.840 | 2.676.200 | **88,72 %** |
| `NaN` (System / BootROM / Traps) | 719 | 49.512 | 235.451 | **7,81 %** |
| `benchmark_body.isra.0` | 11 | 8.124 | 88.566 | **2,94 %** |
| `initialise_benchmark` | 9 | 841 | 9.741 | **0,32 %** |
| `memcmp` | 5 | 803 | 2.806 | **0,09 %** |
| `memset` | 13 | 80 | 2.353 | **0,08 %** |
| `verify_benchmark` | 4 | 102 | 1.115 | **0,04 %** |

---

## 4. Kernbeobachtungen für den ARISE-Vergleich

* **Dominanter Einzel-Hotspot:** Die innere Schleife in `Multiply` (8 Instruktionen, `0x000101b8`–`0x000101d0`) wird **320.000-mal** durchlaufen und verursacht damit 2.560.000 Instruktionen, also **84,87 %** aller ausgeführten Instruktionen. Insgesamt entfallen **88,72 %** auf `Multiply`. Hier liegt das größte Potenzial für ISEs; nach Amdahl begrenzt dieser Anteil den erreichbaren Speedup.
* **Schleifenstruktur (überlappende Blöcke):** Die innere Schleife läuft $16.000 \times 20 = 320.000$-mal. `pc2bb` verteilt diese Durchläufe auf vier Blöcke, die alle bei `0x000101d0` enden:

| Start-PC | Instruktionen | `freq` | Enthaltene Iterationen |
| :---: | :---: | :---: | :--- |
| `0x000101b8` | 8 | 304.000 | Iterationen 2–20 ($16.000 \times 19$) |
| `0x000101ac` | 12 | 15.200 | 1. Iteration mit Initialisierung |
| `0x000101a0` | 15 | 760 | 1. Iteration, Einstieg weiter oben |
| `0x00010196` | 18 | 40 | 1. Iteration, Einstieg weiter oben |

  Die 80,62 % in der Block-Tabelle zählen daher nur die Iterationen 2–20. Nachgeprüft durch Zählen der PCs im Spike-Trace.
* **Filterung der `NaN`-Blöcke:** Von den 719 Blöcken ohne Funktionsnamen (235.451 Instruktionen) liegen 718 ab `0x80000000` (235.447 Instruktionen, Simulator-/Boot-Overhead), einer liegt darunter (4 Instruktionen). Sie sollten beim Vergleich mit ARISE herausgefiltert werden.

---

## 5. Ablageort der generierten Artifacts

Alle Ergebnisse befinden sich im Session-Verzeichnis `~/Desktop/Semesterprojekt/identifikation/sessions/matmult-int/`:
* `instrs_hist.csv` & `opcodes_hist.csv` – Exportierte Instruktions- und Opcode-Häufigkeiten
* `pc2bb.csv` – Exportierte Basic-Block-Tabelle
* `table/pc2bb.pkl`, `table/instrs_hist.pkl`, `table/pcs_hist.pkl` – Interne `isaac-toolkit`-DataFrames
* `plots/` – Visualisierungen der Laufzeitverteilung