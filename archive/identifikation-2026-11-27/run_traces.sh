#!/usr/bin/env bash
# Zeichnet Spike-Traces auf und wertet sie mit isaac-toolkit aus.
# Aufruf: ./run_traces.sh                 (alle Benchmarks)
#         ./run_traces.sh crc32 edn       (nur ausgewählte)
# Voraussetzung: vorher ./build_embench.sh
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
BD="$ROOT/embench/bd-rv32/src"
TRACES="$ROOT/traces/rv32"
SESSIONS="$ROOT/sessions/rv32"
PY="$ROOT/venv-isaac/bin/python"
export PATH="/opt/riscv/bin:$HOME/.local/bin:$PATH"
export MPLBACKEND=Agg
PK="$HOME/.local/riscv32-unknown-elf/bin/pk"
mkdir -p "$TRACES" "$SESSIONS"

names=("$@")
[ ${#names[@]} -gt 0 ] || mapfile -t names < <(ls "$BD")

for n in "${names[@]}"; do
  echo "=== $n"
  elf="$BD/$n/$n"; trace="$TRACES/$n.spike.trace"; sess="$SESSIONS/$n"
  [ -x "$elf" ] || { echo "ELF fehlt: $elf"; exit 1; }

  # 1) Trace aufzeichnen. Nur Befehle des Programms behalten (0x10000 <= PC < 0x80000000),
  #    also ohne Spike-BootROM und Proxy-Kernel.
  spike -l --isa=rv32gc_zifencei "$PK" "$elf" 2>&1 >/dev/null |
    LC_ALL=C awk '/^core +[0-9]+: 0x/ && $3 >= "0x00010000" && $3 < "0x80000000"' > "$trace"

  # 2) Disassembly
  riscv32-unknown-elf-objdump -d "$elf" > "$TRACES/$n.objdump"

  # 3) isaac-toolkit-Session neu anlegen und analysieren
  rm -rf "$sess"
  run() { "$PY" -m "isaac_toolkit.$1" "${@:2}" --session "$sess" --log warning >> "$TRACES/$n.isaac.log" 2>&1 ||
          { echo "Fehler in $1, siehe $TRACES/$n.isaac.log"; exit 1; }; }
  : > "$TRACES/$n.isaac.log"
  run session.create
  run frontend.elf.riscv "$elf"
  run frontend.disass.objdump "$TRACES/$n.objdump"
  run analysis.static.dwarf
  run frontend.instr_trace.spike "$trace"
  run analysis.dynamic.histogram.instr
  run analysis.dynamic.histogram.opcode
  run analysis.dynamic.histogram.pc
  run analysis.dynamic.trace.basic_blocks

  # 4) Tabellen als CSV exportieren
  "$PY" - "$sess" <<'PY'
import sys
import pandas as pd
from pathlib import Path
s = Path(sys.argv[1])
for name in ("instrs_hist", "opcodes_hist", "pcs_hist", "pc2bb"):
    pd.read_pickle(s / "table" / f"{name}.pkl").to_csv(s / f"{name}.csv", index=False)
PY
  echo "    $(wc -l < "$trace") Befehle"

  # 5) Eigener Bericht für dieses Programm
  "$PY" "$ROOT/report_benchmark.py" "$n"
done
