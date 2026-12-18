# ARISE-Vergleich: wikisort

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 1.797.251 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_sub` | 2 | 135.962 | 0 % | 0 | - | nie ausgeführt 64 %, über Blockgrenze 29 %, kein Datenfluss 4 %, nicht genau 1 Ergebnis 3 % |
| `addi_add` | 2 | 104.832 | 0 % | 0 | - | nie ausgeführt 76 %, über Blockgrenze 18 %, nicht genau 1 Ergebnis 6 % |
| `addi_sh3add` | 2 | 74.932 | 0 % | 0 | - | nie ausgeführt 99 %, über Blockgrenze 1 % |
| `addi_sh1add` | 2 | 21.645 | - | 0 | - | - |
| `mul_add` | 3 | 8.400 | 0 % | 0 | - | mehr als 2 Eingänge 100 % |
| `sub_add` | 3 | 4.440 | 0 % | 0 | - | nie ausgeführt 64 %, über Blockgrenze 27 %, mehr als 2 Eingänge 9 %, kein Datenfluss 0 % |
| `andi_sub` | 2 | 2.366 | 51 % | 1.200 | - | über Blockgrenze 33 %, nicht genau 1 Ergebnis 16 %, nie ausgeführt 0 % |
| `sh3add_sub` | 3 | 1.962 | 0 % | 0 | - | über Blockgrenze 75 %, nie ausgeführt 25 % |
| `add_sub` | 3 | 1.943 | 0 % | 0 | - | nie ausgeführt 98 %, über Blockgrenze 2 % |
| `add_sh3add` | 3 | 1.006 | 0 % | 0 | - | nie ausgeführt 54 %, mehr als 2 Eingänge 46 % |
| `sub_sh3add` | 3 | 941 | 0 % | 0 | - | nie ausgeführt 54 %, über Blockgrenze 46 % |
| `srai_add_sh3add` | 3 | 802 | 0 % | 0 | - | nie ausgeführt 100 % |
| `slli_add` | 2 | 524 | 0 % | 0 | - | über Blockgrenze 82 %, nie ausgeführt 18 % |
| `sub_slt` | 3 | 366 | 0 % | 0 | - | kein Datenfluss 50 %, nicht genau 1 Ergebnis 50 % |
| `slli_sub` | 2 | 360 | 0 % | 0 | - | nie ausgeführt 100 % |
| `rem_add` | 3 | 230 | 0 % | 0 | - | über Blockgrenze 100 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `addi_sh3add`: ARISE 74932, nachgezählt 53296
- `addi_sh1add`: ARISE 21645, nachgezählt 8
- `add_sh3add`: ARISE 1006, nachgezählt 1002
