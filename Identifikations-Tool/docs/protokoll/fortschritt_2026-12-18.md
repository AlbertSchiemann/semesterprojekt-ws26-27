# Fortschritt am 18.12.2026

## Geklärt (18.12.2026)
- Zielhardware: Nexys Video (`xc7a200tsbg484-1`) mit SaCriS-V. Kerntakt 50 MHz (20 ns),
  erzeugt von `clk_wiz_0` aus dem 100-MHz-Boardtakt.
- SaCriS-V: `BExtConfig` aktiviert Zba, Zbb, Zbc und Zbs, kein Zknh. `ALU` und `BExtALU`
  sind rein kombinatorische Einheiten in der EX-Stufe (1 Takt), passend zu `befehle.v`.
  `custom-0` (`7'b0001011`) erlaubt `funct3` (bis 8 Befehle) und ein 5-Bit-`k` über `funct7`;
  im WB-Mux ist Platz `7` frei.
- Wählbare Konstante `k` ist laut Prof. Hübner erlaubt. Simulation reicht, ein Lauf auf dem
  Board ist nicht nötig.
- Primärprofil `gcc1610zb`, Gegenprobe `clang18zb`.

## Block 3A: Tool-Bereinigung (Varianten und vorhandene Befehle)
- Neues Modul `idtool/vorhanden.py`, eingebunden in `idtool/kandidaten.py`, beschrieben in
  `ANLEITUNG.md` ("Gleiche Varianten", "Vorhandene Befehle", Spalte `existiert`).
- **Gleiche Varianten** (gleiche C-Funktion, Operanden und Konstanten) stehen nur noch einmal in
  `liste.csv`: zuerst ein Eintrag aus der Auswahl, sonst der mit dem größten `gespart`.
  Beispiel `gcc1610zb/nettle-sha256`: `f1`/`k2`, `f2`/`k3`, `f5`/`k6`, `f6`/`k7`.
  Über alle 6 Profile: 855 → 823 Zeilen (`gcc1610zb/nettle-sha256` 33 → 29,
  `gcc1610/nettle-sha256` 69 → 65, `gcc1610zb/nettle-aes` 18 → 14).
  Kleinere Teilmuster und verschiedene Funktionen (z. B. `crc32` `k1`–`k3`) bleiben.
  `auswahl`, `speedup_zusammen` und `vergleich.csv` unverändert.
- **Neue Spalte `existiert`** in `liste.csv`: nennt einen vorhandenen Befehl aus RV32I/M, Zba,
  Zbb, Zbs oder Zknh, der genau dasselbe rechnet (Prüfung mit Zufalls- und Randwerten, auch mit
  vertauschten `rs1`/`rs2` und festem oder wählbarem `k`).
  - `gcc1610zb/nettle-sha256`: `k4`/`k5`/`k14`/`k15` = `Zknh (sha256sum0/sum1/sig1/sig0)`.
  - `gcc1610/nettle-sha256`: `k1` (`(rs1 << k) | (rs1 >> (32 - k))`) = `Zbb (rol)`.
  - `gcc1610/crc32`: `k6` (`(rs1 << 2) + rs2`) = `Zba (sh2add)`.
  - Unmarkiert bleiben echte neue Befehle, z. B. `ror32(rs1, k) ^ rs2`, die Sigma+Add-Befehle
    `f1`/`f2`/`f5`/`f6` und `((rs1 & 255) << 2) + rs2`.
- Hinweis: `existiert` heißt "steht in der RISC-V-Spezifikation", nicht "ist in SaCriS-V
  vorhanden". Zknh ist in SaCriS-V nicht eingebaut; ein als Zknh markierter Befehl kann dort
  trotzdem Gewinn bringen, ist aber kein eigener Fund.

## Block 3B: Fläche und Timing mit Vivado (out-of-context, nach Synthese)
- 19 Top-Kandidaten aus `gcc1610zb` (`nettle-sha256`, `crc32`, `nettle-aes`, `aha-mont64`,
  darunter die 4 benchmarkübergreifenden Kandidaten) sowie `ALU` und `BExtALU` von SaCriS-V als
  Vergleich in Vivado 2025.1 synthetisiert (`xc7a200tsbg484-1`, 50 MHz). Jedes Modul zwischen
  Ein- und Ausgangsregistern. Gelaufen in `/tmp/synth`; `hardware/SaCriS-V` unverändert.
