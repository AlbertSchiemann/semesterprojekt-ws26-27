# Kandidaten: edn

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 3.266.961 ausgeführte Befehle, 10 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)((rs2 << 1) + rs2) >> 15) + rs1;` | Speedup 1.011 (1,13 % weniger Befehle) | 4 → 1 | 1 | Addierer/Vergleicher (4) |
| `k2` | rs1 → rd | `rd = (uint32_t)((int32_t)((rs1 << 1) + rs1) >> 15);` | Speedup 1.008 (0,75 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k3` | rs1, rs2, k → rd | `rd = rs1 + (uint32_t)((int32_t)rs2 >> k);` mit k ∈ {15, 16} | Speedup 1.008 (0,75 % weniger Befehle) | 2 → 1 | 3 | Addierer/Vergleicher + Shifter mit wählbarem k (2) |
| `k4` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)(rs1 + rs2) >> 15);` | Speedup 1.006 (0,63 % weniger Befehle) | 2 → 1 | 3 | Addierer/Vergleicher (2) |
| `k5` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)((rs1 + rs2) << 16) >> 16);` | Speedup 1.006 (0,56 % weniger Befehle) | 3 → 1 | 7 | Addierer/Vergleicher (3) |
| `k6` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)(rs1 << 16) >> 16) * rs2;` | Speedup 1.004 (0,40 % weniger Befehle) | 3 → 1 | 5 | Multiplizierer (3) |
| `k7` | rs1 → rd | `rd = (rs1 << 1) + rs1;` | Speedup 1.004 (0,38 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k8` | rs1 → rd | `rd = (uint32_t)((int32_t)(rs1 << 16) >> 16);` | Speedup 1.004 (0,36 % weniger Befehle) | 2 → 1 | 9 | nur Logik/Verdrahtung (2) |
| `k9` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)(uint32_t)((int32_t)(rs1 << 16) >> 16) >> (rs2 & 31));` | Speedup 1.003 (0,32 % weniger Befehle) | 3 → 1 | 4 | variabler Shifter (3) |
| `k10` | rs1, rs2 → rd | `rd = (rs1 + rs2) << 16;` | Speedup 1.003 (0,28 % weniger Befehle) | 2 → 1 | 7 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (uint32_t)((int32_t)((rs2 << 1) + rs2) >> 15) + rs1;` | 36.900 | 36.900 | 1.011 |
| `k5` | `rd = (uint32_t)((int32_t)((rs1 + rs2) << 16) >> 16);` | 18.368 | 55.268 | 1.017 |
| `k3` | `rd = rs1 + (uint32_t)((int32_t)rs2 >> k);` mit k ∈ {15, 16} | 12.218 | 67.486 | 1.021 |
| `k6` | `rd = (uint32_t)((int32_t)(rs1 << 16) >> 16) * rs2;` | 5.248 | 72.734 | 1.023 |

Gegenprobe: 4 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
