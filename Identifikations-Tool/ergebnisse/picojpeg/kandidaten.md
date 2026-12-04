# Kandidaten: picojpeg

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 3.372.528 ausgeführte Befehle, 24 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = ((rs1 + rs2) << 16) >> 16;` | Speedup 1.054 (5,10 % weniger Befehle) | 3 → 1 | 4 | Addierer/Vergleicher (3) |
| `k2` | rs1, rs2 → rd | `rd = (rs1 + rs2) << 16;` | Speedup 1.030 (2,87 % weniger Befehle) | 2 → 1 | 9 | Addierer/Vergleicher (2) |
| `k3` | rs1 → rd | `rd = (rs1 << 16) >> 16;` | Speedup 1.029 (2,79 % weniger Befehle) | 2 → 1 | 6 | nur Logik/Verdrahtung (2) |
| `k4` | rs1, rs2 → rd | `rd = (rs1 * rs2) >> 8;` | Speedup 1.026 (2,55 % weniger Befehle) | 2 → 1 | 4 | Multiplizierer (2) |
| `k5` | rs1, rs2 → rd | `rd = ((rs1 * rs2) >> 8) + (rs1 + -227);` | Speedup 1.020 (1,91 % weniger Befehle) | 4 → 1 | 1 | Multiplizierer (3) |
| `k6` | rs1, rs2 → rd | `rd = (rs1 << 1) + rs2;` | Speedup 1.019 (1,90 % weniger Befehle) | 2 → 1 | 2 | Addierer/Vergleicher (2) |
| `k7` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)(((uint32_t)((int32_t)(rs2 << 16) >> 16) * rs1) + 128) >> 8);` | Speedup 1.014 (1,34 % weniger Befehle) | 5 → 1 | 6 | Multiplizierer (5) |
| `k8` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)(((uint32_t)((int32_t)rs1 >> 16) * rs2) + 128) >> 8);` | Speedup 1.013 (1,29 % weniger Befehle) | 4 → 1 | 8 | Multiplizierer (4) |
| `k9` | rs1, rs2 → rd | `rd = (rs2 >> 8) + (rs1 + -227);` | Speedup 1.013 (1,28 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (2) |
| `k10` | rs1, rs2 → rd | `rd = (rs2 >> 8) + rs1;` | Speedup 1.013 (1,28 % weniger Befehle) | 2 → 1 | 2 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = ((rs1 + rs2) << 16) >> 16;` | 172.032 | 172.032 | 1.054 |
| `k4` | `rd = (rs1 * rs2) >> 8;` | 86.016 | 258.048 | 1.083 |
| `k6` | `rd = (rs1 << 1) + rs2;` | 64.080 | 322.128 | 1.106 |
| `k7` | `rd = (uint32_t)((int32_t)(((uint32_t)((int32_t)(rs2 << 16) >> 16) * rs1) + 128) >> 8);` | 45.312 | 367.440 | 1.122 |

Gegenprobe: 8 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
