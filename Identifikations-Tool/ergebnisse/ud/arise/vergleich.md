# ARISE-Vergleich: ud

Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.

Grundlage: 2.594.456 ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. Gewinne verschiedener Muster nicht addieren.

| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig | gültiger Gewinn (ohne Überlappung) | gültige Stellen in Hot Blocks auch bei uns | ungültig weil |
| --- | --- | --- | --- | --- | --- | --- |
| `addi_sub` | 2 | 676.010 | 0 % | 0 | - | kein Datenfluss 48 %, über Blockgrenze 36 %, nie ausgeführt 17 % |
| `addi_mul` | 2 | 637.608 | 0 % | 1.786 | 1 von 1 | kein Datenfluss 49 %, über Blockgrenze 28 %, nie ausgeführt 23 % |
| `addi_add` | 2 | 399.210 | 0 % | 1.786 | 1 von 1 | über Blockgrenze 47 %, nie ausgeführt 35 %, kein Datenfluss 17 %, nicht genau 1 Ergebnis 1 % |
| `mul_sub` | 3 | 151.810 | 0 % | 0 | - | mehr als 2 Eingänge 100 % |
| `slli_add` | 2 | 14.291 | 12 % | 1.786 | 1 von 1 | nicht genau 1 Ergebnis 88 % |

## Gültig bei ARISE, fehlt bei uns

Nichts.

## Abweichungen beim Nachzählen

- `addi_mul`: ARISE 637608, nachgezählt 623318
