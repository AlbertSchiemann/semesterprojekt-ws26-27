# ARISE-Vergleich: huffbench

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.228.913 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_bset` | 2 | 52.532 | 12 % | 6.384 | - | über Blockgrenze 88 % |
| `sub_sh2add` | 3 | 4.189 | 0 % | 0 | - | nicht genau 1 Ergebnis 60 %, über Blockgrenze 40 % |
| `sh3add_sh3add` | 3 | 168 | 0 % | 0 | - | mehr als 2 Eingänge 57 %, über Blockgrenze 36 %, kein Datenfluss 7 % |
| `sub_add` | 3 | 80 | 0 % | 0 | - | nie ausgeführt 53 %, kein Datenfluss 31 %, mehr als 2 Eingänge 15 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
