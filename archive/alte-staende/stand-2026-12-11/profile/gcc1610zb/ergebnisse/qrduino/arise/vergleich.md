# ARISE-Vergleich: qrduino

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 3.172.149 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `add_add` | 3 | 341.928 | 0 % | 0 | - | über Blockgrenze 48 %, mehr als 2 Eingänge 33 %, kein Datenfluss 18 %, nie ausgeführt 2 % |
| `add_bext` | 3 | 302.037 | 0 % | 0 | - | kein Datenfluss 50 %, über Blockgrenze 49 %, nie ausgeführt 1 % |
| `addi_add` | 2 | 166.975 | 1 % | 2.496 | - | kein Datenfluss 64 %, über Blockgrenze 30 %, nie ausgeführt 4 % |
| `add_sub` | 3 | 134.880 | 0 % | 0 | - | über Blockgrenze 66 %, kein Datenfluss 21 %, nie ausgeführt 13 % |
| `add_mul` | 3 | 128.978 | 0 % | 0 | - | über Blockgrenze 95 %, nie ausgeführt 4 %, kein Datenfluss 1 %, mehr als 2 Eingänge 0 % |
| `srli_add` | 2 | 123.060 | 55 % | 67.728 | 3 von 3 | kein Datenfluss 26 %, über Blockgrenze 12 %, nicht genau 1 Ergebnis 7 %, nie ausgeführt 0 % |
| `mul_add` | 3 | 100.252 | 20 % | 19.722 | 1 von 1 | mehr als 2 Eingänge 43 %, kein Datenfluss 30 %, über Blockgrenze 7 % |
| `addi_sub` | 2 | 96.021 | 0 % | 108 | - | über Blockgrenze 82 %, nie ausgeführt 18 %, kein Datenfluss 0 %, nicht genau 1 Ergebnis 0 % |
| `li_mul` | 1 | 87.414 | 0 % | 0 | - | über Blockgrenze 100 %, nie ausgeführt 0 %, kein Datenfluss 0 % |
| `addi_mul` | 2 | 78.476 | 1 % | 846 | - | über Blockgrenze 91 %, nie ausgeführt 7 %, kein Datenfluss 1 %, nicht genau 1 Ergebnis 0 % |
| `andi_add` | 2 | 54.770 | 11 % | 6.090 | - | kein Datenfluss 55 %, über Blockgrenze 34 %, nie ausgeführt 0 %, nicht genau 1 Ergebnis 0 % |
| `add_andn` | 3 | 45.043 | 0 % | 0 | - | über Blockgrenze 43 %, kein Datenfluss 36 %, nie ausgeführt 13 %, mehr als 2 Eingänge 7 % |
| `addi_sh2add` | 2 | 41.386 | 0 % | 0 | - | über Blockgrenze 97 %, nie ausgeführt 3 % |
| `srli_add_andn` | 3 | 39.446 | 0 % | 0 | - | kein Datenfluss 83 %, mehr als 2 Eingänge 17 % |
| `sub_add` | 3 | 28.076 | 0 % | 0 | - | kein Datenfluss 99 %, über Blockgrenze 1 %, nie ausgeführt 0 %, mehr als 2 Eingänge 0 % |
| `andn_bext` | 3 | 25.614 | 0 % | 0 | - | mehr als 2 Eingänge 72 %, über Blockgrenze 28 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
