# ARISE-Vergleich: picojpeg

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 3.372.528 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_add` | 2 | 291.915 | 0 % | 1.008 | - | kein Datenfluss 52 %, über Blockgrenze 33 %, nie ausgeführt 15 %, nicht genau 1 Ergebnis 0 % |
| `addi_mul` | 2 | 242.871 | 0 % | 0 | - | über Blockgrenze 68 %, kein Datenfluss 18 %, nie ausgeführt 14 % |
| `addi_sub` | 2 | 225.626 | 1 % | 1.632 | - | über Blockgrenze 72 %, kein Datenfluss 20 %, nie ausgeführt 7 %, nicht genau 1 Ergebnis 0 % |
| `add_add` | 3 | 98.238 | 0 % | 0 | - | mehr als 2 Eingänge 55 %, kein Datenfluss 37 %, über Blockgrenze 6 %, nie ausgeführt 1 % |
| `slli_add` | 2 | 96.629 | 74 % | 71.322 | 2 von 2 | kein Datenfluss 24 %, nicht genau 1 Ergebnis 3 % |
| `or_or` | 3 | 80.987 | 0 % | 0 | - | mehr als 2 Eingänge 100 %, über Blockgrenze 0 % |
| `addi_sltu` | 2 | 78.265 | 0 % | 6 | - | über Blockgrenze 73 %, nie ausgeführt 27 %, kein Datenfluss 0 % |
| `srai_add` | 2 | 76.559 | 1 % | 672 | 1 von 1 | über Blockgrenze 48 %, kein Datenfluss 26 %, nie ausgeführt 17 %, nicht genau 1 Ergebnis 8 % |
| `sub_add` | 3 | 75.392 | 0 % | 0 | - | mehr als 2 Eingänge 65 %, kein Datenfluss 35 %, über Blockgrenze 0 %, nie ausgeführt 0 % |
| `srli_add` | 2 | 70.152 | 61 % | 43.008 | 2 von 2 | über Blockgrenze 21 %, nie ausgeführt 18 %, kein Datenfluss 0 % |
| `srli_sub` | 2 | 64.222 | 67 % | 43.008 | 2 von 2 | nie ausgeführt 17 %, über Blockgrenze 12 %, kein Datenfluss 4 % |
| `srai_sub` | 2 | 45.115 | 7 % | 3.168 | 2 von 2 | kein Datenfluss 50 %, über Blockgrenze 35 %, nicht genau 1 Ergebnis 7 %, nie ausgeführt 1 % |
| `addi_sra_mul` | 3 | 40.282 | 0 % | 0 | - | über Blockgrenze 100 %, mehr als 2 Eingänge 0 % |
| `addi_sra` | 2 | 37.183 | 0 % | 24 | - | über Blockgrenze 90 %, nie ausgeführt 10 %, kein Datenfluss 0 % |
| `sltiu_and` | 2 | 12.462 | 27 % | 3.420 | - | nicht genau 1 Ergebnis 73 % |
| `sltu_and` | 3 | 9.036 | 100 % | 9.036 | 1 von 1 | - |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `addi_sra_mul`: ARISE 40282, nachgezählt 40216
