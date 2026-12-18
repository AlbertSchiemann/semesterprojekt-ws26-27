# ARISE-Vergleich: statemate

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 1.826.381 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `or_add` | 3 | 1.668 | 0 % | 0 | - | nie ausgeführt 100 % |
| `or_or` | 3 | 12 | 0 % | 0 | - | mehr als 2 Eingänge 84 %, über Blockgrenze 11 %, nie ausgeführt 5 % |
| `sltu_and` | 3 | 1 | - | 0 | - | - |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
