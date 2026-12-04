# ARISE-Vergleich: wikisort

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 1.806.153 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_sub` | 2 | 121.619 | 0 % | 0 | - | nie ausgeführt 60 %, über Blockgrenze 32 %, kein Datenfluss 4 %, nicht genau 1 Ergebnis 4 % |
| `addi_add` | 2 | 100.337 | 6 % | 6.000 | 1 von 1 | nie ausgeführt 75 %, über Blockgrenze 19 % |
| `mul_add` | 3 | 8.400 | 0 % | 0 | - | mehr als 2 Eingänge 100 % |
| `sub_add` | 3 | 5.104 | 0 % | 0 | - | nie ausgeführt 60 %, über Blockgrenze 32 %, mehr als 2 Eingänge 8 %, kein Datenfluss 0 % |
| `add_sub` | 3 | 4.037 | 0 % | 0 | - | nie ausgeführt 62 %, über Blockgrenze 38 % |
| `slli_add_sub` | 3 | 3.582 | 0 % | 0 | - | über Blockgrenze 73 %, nie ausgeführt 27 % |
| `slli_add` | 2 | 3.474 | 49 % | 1.653 | - | kein Datenfluss 25 %, nicht genau 1 Ergebnis 13 %, über Blockgrenze 11 %, nie ausgeführt 3 % |
| `andi_sub` | 2 | 2.366 | 51 % | 1.200 | - | über Blockgrenze 33 %, nicht genau 1 Ergebnis 16 %, nie ausgeführt 0 % |
| `srai_add` | 2 | 600 | 0 % | 0 | - | nie ausgeführt 100 % |
| `sub_slt` | 3 | 366 | 0 % | 0 | - | kein Datenfluss 50 %, nicht genau 1 Ergebnis 50 % |
| `add_or` | 3 | 228 | 0 % | 0 | - | über Blockgrenze 50 %, nie ausgeführt 50 % |
| `andi_add` | 2 | 200 | 0 % | 0 | - | nie ausgeführt 99 %, nicht genau 1 Ergebnis 1 % |
| `srai_or` | 2 | 135 | 100 % | 135 | - | - |
| `sltiu_add` | 2 | 1 | - | 0 | - | - |
| `sltu_add` | 3 | 1 | - | 0 | - | - |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `add_or`: ARISE 228, nachgezählt 224
