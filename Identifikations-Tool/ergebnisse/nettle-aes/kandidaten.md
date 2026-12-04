# Kandidaten: nettle-aes

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 4.142.387 ausgeführte Befehle, 10 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (rs1 << 2) + rs2;` | Speedup 1.144 (12,57 % weniger Befehle) | 2 → 1 | 34 | Addierer/Vergleicher (2) |
| `k2` | rs1, rs2 → rd | `rd = ((rs1 & 255) << 2) + rs2;` | Speedup 1.124 (11,02 % weniger Befehle) | 3 → 1 | 15 | Addierer/Vergleicher (3) |
| `k3` | rs1, rs2 → rd | `rd = (((rs2 >> 24) + 832) << 2) + rs1;` | Speedup 1.088 (8,12 % weniger Befehle) | 4 → 1 | 7 | Addierer/Vergleicher (4) |
| `k4` | rs1, rs2 → rd | `rd = ((((rs2 >> 16) & 255) + 576) << 2) + rs1;` | Speedup 1.084 (7,73 % weniger Befehle) | 5 → 1 | 5 | Addierer/Vergleicher (5) |
| `k5` | rs1, rs2 → rd | `rd = ((rs1 + 576) << 2) + rs2;` | Speedup 1.066 (6,19 % weniger Befehle) | 3 → 1 | 8 | Addierer/Vergleicher (3) |
| `k6` | rs1, rs2 → rd | `rd = (((rs2 >> 8) & 255) << 2) + rs1;` | Speedup 1.064 (5,99 % weniger Befehle) | 4 → 1 | 6 | Addierer/Vergleicher (4) |
| `k7` | rs1, rs2 → rd | `rd = (((rs1 & 255) + 576) << 2) + rs2;` | Speedup 1.062 (5,80 % weniger Befehle) | 4 → 1 | 5 | Addierer/Vergleicher (4) |
| `k8` | rs1 → rd | `rd = (((rs1 >> 16) & 255) + 576) << 2;` | Speedup 1.062 (5,80 % weniger Befehle) | 4 → 1 | 5 | Addierer/Vergleicher (4) |
| `k9` | rs1 → rd | `rd = (rs1 & 255) << 2;` | Speedup 1.058 (5,51 % weniger Befehle) | 2 → 1 | 15 | nur Logik/Verdrahtung (2) |
| `k10` | rs1, rs2 → rd | `rd = ((rs1 + 832) << 2) + rs2;` | Speedup 1.057 (5,41 % weniger Befehle) | 3 → 1 | 7 | Addierer/Vergleicher (3) |

`rs1`, `rs2` sind `uint32_t`. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs1 << 2) + rs2;` | 520.520 | 520.520 | 1.144 |
| `k14` | `rd = ((rs1 >> 16) & 255) + 576;` | 160.160 | 680.680 | 1.197 |
| `k17` | `rd = (rs1 >> 24) + 832;` | 128.128 | 808.808 | 1.243 |
| `k18` | `rd = (rs1 >> 8) & 255;` | 113.960 | 922.768 | 1.287 |

Gegenprobe: 7 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
