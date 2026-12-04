# ARISE-Vergleich: huffbench

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.316.117 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `slli_add` | 2 | 141.481 | 37 % | 52.308 | 5 von 5 | über Blockgrenze 38 %, nicht genau 1 Ergebnis 22 %, kein Datenfluss 3 %, nie ausgeführt 1 % |
| `addi_sll` | 2 | 62.330 | 11 % | 6.384 | - | über Blockgrenze 89 % |
| `sub_add` | 3 | 2.966 | 0 % | 0 | - | über Blockgrenze 85 %, kein Datenfluss 13 %, nie ausgeführt 1 %, mehr als 2 Eingänge 0 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `addi_sll`: ARISE 62330, nachgezählt 58572
