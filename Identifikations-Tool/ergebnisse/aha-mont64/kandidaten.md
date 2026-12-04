# Kandidaten: aha-mont64

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 4.989.818 ausgeführte Befehle, 16 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (rs1 << 1) + (rs2 >> 31);` | Speedup 1.279 (21,84 % weniger Befehle) | 3 → 1 | 18 | Addierer/Vergleicher (2) |
| `k2` | rs1, rs2 → rd | `rd = rs1 + (rs2 >> 31);` | Speedup 1.079 (7,28 % weniger Befehle) | 2 → 1 | 12 | Addierer/Vergleicher (2) |
| `k3` | rs1, rs2 → rd | `rd = (rs1 << 1) + rs2;` | Speedup 1.072 (6,67 % weniger Befehle) | 2 → 1 | 11 | Addierer/Vergleicher (2) |
| `k4` | rs1, rs2 → rd | `rd = (rs1 << 1) \| rs2;` | Speedup 1.038 (3,64 % weniger Befehle) | 2 → 1 | 6 | nur Logik/Verdrahtung (2) |
| `k5` | rs1, rs2 → rd | `rd = rs1 \| (rs2 >> 31);` | Speedup 1.038 (3,64 % weniger Befehle) | 2 → 1 | 6 | nur Logik/Verdrahtung (2) |
| `k6` | rs1, rs2 → rd | `rd = (rs2 >> 1) + (rs1 << 31);` | Speedup 1.020 (1,91 % weniger Befehle) | 3 → 1 | 2 | Addierer/Vergleicher (2) |
| `k7` | rs1, rs2 → rd | `rd = (rs2 >> 1) + rs1;` | Speedup 1.016 (1,56 % weniger Befehle) | 2 → 1 | 3 | Addierer/Vergleicher (2) |
| `k8` | rs1, rs2 → rd | `rd = rs2 + (rs1 << 31);` | Speedup 1.010 (0,96 % weniger Befehle) | 2 → 1 | 2 | Addierer/Vergleicher (2) |
| `k9` | rs1, rs2 → rd | `rd = (rs1 ^ rs2) >> 1;` | Speedup 1.006 (0,61 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |

`rs1`, `rs2` sind `uint32_t`. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs1 << 1) + (rs2 >> 31);` | 1.089.792 | 1.089.792 | 1.279 |
| `k6` | `rd = (rs2 >> 1) + (rs1 << 31);` | 95.546 | 1.185.338 | 1.312 |
| `k7` | `rd = (rs2 >> 1) + rs1;` | 30.272 | 1.215.610 | 1.322 |

Gegenprobe: 8 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
