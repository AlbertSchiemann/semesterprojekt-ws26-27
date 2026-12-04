# Kandidaten: nettle-sha256

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 4.544.023 ausgeführte Befehle, 5 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1, rs2 → rd | `rd = ((((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7))) + rs2;` | Speedup 1.211 (17,44 % weniger Befehle) | 12 → 1 | 24 | Addierer/Vergleicher (5) |
| `k2` | rs1, rs2 → rd | `rd = ((((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10))) + rs2;` | Speedup 1.211 (17,44 % weniger Befehle) | 12 → 1 | 24 | Addierer/Vergleicher (5) |
| `k3` | rs1 → rd | `rd = (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7));` | Speedup 1.188 (15,86 % weniger Befehle) | 11 → 1 | 24 | Addierer/Vergleicher (4) |
| `k4` | rs1 → rd | `rd = (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10));` | Speedup 1.188 (15,86 % weniger Befehle) | 11 → 1 | 24 | Addierer/Vergleicher (4) |
| `k5` | rs1, rs2 → rd | `rd = (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + rs2);` | Speedup 1.166 (14,27 % weniger Befehle) | 10 → 1 | 24 | Addierer/Vergleicher (4) |
| `k6` | rs1, rs2 → rd | `rd = (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ (rs2 + (rs1 << 7));` | Speedup 1.166 (14,27 % weniger Befehle) | 10 → 1 | 24 | Addierer/Vergleicher (4) |
| `k7` | rs1, rs2 → rd | `rd = (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + rs2)) ^ ((rs1 >> 25) + (rs1 << 7));` | Speedup 1.166 (14,27 % weniger Befehle) | 10 → 1 | 24 | Addierer/Vergleicher (4) |
| `k8` | rs1, rs2 → rd | `rd = (((rs1 << 26) + (rs1 >> 6)) ^ (rs2 + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7));` | Speedup 1.166 (14,27 % weniger Befehle) | 10 → 1 | 24 | Addierer/Vergleicher (4) |
| `k9` | rs1, rs2 → rd | `rd = (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + rs2);` | Speedup 1.166 (14,27 % weniger Befehle) | 10 → 1 | 24 | Addierer/Vergleicher (4) |
| `k10` | rs1, rs2 → rd | `rd = (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ (rs2 + (rs1 << 10));` | Speedup 1.166 (14,27 % weniger Befehle) | 10 → 1 | 24 | Addierer/Vergleicher (4) |

`rs1`, `rs2` sind `uint32_t`. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = ((((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7))) + rs2;` | 792.704 | 792.704 | 1.211 |
| `k2` | `rd = ((((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10))) + rs2;` | 792.704 | 1.585.408 | 1.536 |
| `k23` | `rd = ((((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13))) ^ (rs1 >> 10)) + rs2;` | 456.030 | 2.041.438 | 1.816 |
| `k27` | `rd = rs2 + ((((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14))) ^ (rs1 >> 3));` | 364.824 | 2.406.262 | 2.126 |

Gegenprobe: 2 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
