# Kandidaten: huffbench

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 2.316.117 ausgeführte Befehle, 20 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = (rs1 << 2) + rs2;` | Speedup 1.019 (1,90 % weniger Befehle) | 2 → 1 | 5 | Addierer/Vergleicher (2) |
| `k2` | rs1 → rd | `rd = (rs1 + 1) << 1;` | Speedup 1.007 (0,69 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k3` | rs1 → rd | `rd = (rs1 << 1) + 1;` | Speedup 1.006 (0,60 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k4` | rs1, rs2 → rd | `rd = (rs1 << 3) + rs2;` | Speedup 1.001 (0,11 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs1 << 2) + rs2;` | 44.004 | 44.004 | 1.019 |
| `k2` | `rd = (rs1 + 1) << 1;` | 16.008 | 60.012 | 1.027 |
| `k3` | `rd = (rs1 << 1) + 1;` | 13.920 | 73.932 | 1.033 |
| `k4` | `rd = (rs1 << 3) + rs2;` | 2.508 | 76.440 | 1.034 |

Gegenprobe: 6 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
