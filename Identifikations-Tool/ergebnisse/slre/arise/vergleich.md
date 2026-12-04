# ARISE-Vergleich: slre

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.744.970 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_add` | 2 | 240.875 | 16 % | 39.312 | 2 von 2 | über Blockgrenze 62 %, nie ausgeführt 12 %, kein Datenfluss 10 %, nicht genau 1 Ergebnis 0 % |
| `add_add` | 3 | 134.918 | 0 % | 0 | - | über Blockgrenze 86 %, nie ausgeführt 12 %, kein Datenfluss 1 %, mehr als 2 Eingänge 1 % |
| `addi_sltu` | 2 | 78.054 | 11 % | 8.892 | - | über Blockgrenze 47 %, nie ausgeführt 41 % |
| `add_sub` | 3 | 76.882 | 0 % | 0 | - | über Blockgrenze 67 %, nie ausgeführt 22 %, kein Datenfluss 10 % |
| `addi_sub` | 2 | 72.674 | 0 % | 0 | - | über Blockgrenze 65 %, nie ausgeführt 26 %, kein Datenfluss 10 % |
| `addi_or` | 2 | 51.604 | 0 % | 0 | - | über Blockgrenze 92 %, kein Datenfluss 5 %, nie ausgeführt 3 % |
| `and_add` | 3 | 50.024 | 5 % | 2.574 | - | über Blockgrenze 87 %, nie ausgeführt 7 % |
| `slt_and` | 3 | 37.909 | 36 % | 13.689 | 1 von 1 | mehr als 2 Eingänge 64 % |
| `sub_add` | 3 | 25.862 | 0 % | 0 | - | kein Datenfluss 71 %, über Blockgrenze 28 %, nie ausgeführt 2 % |
| `sltiu_or` | 2 | 20.358 | 50 % | 10.179 | 1 von 1 | nicht genau 1 Ergebnis 50 % |
| `sltu_sub` | 3 | 15.974 | 93 % | 14.859 | 1 von 1 | nie ausgeführt 7 % |
| `and_and` | 3 | 14.750 | 0 % | 0 | - | über Blockgrenze 99 %, mehr als 2 Eingänge 1 % |
| `slli_add` | 2 | 11.300 | 95 % | 10.764 | 1 von 1 | nicht genau 1 Ergebnis 3 %, nie ausgeführt 2 % |
| `sltu_add` | 3 | 1.872 | 19 % | 351 | - | über Blockgrenze 81 % |
| `sltiu_and` | 2 | 821 | 100 % | 819 | - | - |
| `sltiu_sub` | 2 | 4 | 0 % | 0 | - | nie ausgeführt 100 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `addi_sltu`: ARISE 78054, nachgezählt 77818
- `addi_sub`: ARISE 72674, nachgezählt 72438
- `addi_or`: ARISE 51604, nachgezählt 51368
