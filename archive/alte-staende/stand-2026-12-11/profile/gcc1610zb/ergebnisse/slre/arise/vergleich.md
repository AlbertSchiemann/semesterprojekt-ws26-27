# ARISE-Vergleich: slre

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.735.390 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_add` | 2 | 239.237 | 16 % | 39.312 | 2 von 2 | über Blockgrenze 62 %, nie ausgeführt 12 %, kein Datenfluss 9 %, nicht genau 1 Ergebnis 0 % |
| `add_add` | 3 | 139.303 | 0 % | 0 | - | über Blockgrenze 81 %, nie ausgeführt 17 %, kein Datenfluss 1 %, mehr als 2 Eingänge 1 % |
| `addi_sub` | 2 | 93.612 | 0 % | 0 | - | über Blockgrenze 49 %, nie ausgeführt 44 %, kein Datenfluss 8 % |
| `add_sub` | 3 | 88.755 | 0 % | 0 | - | über Blockgrenze 59 %, nie ausgeführt 32 %, kein Datenfluss 9 %, mehr als 2 Eingänge 0 % |
| `addi_slt` | 2 | 86.651 | 0 % | 0 | - | über Blockgrenze 91 %, nicht genau 1 Ergebnis 8 %, nie ausgeführt 1 %, kein Datenfluss 0 % |
| `addi_sltu` | 2 | 77.704 | 11 % | 8.892 | - | über Blockgrenze 47 %, nie ausgeführt 41 % |
| `and_add` | 3 | 48.618 | 2 % | 1.170 | - | über Blockgrenze 90 %, nie ausgeführt 8 % |
| `slt_and` | 3 | 37.909 | 36 % | 13.689 | 1 von 1 | mehr als 2 Eingänge 64 % |
| `add_sh3add` | 3 | 27.153 | 0 % | 0 | - | über Blockgrenze 80 %, nie ausgeführt 20 % |
| `sub_add` | 3 | 26.096 | 0 % | 0 | - | kein Datenfluss 70 %, über Blockgrenze 28 %, nie ausgeführt 2 % |
| `sub_sltu` | 3 | 22.700 | 65 % | 14.859 | 1 von 1 | über Blockgrenze 34 %, nie ausgeführt 0 % |
| `sltiu_or` | 2 | 20.358 | 50 % | 10.179 | 1 von 1 | nicht genau 1 Ergebnis 50 % |
| `and_and` | 3 | 14.750 | 0 % | 0 | - | über Blockgrenze 99 %, mehr als 2 Eingänge 1 % |
| `addi_add_sh3add` | 3 | 12.250 | 0 % | 0 | - | über Blockgrenze 57 %, nie ausgeführt 43 % |
| `slli_add` | 2 | 8.488 | 94 % | 7.956 | 1 von 1 | nicht genau 1 Ergebnis 4 %, nie ausgeführt 2 % |
| `or_sub` | 3 | 3.219 | 0 % | 0 | - | über Blockgrenze 87 %, nie ausgeführt 13 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `addi_sub`: ARISE 93612, nachgezählt 93492
- `addi_slt`: ARISE 86651, nachgezählt 85127
- `addi_sltu`: ARISE 77704, nachgezählt 77586
- `addi_add_sh3add`: ARISE 12250, nachgezählt 12014
