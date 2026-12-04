# Kandidaten: wikisort

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 1.806.153 ausgeführte Befehle, 15 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (rs2 + (rs1 + 57)) << 1;` | Speedup 1.007 (0,66 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k2` | rs1, rs2 → rd | `rd = (rs1 + rs2) << 1;` | Speedup 1.003 (0,33 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k3` | rs1, rs2 → rd | `rd = rs1 * (rs2 + -403);` | Speedup 1.003 (0,33 % weniger Befehle) | 2 → 1 | 1 | Multiplizierer (2) |
| `k4` | rs1, rs2 → rd | `rd = rs2 + (rs1 + 57);` | Speedup 1.003 (0,33 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs2 + (rs1 + 57)) << 1;` | 12.000 | 12.000 | 1.007 |
| `k3` | `rd = rs1 * (rs2 + -403);` | 6.000 | 18.000 | 1.010 |

Gegenprobe: 1 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
