# Vergleich ARISE ↔ Identifikations-Tool (Stand 04.12.2026)

## Benutzung
```bash
./identifikation.py alles aha-mont64      # einmal vorher
./identifikation.py arise aha-mont64
less profile/gcc1610/ergebnisse/aha-mont64/arise/vergleich.md
```

## Was der Schritt macht
| Schritt | Datei |
| --- | --- |
| 1 Disassembly mit `llvm-objdump` (Format, das ARISE liest) | `idtool/arise.py` |
| 2 Spike-Trace in ETISS-artige Adresszeilen umschreiben (danach gelöscht) | `idtool/arise.py` |
| 3 ARISE ausführen (`extern/ROT/analysis`, unverändert, fester `PYTHONHASHSEED`) | `idtool/arise.py` |
| 4 Mit ARISEs eigenen Funktionen auflisten, wo jedes Muster gezählt wird | `idtool/arise_helfer.py` |
| 5 Jeden Treffer auf Gültigkeit prüfen und mit unserer Suche vergleichen | `idtool/arise.py` |

## Beispiel `aha-mont64`
| ARISE-Muster | Eingänge | Gewinn laut ARISE | davon gültig |
| --- | --- | --- | --- |
| `srli_add` | 2 | 614.190 | 67 % |
| `slli_add` | 2 | 532.127 | 72 % |
| `add_add` | 3 | 511.089 | 0 % |
| `or_or` | 3 | 410.094 | 0 % |

Von Hand nachprüfbar: ARISE zählt `0x10398` + `0x1039c` als `srli_add`:
```
10398:  srli a5,a2,0x1f
1039c:  add  a4,a4,a3      <- liest a5 gar nicht
```
`fsl1`/`fsr1` (drei Befehle mit zwei Zweigen) findet ARISE nicht.

## Ergebnis über alle 19 Programme
- **Lücken bei uns:** keine mehr (verglichen werden die gültigen Treffer in Hot Blocks).
  Zuerst gab es eine bei `ud`, `0x102d0` + `0x102d4` (`li a4,84`; `mul a4,a1,a4`); seit `li` in
  Muster darf, ist sie geschlossen.
- **Nachzählen:** meist exakt gleich ARISEs Zahlen; bei einigen Mustern in `huffbench`, `md5sum`,
  `picojpeg`, `sglib-combined`, `slre`, `ud`, `wikisort` bleiben Abweichungen bis rund 6 %.
  Ursache nicht geklärt.

## Ursachen der ungültigen Treffer (im Code von ARISE)
- `match_pattern` verlangt nicht, dass der nächste Befehl das vorige Ergebnis liest.
- Sprünge, Loads, Stores und `mv` werden beim Einlesen entfernt; Blockgrenzen gehen verloren.
- Prozentangaben beziehen sich nur auf die eingelesenen Befehle.

## Nachtrag 11.12.2026: Profil `gcc1610zb`
```bash
PROFIL=gcc1610zb ./identifikation.py arise nettle-sha256
```
- 16 von 19 Programmen laufen. Bei `edn`, `picojpeg`, `sglib-combined` bricht ARISE selbst ab
  (`AssertionError` in `generator.py`, `get_inst_behavior`). Ursache nicht untersucht.
- Bei den 16: kein gültiger ARISE-Treffer in Hot Blocks, der bei uns fehlt.
- **Abdeckung eingeschränkt:** `rori` kommt in keinem ARISE-Muster vor, obwohl z. B. `nettle-sha256`
  208 `rori` im Code hat. Unsere Rotations-Kandidaten sind damit **nicht** gegengeprüft.

## Einschränkungen
- Nur dynamischer Modus mit Befehlszahl und nur ARISEs 32-Bit-Befehle.
- ARISE ist für LLVM-Programme und ETISS gedacht; hier bekommt es GCC-Programme und Spike-Adressen.
- Die Gültigkeitsprüfung benutzt unseren eigenen Datenflussgraphen, ist also nicht unabhängig.
- Benutzt wird die lokale, nicht committete Kopie `analysis/` mit einer eigenen Korrektur des Teams.
