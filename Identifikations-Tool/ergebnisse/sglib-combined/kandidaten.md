# Kandidaten: sglib-combined

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 2.670.325 ausgeführte Befehle, 30 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (rs1 << 2) + rs2;` | Speedup 1.026 (2,50 % weniger Befehle) | 2 → 1 | 9 | Addierer/Vergleicher (2) |
| `k2` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31);` | Speedup 1.007 (0,72 % weniger Befehle) | 4 → 1 | 2 | Multiplizierer (3) |
| `k3` | rs1, rs2 → rd | `rd = (rs1 - (((((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4) << 2) + ((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4)) << 2)) << 2;` | Speedup 1.007 (0,72 % weniger Befehle) | 7 → 1 | 1 | Multiplizierer (7) |
| `k4` | rs1, rs2 → rd | `rd = (rs1 - ((((rs2 >> 4) << 2) + (rs2 >> 4)) << 2)) << 2;` | Speedup 1.006 (0,60 % weniger Befehle) | 6 → 1 | 1 | Addierer/Vergleicher (6) |
| `k5` | rs1, rs2 → rd | `rd = rs1 - (((((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4) << 2) + ((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4)) << 2);` | Speedup 1.006 (0,60 % weniger Befehle) | 6 → 1 | 1 | Multiplizierer (6) |
| `k6` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)rs1 >> 4) - (uint32_t)((int32_t)rs2 >> 31);` | Speedup 1.005 (0,48 % weniger Befehle) | 3 → 1 | 2 | Addierer/Vergleicher (2) |
| `k7` | rs1, rs2 → rd | `rd = ((((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4) << 2) + ((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4)) << 2;` | Speedup 1.005 (0,48 % weniger Befehle) | 5 → 1 | 1 | Multiplizierer (5) |
| `k8` | rs1, rs2 → rd | `rd = (rs2 - (((rs1 << 2) + rs1) << 2)) << 2;` | Speedup 1.005 (0,48 % weniger Befehle) | 5 → 1 | 1 | Addierer/Vergleicher (5) |
| `k9` | rs1, rs2 → rd | `rd = rs1 - ((((rs2 >> 4) << 2) + (rs2 >> 4)) << 2);` | Speedup 1.005 (0,48 % weniger Befehle) | 5 → 1 | 1 | Addierer/Vergleicher (5) |
| `k10` | rs1 → rd | `rd = (((rs1 >> 4) << 2) + (rs1 >> 4)) << 2;` | Speedup 1.004 (0,36 % weniger Befehle) | 4 → 1 | 1 | Addierer/Vergleicher (4) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs1 << 2) + rs2;` | 66.720 | 66.720 | 1.026 |
| `k2` | `rd = (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31);` | 19.200 | 85.920 | 1.033 |
| `k5` | `rd = rs1 - (((((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4) << 2) + ((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4)) << 2);` | 16.000 | 101.920 | 1.040 |
| `k13` | `rd = (uint32_t)((int32_t)(rs1 << 16) >> 16);` | 9.568 | 111.488 | 1.044 |

Gegenprobe: 9 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
