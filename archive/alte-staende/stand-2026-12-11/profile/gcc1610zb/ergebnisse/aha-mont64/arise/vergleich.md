# ARISE-Vergleich: aha-mont64

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 4.625.135 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `or_or` | 3 | 410.094 | 0 % | 0 | - | kein Datenfluss 89 %, über Blockgrenze 11 %, mehr als 2 Eingänge 0 %, nie ausgeführt 0 % |
| `addi_sltu_add` | 3 | 227.360 | 0 % | 0 | - | über Blockgrenze 63 %, nicht genau 1 Ergebnis 37 % |
| `slli_or` | 2 | 181.634 | 100 % | 181.632 | 6 von 6 | - |
| `add_add` | 3 | 177.151 | 0 % | 0 | - | kein Datenfluss 38 %, über Blockgrenze 37 %, mehr als 2 Eingänge 25 %, nie ausgeführt 0 % |
| `sltu_add` | 3 | 155.154 | 0 % | 0 | - | mehr als 2 Eingänge 56 %, kein Datenfluss 44 % |
| `sub_sltu` | 3 | 137.170 | 0 % | 0 | - | über Blockgrenze 69 %, kein Datenfluss 30 %, nicht genau 1 Ergebnis 1 % |
| `add_sltu` | 3 | 90.357 | 0 % | 0 | - | über Blockgrenze 72 %, nicht genau 1 Ergebnis 18 %, kein Datenfluss 10 % |
| `sub_mul` | 3 | 41.625 | 0 % | 0 | - | über Blockgrenze 100 % |
| `sub_and` | 3 | 25.778 | 11 % | 2.838 | - | über Blockgrenze 83 %, kein Datenfluss 6 % |
| `mul_add` | 3 | 20.353 | 0 % | 0 | - | kein Datenfluss 65 %, mehr als 2 Eingänge 35 % |
| `sltu_or` | 3 | 4 | 50 % | 2 | - | nicht genau 1 Ergebnis 50 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
