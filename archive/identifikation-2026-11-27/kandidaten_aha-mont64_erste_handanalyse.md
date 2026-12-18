# Kandidaten: aha-mont64 (Stand 2026-11-27, erste Analyse von Hand/Skript, noch nicht mit ARISE verglichen)

Grundlage: 4.989.818 ausgeführte Befehle, Build laut `programme/build_info.txt`.

| Name | Operanden | Funktion in C | Erwarteter Gewinn |
|------|-----------|---------------|-------------------|
| `fsl1` | rs1, rs2 → rd | `rd = (rs1 << 1) \| (rs2 >> 31);` | bis 21,8 % weniger Befehle (Speedup bis 1,28) |
| `fsr1` | rs1, rs2 → rd | `rd = (rs1 >> 1) \| (rs2 << 31);` | bis 3,1 % weniger Befehle (Speedup bis 1,03) |
| beide | | | bis 25,0 % (Speedup bis 1,33) |

`rs1`, `rs2` sind `uint32_t`.

## Berechnung
- Muster im Datenfluss je Basic Block: `slli 1` + `srli 31` → `add` oder `or` (fsr1 spiegelbildlich),
  beide Zwischenwerte im Block nur dort benutzt. 3 Befehle → 1, also 2 gespart je Ausführung.
- Ausführungen: fsl1 544.896, fsr1 78.045 (aus `pcs_hist.csv`).
- Speedup = N / (N − gesparte Befehle), Annahme 1 Takt je Befehl, neuer Befehl ebenfalls 1 Takt.
- Bei 575.168 der 622.941 Ausführungen werden die Zwischenregister noch im selben Block überschrieben.
  Für den Rest ist nicht geprüft, ob sie später gebraucht werden. Nur der gesicherte Teil:
  23,1 % weniger Befehle (Speedup 1,30).
- `mv` ist nicht eingerechnet.
