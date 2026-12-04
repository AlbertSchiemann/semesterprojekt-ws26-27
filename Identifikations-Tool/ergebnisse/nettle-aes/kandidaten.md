# Kandidaten: nettle-aes

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 4.142.387 ausgeführte Befehle, 10 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2, k → rd | `rd = rs1 + (rs2 << k);` mit k ∈ {2, 8, 24} | Speedup 1.148 (12,86 % weniger Befehle) | 2 → 1 | 36 | Addierer/Vergleicher + Shifter mit wählbarem k (2) |
| `k2` | rs1, rs2 → rd | `rd = ((rs1 & 255) << 2) + rs2;` | Speedup 1.124 (11,02 % weniger Befehle) | 3 → 1 | 15 | Addierer/Vergleicher (3) |
| `k3` | rs1, rs2 → rd | `rd = (((rs2 >> 24) + 832) << 2) + rs1;` | Speedup 1.088 (8,12 % weniger Befehle) | 4 → 1 | 7 | Addierer/Vergleicher (4) |
| `k4` | rs1, rs2 → rd | `rd = ((((rs2 >> 16) & 255) + 576) << 2) + rs1;` | Speedup 1.084 (7,73 % weniger Befehle) | 5 → 1 | 5 | Addierer/Vergleicher (5) |
| `k5` | rs1, k → rd | `rd = (rs1 >> k) & 255;` mit k ∈ {8, 16} | Speedup 1.067 (6,28 % weniger Befehle) | 2 → 1 | 32 | Shifter mit wählbarem k (2) |
| `k6` | rs1, rs2 → rd | `rd = ((rs1 + 576) << 2) + rs2;` | Speedup 1.066 (6,19 % weniger Befehle) | 3 → 1 | 8 | Addierer/Vergleicher (3) |
| `k7` | rs1, rs2 → rd | `rd = (((rs1 & 255) + 576) << 2) + rs2;` | Speedup 1.062 (5,80 % weniger Befehle) | 4 → 1 | 5 | Addierer/Vergleicher (4) |
| `k8` | rs1 → rd | `rd = (((rs1 >> 16) & 255) + 576) << 2;` | Speedup 1.062 (5,80 % weniger Befehle) | 4 → 1 | 5 | Addierer/Vergleicher (4) |
| `k9` | rs1, rs2 → rd | `rd = (((rs2 >> 8) & 255) << 2) + rs1;` | Speedup 1.062 (5,80 % weniger Befehle) | 4 → 1 | 5 | Addierer/Vergleicher (4) |
| `k10` | rs1 → rd | `rd = (rs1 & 255) << 2;` | Speedup 1.058 (5,51 % weniger Befehle) | 2 → 1 | 15 | nur Logik/Verdrahtung (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = rs1 + (rs2 << k);` mit k ∈ {2, 8, 24} | 532.532 | 532.532 | 1.148 |
| `k5` | `rd = (rs1 >> k) & 255;` mit k ∈ {8, 16} | 259.952 | 792.484 | 1.237 |
| `k17` | `rd = (rs1 >> 24) + 832;` | 128.128 | 920.612 | 1.286 |
| `k21` | `rd = rs1 \| (rs2 << k);` mit k ∈ {8, 16, 24} | 57.904 | 978.516 | 1.309 |

Gegenprobe: 9 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
