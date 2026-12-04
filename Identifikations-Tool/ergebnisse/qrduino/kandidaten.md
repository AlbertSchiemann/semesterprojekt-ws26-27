# Kandidaten: qrduino

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 3.334.953 ausgeführte Befehle, 11 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)rs1 >> (rs2 & 31)) & 1;` | Speedup 1.042 (4,02 % weniger Befehle) | 2 → 1 | 7 | variabler Shifter (2) |
| `k2` | rs1, rs2, k → rd | `rd = rs1 + (rs2 >> k);` mit k ∈ {1, 3} | Speedup 1.020 (1,96 % weniger Befehle) | 2 → 1 | 4 | Addierer/Vergleicher + Shifter mit wählbarem k (2) |
| `k3` | rs1 → rd | `rd = (~rs1) & 7;` | Speedup 1.019 (1,85 % weniger Befehle) | 2 → 1 | 3 | nur Logik/Verdrahtung (2) |
| `k4` | rs1, rs2 → rd | `rd = ((rs2 & 255) >> 3) + rs1;` | Speedup 1.017 (1,66 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k5` | rs1 → rd | `rd = (rs1 + 1) & 255;` | Speedup 1.009 (0,91 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k6` | rs1 → rd | `rd = (rs1 + -1) \| 1;` | Speedup 1.009 (0,90 % weniger Befehle) | 2 → 1 | 2 | Addierer/Vergleicher (2) |
| `k7` | rs1 → rd | `rd = (rs1 & 255) >> 3;` | Speedup 1.008 (0,83 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |
| `k8` | rs1, rs2 → rd | `rd = (rs2 - rs1) & 7;` | Speedup 1.008 (0,83 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k9` | rs1, rs2 → rd | `rd = (uint32_t)((int32_t)rs1 >> (((~rs2) & 7) & 31)) & 1;` | Speedup 1.004 (0,35 % weniger Befehle) | 4 → 1 | 1 | variabler Shifter (4) |
| `k10` | rs1, rs2 → rd | `rd = rs2 + (((rs1 * rs1) + rs1) >> 1);` | Speedup 1.004 (0,35 % weniger Befehle) | 4 → 1 | 1 | Multiplizierer (4) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (uint32_t)((int32_t)rs1 >> (rs2 & 31)) & 1;` | 134.082 | 134.082 | 1.042 |
| `k2` | `rd = rs1 + (rs2 >> k);` mit k ∈ {1, 3} | 65.448 | 199.530 | 1.064 |
| `k3` | `rd = (~rs1) & 7;` | 61.548 | 261.078 | 1.085 |
| `k5` | `rd = (rs1 + 1) & 255;` | 30.366 | 291.444 | 1.096 |

Gegenprobe: 7 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
