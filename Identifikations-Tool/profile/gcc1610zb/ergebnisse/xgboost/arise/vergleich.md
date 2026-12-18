# ARISE-Vergleich: xgboost

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 6.646.940 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `add_add` | 3 | 2.914.908 | 0 % | 0 | - | über Blockgrenze 48 %, kein Datenfluss 36 %, mehr als 2 Eingänge 16 %, nie ausgeführt 0 % |
| `slli_add` | 2 | 258 | 100 % | 256 | - | - |
| `sltiu_add` | 2 | 256 | 0 % | 0 | - | nicht genau 1 Ergebnis 100 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
