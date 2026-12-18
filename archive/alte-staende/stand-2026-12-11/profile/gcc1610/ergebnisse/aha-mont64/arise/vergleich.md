# ARISE-Vergleich: aha-mont64

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 4.989.818 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `srli_add` | 2 | 614.190 | 67 % | 411.037 | 14 von 14 | kein Datenfluss 30 %, über Blockgrenze 4 % |
| `slli_add` | 2 | 532.127 | 72 % | 380.765 | 13 von 13 | kein Datenfluss 23 %, nicht umsortierbar 6 % |
| `add_add` | 3 | 511.089 | 0 % | 0 | - | kein Datenfluss 49 %, über Blockgrenze 43 %, mehr als 2 Eingänge 9 %, nie ausgeführt 0 % |
| `or_or` | 3 | 410.094 | 0 % | 0 | - | kein Datenfluss 89 %, über Blockgrenze 11 %, mehr als 2 Eingänge 0 %, nie ausgeführt 0 % |
| `addi_sltu_add` | 3 | 227.360 | 0 % | 0 | - | über Blockgrenze 63 %, nicht genau 1 Ergebnis 37 % |
| `add_sltu` | 3 | 213.810 | 0 % | 0 | - | über Blockgrenze 88 %, nicht genau 1 Ergebnis 8 %, kein Datenfluss 4 % |
| `sltu_add` | 3 | 155.154 | 0 % | 0 | - | mehr als 2 Eingänge 55 %, kein Datenfluss 45 % |
| `sub_sub` | 3 | 110.209 | 0 % | 0 | - | mehr als 2 Eingänge 75 %, über Blockgrenze 25 % |
| `mul_add` | 3 | 20.353 | 0 % | 0 | - | kein Datenfluss 65 %, mehr als 2 Eingänge 35 % |
| `srai_and` | 2 | 2.838 | 100 % | 2.838 | - | - |
| `sltu_or` | 3 | 4 | 50 % | 2 | - | nicht genau 1 Ergebnis 50 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
