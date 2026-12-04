# Kandidaten: tarfind

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 1.110.370 ausgeführte Befehle, 8 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (rs2 + (rs1 + 57)) << 1;` | Speedup 1.070 (6,52 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k2` | rs1, rs2 → rd | `rd = (rs1 + rs2) << 1;` | Speedup 1.034 (3,26 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k3` | rs1, rs2 → rd | `rd = (rs1 - rs2) + 65;` | Speedup 1.034 (3,26 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k4` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 3);` | Speedup 1.034 (3,26 % weniger Befehle) | 2 → 1 | 1 | Multiplizierer (2) |
| `k5` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)rs2 >> 3) - rs1;` | Speedup 1.034 (3,26 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k6` | rs1, rs2 → rd | `rd = rs1 * (rs2 + -403);` | Speedup 1.034 (3,26 % weniger Befehle) | 2 → 1 | 1 | Multiplizierer (2) |
| `k7` | rs1, rs2 → rd | `rd = rs2 + (rs1 + 57);` | Speedup 1.034 (3,26 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs2 + (rs1 + 57)) << 1;` | 72.380 | 72.380 | 1.070 |
| `k3` | `rd = (rs1 - rs2) + 65;` | 36.190 | 108.570 | 1.108 |
| `k4` | `rd = (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 3);` | 36.190 | 144.760 | 1.150 |
| `k6` | `rd = rs1 * (rs2 + -403);` | 36.190 | 180.950 | 1.195 |

Gegenprobe: 2 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
