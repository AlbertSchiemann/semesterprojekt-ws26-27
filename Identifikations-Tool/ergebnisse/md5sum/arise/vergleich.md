# ARISE-Vergleich: md5sum

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.704.043 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `add_add` | 3 | 346.969 | 0 % | 0 | - | mehr als 2 Eingänge 59 %, kein Datenfluss 21 %, über Blockgrenze 20 %, nie ausgeführt 0 % |
| `xor_and` | 3 | 68.608 | 0 % | 0 | - | mehr als 2 Eingänge 100 % |
| `xori_or_xor` | 3 | 34.304 | 0 % | 0 | - | mehr als 2 Eingänge 100 % |
| `xor_xor` | 3 | 25.733 | 0 % | 0 | - | über Blockgrenze 100 %, mehr als 2 Eingänge 0 % |
| `andi_add` | 2 | 18.528 | 0 % | 0 | - | über Blockgrenze 99 %, kein Datenfluss 1 %, nicht genau 1 Ergebnis 0 %, nie ausgeführt 0 % |
| `sub_add` | 3 | 1.111 | 0 % | 0 | - | nie ausgeführt 88 %, kein Datenfluss 6 %, mehr als 2 Eingänge 6 % |
| `andi_sub` | 2 | 370 | 0 % | 0 | - | über Blockgrenze 55 %, nie ausgeführt 27 %, nicht genau 1 Ergebnis 18 % |
| `li_mul` | 1 | 36 | 0 % | 0 | - | nie ausgeführt 100 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `li_mul`: ARISE 36, nachgezählt 34
