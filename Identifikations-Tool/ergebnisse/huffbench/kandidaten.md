# Kandidaten: huffbench

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 2.316.117 ausgeführte Befehle, 20 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2, k → rd | `rd = rs1 + (rs2 << k);` mit k ∈ {2, 3} | Speedup 1.020 (2,01 % weniger Befehle) | 2 → 1 | 6 | Addierer/Vergleicher + Shifter mit wählbarem k (2) |
| `k2` | rs1 → rd | `rd = (rs1 + 1) << 1;` | Speedup 1.007 (0,69 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k3` | rs1 → rd | `rd = (rs1 << 1) + 1;` | Speedup 1.006 (0,60 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = rs1 + (rs2 << k);` mit k ∈ {2, 3} | 46.512 | 46.512 | 1.020 |
| `k2` | `rd = (rs1 + 1) << 1;` | 16.008 | 62.520 | 1.028 |
| `k3` | `rd = (rs1 << 1) + 1;` | 13.920 | 76.440 | 1.034 |

Gegenprobe: 6 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
