# Kandidaten: aha-mont64

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 4.989.818 ausgeführte Befehle, 16 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2, k → rd | `rd = (rs1 << k) \| (rs2 >> (32 - k));` mit k ∈ {1, 31} | Speedup 1.312 (23,76 % weniger Befehle) | 3 → 1 | 20 | Shifter mit wählbarem k (2) |
| `k2` | rs1, rs2, k → rd | `rd = rs1 + (rs2 >> k);` mit k ∈ {1, 31} | Speedup 1.097 (8,84 % weniger Befehle) | 2 → 1 | 15 | Addierer/Vergleicher + Shifter mit wählbarem k (2) |
| `k3` | rs1, rs2, k → rd | `rd = rs1 + (rs2 << k);` mit k ∈ {1, 31} | Speedup 1.083 (7,63 % weniger Befehle) | 2 → 1 | 13 | Addierer/Vergleicher + Shifter mit wählbarem k (2) |
| `k4` | rs1, rs2 → rd | `rd = (rs1 << 1) \| rs2;` | Speedup 1.038 (3,64 % weniger Befehle) | 2 → 1 | 6 | nur Logik/Verdrahtung (2) |
| `k5` | rs1, rs2 → rd | `rd = rs1 \| (rs2 >> 31);` | Speedup 1.038 (3,64 % weniger Befehle) | 2 → 1 | 6 | nur Logik/Verdrahtung (2) |
| `k6` | rs1, rs2 → rd | `rd = (rs1 ^ rs2) >> 1;` | Speedup 1.006 (0,61 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (rs1 << k) \| (rs2 >> (32 - k));` mit k ∈ {1, 31} | 1.185.338 | 1.185.338 | 1.312 |
| `k2` | `rd = rs1 + (rs2 >> k);` mit k ∈ {1, 31} | 30.272 | 1.215.610 | 1.322 |

Gegenprobe: 8 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
