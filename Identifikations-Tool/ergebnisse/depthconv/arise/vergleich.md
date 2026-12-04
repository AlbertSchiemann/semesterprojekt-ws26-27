# ARISE-Vergleich: depthconv

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 3.618.544 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `add_add` | 3 | 236.164 | 0 % | 0 | - | über Blockgrenze 56 %, kein Datenfluss 22 %, mehr als 2 Eingänge 22 %, nie ausgeführt 0 % |
| `slli_add` | 2 | 2 | - | 0 | - | - |
| `sub_sll` | 3 | 1 | - | 0 | - | - |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
