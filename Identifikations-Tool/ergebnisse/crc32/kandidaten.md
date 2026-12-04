# Kandidaten: crc32

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 3.854.665 ausgeführte Befehle, 5 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = ((rs1 & 255) << 2) + rs2;` | Speedup 1.100 (9,09 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k2` | rs1, rs2 → rd | `rd = ((rs1 ^ rs2) & 255) << 2;` | Speedup 1.100 (9,09 % weniger Befehle) | 3 → 1 | 1 | nur Logik/Verdrahtung (3) |
| `k3` | rs1, rs2 → rd | `rd = (rs2 + (rs1 + 57)) << 1;` | Speedup 1.100 (9,09 % weniger Befehle) | 3 → 1 | 1 | Addierer/Vergleicher (3) |
| `k4` | rs1 → rd | `rd = (rs1 & 255) << 2;` | Speedup 1.048 (4,54 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |
| `k5` | rs1, rs2 → rd | `rd = (rs1 + rs2) << 1;` | Speedup 1.048 (4,54 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k6` | rs1, rs2 → rd | `rd = (rs1 << 2) + rs2;` | Speedup 1.048 (4,54 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k7` | rs1, rs2 → rd | `rd = (rs1 ^ rs2) & 255;` | Speedup 1.048 (4,54 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |
| `k8` | rs1, rs2 → rd | `rd = (rs2 >> 8) ^ rs1;` | Speedup 1.048 (4,54 % weniger Befehle) | 2 → 1 | 1 | nur Logik/Verdrahtung (2) |
| `k9` | rs1, rs2 → rd | `rd = rs1 * (rs2 + -403);` | Speedup 1.048 (4,54 % weniger Befehle) | 2 → 1 | 1 | Multiplizierer (2) |
| `k10` | rs1, rs2 → rd | `rd = rs2 + (rs1 + 57);` | Speedup 1.048 (4,54 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = ((rs1 & 255) << 2) + rs2;` | 350.208 | 350.208 | 1.100 |
| `k3` | `rd = (rs2 + (rs1 + 57)) << 1;` | 350.208 | 700.416 | 1.222 |
| `k8` | `rd = (rs2 >> 8) ^ rs1;` | 175.104 | 875.520 | 1.294 |
| `k9` | `rd = rs1 * (rs2 + -403);` | 175.104 | 1.050.624 | 1.375 |

Gegenprobe: 2 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
