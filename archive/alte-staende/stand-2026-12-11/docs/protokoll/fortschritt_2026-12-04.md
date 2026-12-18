# Fortschritt am 04.12.2026

## Erledigt
- **Identifikations-Tool** neu angelegt (Python, nur Standardbibliothek): bauen, Spike-Trace,
  PC-Histogramm, Hot Blocks, Bericht. Gegenprobe mit der Auswertung vom 27.11.: für alle 19
  Programme gleich.
- **Aufgeräumt:** alter Stand in `archive/`, fremde Werkzeuge in `extern/`; nach Prüfung rund 4 GB
  Doppeltes gelöscht.
- **Handanalyse** von Block `0x1038a` (`aha-mont64`): `../handanalyse_0x1038a.md`.
- **Kandidatensuche** (`kandidaten`): Datenflussgraph, Prüfung ob Werte später gebraucht werden,
  Muster bis 12 Befehle, `li` als Konstante, wählbare Konstante `k`, Zufallstest je Block.
- **ARISE-Vergleich** (`arise`) für alle 19 Programme: `../vergleich_arise.md`.
- **Anleitung** mit allen Befehlen und Optionen: `../../ANLEITUNG.md`.
- **Graphen** (`.dot`) mit mehr Abstand; Textgraph der Handanalyse neu gezeichnet.
- **Veraltete Ergebnisse** werden bei neuem Lauf automatisch entfernt.

## Pipeline
C-Datei → RISC-V-GCC → ELF → Spike (mit `pk`) → Trace → Hot Blocks → Datenflussgraph → Kandidaten

## Ergebnisse
Annahme 1 Takt je Befehl, GCC 16.1.0 mit `-O2`, Speedup = N / (N − gesparte Befehle).
Namen von Hand vergeben.

| Name | Operanden | Funktion in C | Erwarteter Gewinn |
| --- | --- | --- | --- |
| `fsl k` | rs1, rs2, k → rd | `rd = (rs1 << k) \| (rs2 >> (32 - k));` | 1,312 bei `aha-mont64` (k ∈ {1, 31}) |
| `shadd k` | rs1, rs2, k → rd | `rd = rs1 + (rs2 << k);` | 1,148 bei `nettle-aes` (k ∈ {2, 8, 24}) |
| Sigma + Addition | rs1, rs2 → rd | drei Rotationen von rs1, XOR, `+ rs2` | 1,211 bei `nettle-sha256` (ein Befehl) |

Mit bis zu 4 neuen Befehlen: `nettle-sha256` 2,126, `crc32` 1,375, `aha-mont64` 1,322,
`nettle-aes` 1,309. Kein Kandidat: `matmult-int`, `nsichneu`.

## Erkenntnisse
- Ein ganzer Hot Block wird nicht zu einem Befehl; ersetzt werden Teilgraphen darin.
- Der neue Befehl darf nicht beliebig platziert werden (Register werden dazwischen überschrieben).
- ARISE zählt viele Treffer, die sich nicht zu einem Befehl machen lassen. Seine Gewinnzahlen
  nicht ungeprüft verwenden. Nützlich war der Vergleich trotzdem: Er fand die Lücke mit `li`.
- Die Mustersuche von isaac-toolkit läuft nicht (angepasstes LLVM und Backend fehlen).
- Ein Teil der Kandidaten existiert schon als Befehl (z. B. `sh2add`, Rotationen, SHA-Befehle).

## Geprüft und nicht geprüft
- Geprüft: 562 C-Ausdrücke mit dem Host-GCC; Blöcke vor und nach dem Ersatz mit Zufallswerten.
- Nicht geprüft: andere Compiler als GCC, Hardwareaufwand, echte Taktzahlen, VHDL.
- Das Bild der `.dot`-Graphen wurde nicht angesehen (Graphviz fehlt).

## Abweichung von der Aufgabenstellung
`CLAUDE.md` nennt isaac-toolkit und ARISE für die Mustersuche. Die Kandidaten stammen aus dem
eigenen Tool; ARISE dient als Vergleich. Mit der Betreuung abstimmen.
