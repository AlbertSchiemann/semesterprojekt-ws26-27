# Kandidaten: ud

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 2.594.456 ausgeführte Befehle, 24 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1 → rd | `rd = (-rs1) << 2;` | Speedup 1.003 (0,28 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k2` | rs1 → rd | `rd = rs1 * 84;` | Speedup 1.001 (0,07 % weniger Befehle) | 2 → 1 | 1 | Multiplizierer (1) |
| `k3` | rs1, rs2 → rd | `rd = (rs1 + -4) + rs2;` | Speedup 1.001 (0,07 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k4` | rs1, rs2 → rd | `rd = (rs1 + -80) + rs2;` | Speedup 1.001 (0,07 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k5` | rs1, rs2 → rd | `rd = (rs1 + 4) + rs2;` | Speedup 1.001 (0,07 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k6` | rs1, rs2 → rd | `rd = (rs1 + rs2) << 4;` | Speedup 1.001 (0,07 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |
| `k7` | rs1, rs2 → rd | `rd = (rs1 << 4) + rs2;` | Speedup 1.001 (0,07 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (-rs1) << 2;` | 7.144 | 7.144 | 1.003 |
| `k2` | `rd = rs1 * 84;` | 1.786 | 8.930 | 1.003 |
| `k3` | `rd = (rs1 + -4) + rs2;` | 1.786 | 10.716 | 1.004 |
| `k4` | `rd = (rs1 + -80) + rs2;` | 1.786 | 12.502 | 1.005 |

Gegenprobe: 2 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
