# Kandidaten: xgboost

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 7.013.504 ausgeführte Befehle, 14 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1 → rd | `rd = (uint32_t)((int32_t)(rs1 << 24) >> 24);` | Speedup 1.055 (5,23 % weniger Befehle) | 2 → 1 | 2 | nur Logik/Verdrahtung (2) |
| `k2` | rs1, rs2 → rd | `rd = (rs1 + 1) + rs2;` | Speedup 1.015 (1,46 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k3` | rs1, rs2 → rd | `rd = (rs2 & 127) + rs1;` | Speedup 1.015 (1,46 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (uint32_t)((int32_t)(rs1 << 24) >> 24);` | 366.564 | 366.564 | 1.055 |
| `k2` | `rd = (rs1 + 1) + rs2;` | 102.400 | 468.964 | 1.072 |
| `k3` | `rd = (rs2 & 127) + rs1;` | 102.400 | 571.364 | 1.089 |

Gegenprobe: 4 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
