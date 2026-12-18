# Fortschritt am 11.12.2026

## Erledigt
- Compiler festgestellt: Embench wurde mit GCC 16.1.0, `-march=rv32gc_zifencei` gebaut.
- Bitmanipulation (Zba, Zbb, Zbs) ergänzt; die Analyse versteht die neuen Befehle.
- Je Programm `liste.csv`, `befehle.v`, `befehle_tb.v`; `bericht.md` und `kandidaten.md` entfallen.
- Sechs Compiler-Profile, Befehle `compiler` und `vergleich`.
- Ordner neu geordnet: alles je Profil unter `profile/<profil>/`.

- `liste.csv` nach Gewinn und Aufwand sortiert, mit C-Funktion; `befehle.c` je Programm.

## Erkenntnisse
- Zb senkt die Befehlszahl bei `nettle-sha256` um 29 %, bei anderen kaum; `tarfind` (GCC) +3 %.
- Der Compiler ändert viel: `matmult-int` 2,78 Mio. (GCC 16) gegen 1,19 Mio. (Clang 18).
  Kandidaten gelten immer nur für ihr Profil.
- Clang-Programme mit Zb braucht man mit `objdump -M max`, sonst erscheinen Befehle als `.insn`
  und die Zahlen sind falsch. Das Tool bricht jetzt bei `.insn` ab.

## Geprüft und nicht geprüft
- Geprüft: Zb-Rechenregeln gegen Spike (6560 Fälle); alle Verilog-Testbenches; Gegenprobe je Block.
- Nicht geprüft: Fläche und Timing, echte Taktzahlen, ARISE für andere Profile als `gcc1610`.

## Sicherungen
`archive/alte-staende/idtool_vor_*_2026-12-11.tar.gz`
