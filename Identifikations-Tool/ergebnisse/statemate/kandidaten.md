# Kandidaten: statemate

Automatisch erzeugt vom Identifikations-Tool.

Grundlage: 1.826.381 ausgeführte Befehle, 16 Hot Blocks, Muster bis 12 Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).

## Beste 10, jeder für sich (nicht addieren)

| Name | Operanden | Funktion in C | Erwarteter Gewinn | ersetzt | Stellen | Aufwand (Stufen) |
| --- | --- | --- | --- | --- | --- | --- |
| `k1` | rs1 → rd | `rd = (-rs1) + 128;` | Speedup 1.002 (0,18 % weniger Befehle) | 2 → 1 | 1 | Addierer/Vergleicher (2) |

`rs1`, `rs2` sind `uint32_t`. `k` ist keine Registereingabe, sondern eine Zahl im Befehlswort. Alle Muster: `kandidaten.csv`.

## Zusammen (höchstens 4 neue Befehle, ohne Doppelzählung)

Gewählt: mit wählbaren Konstanten.

| Name | Funktion in C | zusätzlich gespart | Summe | Speedup |
| --- | --- | --- | --- | --- |
| `k1` | `rd = (-rs1) + 128;` | 3.332 | 3.332 | 1.002 |

Gegenprobe: 1 veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, 0 Abweichungen.
