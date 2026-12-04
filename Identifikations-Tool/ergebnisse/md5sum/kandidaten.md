# Kandidaten: md5sum

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 2.704.043 ausgeführte Befehle, 9 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (rs1 << 2) + rs2;` | Speedup 1.026 (2,54 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k2` | rs1, rs2 → rd | `rd = (~rs2) \| rs1;` | Speedup 1.006 (0,63 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs1 << 2) + rs2;` | 68.608 | 68.608 | 1.026 |
| `k2` | `rd = (~rs2) \| rs1;` | 17.152 | 85.760 | 1.033 |

Gegenprobe: 2 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
