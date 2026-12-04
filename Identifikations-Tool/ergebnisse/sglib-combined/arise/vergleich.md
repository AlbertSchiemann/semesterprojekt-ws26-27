# ARISE-Vergleich: sglib-combined

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.670.325 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `slli_add` | 2 | 118.426 | 62 % | 73.608 | 9 von 9 | nicht genau 1 Ergebnis 16 %, kein Datenfluss 16 %, über Blockgrenze 5 % |
| `addi_sub` | 2 | 72.068 | 0 % | 0 | - | über Blockgrenze 44 %, kein Datenfluss 29 %, nie ausgeführt 26 %, nicht genau 1 Ergebnis 1 % |
| `addi_slt` | 2 | 49.235 | 0 % | 0 | - | über Blockgrenze 58 %, nicht genau 1 Ergebnis 42 % |
| `sltu_and` | 3 | 27.520 | 25 % | 7.008 | 1 von 1 | nicht genau 1 Ergebnis 45 %, mehr als 2 Eingänge 30 % |
| `add_sltu` | 3 | 20.247 | 0 % | 0 | - | über Blockgrenze 100 %, mehr als 2 Eingänge 0 % |
| `sub_sub` | 3 | 14.114 | 0 % | 0 | - | über Blockgrenze 98 %, nie ausgeführt 2 % |
| `sub_mul` | 3 | 9.601 | 0 % | 0 | - | mehr als 2 Eingänge 67 %, über Blockgrenze 33 % |
| `srai_add` | 2 | 9.568 | 0 % | 0 | - | nicht genau 1 Ergebnis 100 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `addi_slt`: ARISE 49235, nachgezählt 46448
- `add_sltu`: ARISE 20247, nachgezählt 20180
