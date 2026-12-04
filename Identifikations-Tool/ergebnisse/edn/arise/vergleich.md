# ARISE-Vergleich: edn

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 3.266.961 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `mul_add` | 3 | 524.144 | 0 % | 0 | - | mehr als 2 Eingänge 58 %, kein Datenfluss 42 % |
| `add_add` | 3 | 258.222 | 0 % | 0 | - | kein Datenfluss 94 %, über Blockgrenze 3 %, mehr als 2 Eingänge 3 %, nie ausgeführt 0 % |
| `add_sra` | 3 | 21.815 | 0 % | 0 | - | kein Datenfluss 48 %, über Blockgrenze 46 %, mehr als 2 Eingänge 6 % |
| `slli_add` | 2 | 13.614 | 90 % | 12.300 | 1 von 1 | kein Datenfluss 10 % |
| `srai_sra` | 2 | 11.808 | 44 % | 5.248 | 4 von 4 | kein Datenfluss 56 % |
| `sra_add` | 3 | 8.610 | 0 % | 0 | - | kein Datenfluss 76 %, mehr als 2 Eingänge 15 %, über Blockgrenze 9 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
