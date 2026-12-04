# ARISE-Vergleich: nettle-sha256

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 4.544.023 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_add` | 2 | 17.749 | 0 % | 0 | - | nie ausgeführt 75 %, über Blockgrenze 10 %, kein Datenfluss 10 %, nicht genau 1 Ergebnis 6 % |
| `addi_sub` | 2 | 16.390 | 3 % | 563 | - | nie ausgeführt 77 %, über Blockgrenze 12 %, kein Datenfluss 4 %, nicht genau 1 Ergebnis 3 % |
| `andi_sub` | 2 | 2.535 | 0 % | 0 | - | über Blockgrenze 67 %, nicht genau 1 Ergebnis 22 %, nie ausgeführt 11 % |
| `sub_add` | 3 | 1.975 | 0 % | 0 | - | nie ausgeführt 43 %, kein Datenfluss 29 %, mehr als 2 Eingänge 29 % |
| `andi_add` | 2 | 848 | 0 % | 0 | - | nicht genau 1 Ergebnis 67 %, nie ausgeführt 33 % |
| `sltiu_and` | 2 | 8 | 0 % | 0 | - | nicht genau 1 Ergebnis 100 % |
| `sltu_add` | 3 | 2 | - | 0 | - | - |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

Keine.
