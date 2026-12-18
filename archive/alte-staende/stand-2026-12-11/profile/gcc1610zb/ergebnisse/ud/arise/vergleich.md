# ARISE-Vergleich: ud

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.549.806 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `mul_sub` | 3 | 151.810 | 0 % | 0 | - | mehr als 2 Eingänge 100 % |
| `sh2add_sh2add` | 3 | 14.291 | 12 % | 1.786 | 1 von 1 | kein Datenfluss 50 %, über Blockgrenze 25 %, mehr als 2 Eingänge 12 % |
| `slli_add` | 2 | 12.504 | 14 % | 1.786 | 1 von 1 | nicht genau 1 Ergebnis 86 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
