# ARISE-Vergleich: tarfind

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 1.110.370 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_add` | 2 | 133.269 | 27 % | 36.190 | 1 von 1 | über Blockgrenze 58 %, nie ausgeführt 14 %, nicht genau 1 Ergebnis 1 % |
| `sub_mul` | 3 | 36.190 | 0 % | 0 | - | mehr als 2 Eingänge 100 % |
| `sub_add` | 3 | 2.328 | 0 % | 0 | - | über Blockgrenze 62 %, kein Datenfluss 36 %, mehr als 2 Eingänge 2 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
