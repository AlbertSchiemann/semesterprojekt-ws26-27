# Kandidaten: slre

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 2.744.970 ausgeführte Befehle, 29 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (-((rs1 - rs2) != 0)) \| 1;` | Speedup 1.017 (1,62 % weniger Befehle) | 4 → 1 | 1 | Addierer/Vergleicher (4) |
| `k2` | rs1, rs2 → rd | `rd = (rs1 + 1) + rs2;` | Speedup 1.014 (1,38 % weniger Befehle) | 2 → 1 | 2 | Addierer/Vergleicher (2) |
| `k3` | rs1 → rd | `rd = (-(rs1 != 0)) \| 1;` | Speedup 1.011 (1,08 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k4` | rs1, rs2 → rd | `rd = -((rs1 - rs2) != 0);` | Speedup 1.011 (1,08 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k5` | rs1 → rd | `rd = (-rs1) \| 1;` | Speedup 1.005 (0,54 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k6` | rs1, rs2 → rd | `rd = (rs1 - rs2) != 0;` | Speedup 1.005 (0,54 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k7` | rs1 → rd | `rd = -(rs1 != 0);` | Speedup 1.005 (0,54 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k8` | rs1, rs2 → rd | `rd = ((int32_t)rs1 > 0) & rs2;` | Speedup 1.005 (0,50 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k9` | rs1 → rd | `rd = (~rs1) >> 31;` | Speedup 1.005 (0,50 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |
| `k10` | rs1, rs2 → rd | `rd = (rs2 - rs1) + -1;` | Speedup 1.002 (0,25 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (-((rs1 - rs2) != 0)) \| 1;` | 44.577 | 44.577 | 1.017 |
| `k2` | `rd = (rs1 + 1) + rs2;` | 37.791 | 82.368 | 1.031 |
| `k8` | `rd = ((int32_t)rs1 > 0) & rs2;` | 13.689 | 96.057 | 1.036 |
| `k9` | `rd = (~rs1) >> 31;` | 13.689 | 109.746 | 1.042 |

Gegenprobe: 4 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
