# Vergleich ARISE ↔ Identifikations-Tool (`aha-mont64`, 04.12.2026)

## So wird es wiederholt
Aus `Identifikations-Tool/`, nach `./identifikation.py alles aha-mont64`. `extern/ROT` bleibt unverändert.

```bash
O=vergleich_arise/aha-mont64; V=$PWD/../archive/identifikation-2026-11-27/venv-rot/bin/python
mkdir -p $O
# 1) Disassembly im llvm-objdump-Format, das ARISE liest
/usr/lib/llvm-18/bin/llvm-objdump -r -M no-aliases -d programme/aha-mont64.elf > $O/aha-mont64.etiss_asm
# 2) Spike-Trace in Adresszeilen wie bei ETISS umschreiben (ARISE liest nur die Adresse)
zcat traces/aha-mont64.trace.gz | awk '{printf "0x%016x: %s\n", strtonum($3), $5}' > $O/aha-mont64_trace.txt
# 3) ARISE
(cd $O && PYTHONDONTWRITEBYTECODE=1 MPLBACKEND=Agg $V ../../../extern/ROT/analysis/generator.py \
   --dynamic True --count True --results True --path . aha-mont64.etiss_asm > arise_ausgabe.txt)
# 4) Treffer prüfen
PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=.:../extern/ROT/analysis $V vergleich_arise/pruefe_arise.py aha-mont64
```
Benutzt wird `extern/ROT/analysis/` (lokale, nicht committete Kopie des Teams). Die Python-Pakete
kommen aus der archivierten `venv-rot`.

## ARISE-Ausgabe (32-Bit-Befehle, stärkste Zeilen)

| ARISE-Muster | Eingänge | von ARISE genannter Gewinn |
|---|---|---|
| `srli_add` | 2 + Konstante | 614.190 (16,05 %) |
| `slli_add` | 2 + Konstante | 532.127 (13,91 %) |
| `add_add` | **3** | 511.089 (13,36 %) |
| `or_or` | **3** | 410.094 (10,72 %) |
| `addi_sltu_add` | **3** | 227.360 (5,94 %) |

Summe laut ARISE: 73,12 %.

## Prüfung der Treffer

| Muster | gültig | kein Datenfluss | über Blockgrenze | sonst ungültig |
|---|---|---|---|---|
| `srli_add` | 66,9 % | 29,6 % | 3,5 % | – |
| `slli_add` | 71,6 % | 22,8 % | – | 5,7 % nicht umsortierbar |
| `add_add` | 0 % | 48,6 % | 42,6 % | 8,8 % mehr als 2 Eingänge |
| `or_or` | 0 % | 88,6 % | 11,1 % | 0,3 % mehr als 2 Eingänge |
| `addi_sltu_add` | 0 % | 0 % | 63,3 % | 36,7 % mehr als 1 Ergebnis |

**Von Hand nachprüfbar:** ARISE zählt `0x10398` + `0x1039c` als `srli_add`:
```
10398:  srli a5,a2,0x1f
1039c:  add  a4,a4,a3      <- liest a5 gar nicht
```

## Ursachen (im Code, `analysis/generator.py` und `static.py`)
- `match_pattern` nimmt den nächsten Befehl mit passendem Namen, ohne zu verlangen, dass er das
  vorige Ergebnis liest.
- Sprünge, Loads, Stores und `mv` werden schon beim Einlesen entfernt. Danach sind Blockgrenzen
  nicht mehr sichtbar.
- Die Prozentwerte beziehen sich nur auf die eingelesenen Befehle (rund 3,83 Mio.), nicht auf
  alle 4.989.818.
- Muster überlappen; die Gewinne darf man nicht addieren.

## Gegenüberstellung

| | ARISE | Identifikations-Tool |
|---|---|---|
| `fsl1` (3 Befehle) | nicht gefunden | 1.089.792 gespart |
| `(rs2 << k) + rs1` gültige Treffer | 380.765 | 332.992 (`k=1`) + 47.773 (`k=31`) = 380.765 |
| `rs1 + (rs2 >> k)` gültige Treffer | 411.037 | 363.264 (`k=31`) + 78.045 (`k=1`) = 441.309 |
| Konstante im Befehl wählbar | ja | nein, je Wert ein Kandidat |
| Befehlsbeschreibung (CoreDSL) | ja | nein |

Die Abweichung von 30.272 in der dritten Zeile ist nicht untersucht.

## Einschränkungen dieses Vergleichs
- Nur ein Programm, nur der dynamische Modus mit Befehlszahl, nur die fünf stärksten Muster geprüft.
- ARISE ist für LLVM-Programme und ETISS-Traces gedacht; hier bekam es ein GCC-Programm und Spike-Adressen.
- Die Prüfung benutzt den Datenflussgraphen unseres eigenen Tools.
