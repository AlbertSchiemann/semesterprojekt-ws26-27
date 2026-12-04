# ARISE-Vergleich: qrduino

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 3.334.953 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `add_add` | 3 | 339.204 | 0 % | 0 | - | über Blockgrenze 48 %, mehr als 2 Eingänge 33 %, kein Datenfluss 18 %, nie ausgeführt 0 % |
| `add_sra` | 3 | 311.352 | 0 % | 0 | - | über Blockgrenze 50 %, kein Datenfluss 49 %, nie ausgeführt 1 % |
| `andi_sra` | 2 | 199.883 | 14 % | 28.212 | 1 von 1 | nicht genau 1 Ergebnis 44 %, über Blockgrenze 42 %, kein Datenfluss 0 %, nie ausgeführt 0 % |
| `andi_add` | 2 | 170.616 | 4 % | 6.090 | - | kein Datenfluss 51 %, über Blockgrenze 45 %, nie ausgeführt 0 %, nicht genau 1 Ergebnis 0 % |
| `addi_add` | 2 | 153.773 | 2 % | 2.496 | - | kein Datenfluss 59 %, über Blockgrenze 35 %, nie ausgeführt 4 % |
| `add_mul` | 3 | 150.272 | 0 % | 0 | - | über Blockgrenze 98 %, nie ausgeführt 1 %, kein Datenfluss 1 %, mehr als 2 Eingänge 0 % |
| `add_sub` | 3 | 124.603 | 0 % | 0 | - | über Blockgrenze 67 %, kein Datenfluss 22 %, nie ausgeführt 11 % |
| `srli_add` | 2 | 123.060 | 55 % | 67.728 | 3 von 3 | kein Datenfluss 26 %, über Blockgrenze 12 %, nicht genau 1 Ergebnis 7 %, nie ausgeführt 0 % |
| `mul_add` | 3 | 100.822 | 20 % | 19.722 | 1 von 1 | mehr als 2 Eingänge 43 %, kein Datenfluss 30 %, über Blockgrenze 8 % |
| `li_mul` | 1 | 86.328 | 0 % | 0 | - | über Blockgrenze 100 %, nie ausgeführt 0 %, nicht genau 1 Ergebnis 0 %, kein Datenfluss 0 % |
| `addi_sub` | 2 | 73.130 | 0 % | 108 | - | über Blockgrenze 76 %, nie ausgeführt 24 %, kein Datenfluss 0 %, nicht genau 1 Ergebnis 0 % |
| `addi_mul` | 2 | 68.339 | 1 % | 846 | - | über Blockgrenze 90 %, nie ausgeführt 8 %, kein Datenfluss 1 %, nicht genau 1 Ergebnis 0 % |
| `slli_add_add` | 3 | 33.042 | 0 % | 0 | - | über Blockgrenze 100 %, mehr als 2 Eingänge 0 %, kein Datenfluss 0 % |
| `ori_add` | 2 | 30.006 | 0 % | 0 | - | nicht genau 1 Ergebnis 100 %, nie ausgeführt 0 % |
| `sub_add` | 3 | 28.076 | 0 % | 0 | - | kein Datenfluss 99 %, über Blockgrenze 1 %, nie ausgeführt 0 %, mehr als 2 Eingänge 0 % |
| `and_add` | 3 | 15.183 | 0 % | 36 | - | über Blockgrenze 75 %, mehr als 2 Eingänge 25 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