- Vergleich: `ALU` 414 LUTs, 24 CARRY4, 5,45 ns; `BExtALU` 1705 LUTs, 36 CARRY4, 8,73 ns.
- Alle 19 Kandidaten schaffen 50 MHz in 1 Takt; 18 von 19 sind schneller als die `ALU`.
  Alle Kandidaten haben 0 FFs.

| Programm | Kandidat | C-Funktion | existiert | LUTs | CARRY4 | DSP | Laufzeit (ns) |
| --- | --- | --- | --- | --- | --- | --- | --- |
| nettle-sha256 | `k1` | `ror32(rs1, k) ^ rs2` | | 160 | 0 | 0 | 3,84 |
| nettle-sha256 | `f1`, `f2`, `f5`, `f6` | Sigma + `rs2` | | je 32 | je 8 | 0 | je 3,09 |
| nettle-sha256 | `k4`, `k5` | `sha256sum0/1(rs1)` | Zknh | 20 / 17 | 0 | 0 | 1,53 |
| nettle-sha256 | `k27` | `rs1 \| (rs2 << k)` | | 84 | 0 | 0 | 3,38 |
| crc32 | `k1` | `((rs1 & 255) << 2) + rs2` | | 8 | 8 | 0 | 2,98 |
| crc32 | `k2` | `(rs1 + rs2) & ~(1u << 31)` | | 31 | 8 | 0 | 2,81 |
| crc32 | `k4` | `(rs2 >> 8) ^ rs1` | | 24 | 0 | 0 | 1,22 |
| crc32 | `k5` | `rs1 * (rs2 - 403)` | | 43 | 12 | 3 | 11,13 |
| nettle-aes | `f1`, `f2`, `f3`, `f5` | Byte-Auswahl, `<< 2`, `+` | | 8–11 | 8 | 0 | 2,98 |
| aha-mont64 | `k1` | `(rs1 << k) \| (rs2 >> (32 - k))` | | 151 | 0 | 0 | 3,39 |
| aha-mont64 | `k2` | `(rs1 << 1) + (rs2 >> 31)` | | 0 | 0 | 0 | 0,79 |
| aha-mont64 | `k5` | `(rs2 >> 1) + rs1` | | 31 | 8 | 0 | 2,81 |

- Fusionierte SHA-256-Befehle kosten nur rund 12–15 LUTs und 1,5 ns mehr als die reinen
  Zknh-Befehle `k4`/`k5` und sparen mehr (360.320 statt 288.256 Befehle bei `f1` gegen `k5`).
- `aha-mont64` `k2`: 0 LUTs, weil Bit 0 von `rs1 << 1` immer 0 ist; nur Verdrahtung.
- Variable Shifts mit `k`: 84–160 LUTs, trotzdem kleiner und schneller als die `ALU`.
- `crc32` `k5` ist der einzige Kandidat mit DSPs (3 DSP48E1) und der langsamste (11,13 ns).
- `aufwandsstufe` trifft die Extreme (3 = Shifter, 4 = Multiplizierer), Stufe 2 reicht aber von
  0 bis 32 LUTs.
- Einordnung: Die Messung dient nur zur Absicherung der Befehlsauswahl von Gruppe 1. Der Einbau
  in SaCriS-V ist Aufgabe der Hardware-Gruppe. Es sind Schätzungen nach der Synthese, nicht nach
  Place & Route im ganzen Kern.
- Ganze Tabelle: [vivado_area_timing_gcc1610zb.csv](vivado_area_timing_gcc1610zb.csv).

## Geprüft und nicht geprüft
- Geprüft: `kandidaten` für alle 6 × 19 = 114 Programm-Profil-Paare und `vergleich` auf dem
  Labor-PC neu gelaufen; Ergebnisse byte-identisch mit dem vorher erzeugten Stand.
  Vivado xsim für `gcc1610zb/nettle-sha256` (29 Module): `ERGEBNIS 1066 Tests, 0 Fehler`.
- Nicht geprüft: Fläche und Timing nach Place & Route im ganzen SaCriS-V-Kern; Profile außer
  `gcc1610zb` in Vivado; echte Taktzahlen.

## Sicherungen
- Stand 11.12. auf dem Labor-PC: `archive/alte-staende/stand-2026-12-11/` (29 MB).
- Stand 11.12. in Git: Tag `stand-2026-12-11` (Commit `7440357`) und
  `archive/alte-staende/stand-2026-12-11/`. Änderungen ansehen mit
  `git diff stand-2026-12-11..main`.
