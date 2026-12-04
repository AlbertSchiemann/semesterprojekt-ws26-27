# Embench-Build für RV32 (Stand 2026-11-27)

- Skript: `identifikation/build_embench.sh` (baut alle Benchmarks und führt sie in Spike aus)
- Ausgabe: `identifikation/embench/bd-rv32/src/<name>/<name>`
- Compiler: `riscv32-unknown-elf-gcc` 16.1.0 aus `/opt/riscv`
- Flags: `-O2 -g -std=gnu17 -march=rv32gc_zifencei -mabi=ilp32d -fdata-sections -ffunction-sections`,
  Linker `-Wl,--gc-sections`, `-lm`, `gsf=1`, `warmup_heat=1`
- Ergebnis: alle 19 Benchmarks gebaut und in Spike mit Exit-Code 0 beendet.
- `-std=gnu17` ist nötig, weil `wikisort` `bool` selbst definiert und mit C23 nicht kompiliert.
- Der frühere Build in `embench/bd/` (Grundlage der `matmult-int`-Session) ist unverändert.
