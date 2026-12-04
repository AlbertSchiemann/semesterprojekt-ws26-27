#!/usr/bin/env bash
# Baut alle Embench-Benchmarks für RV32 und führt sie in Spike aus.
# Ausgabe: embench/bd-rv32/src/<name>/<name>
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
BD="$ROOT/embench/bd-rv32"
export PATH="/opt/riscv/bin:$HOME/.local/bin:$PATH"
ARCH="-march=rv32gc_zifencei -mabi=ilp32d"
PK="$HOME/.local/riscv32-unknown-elf/bin/pk"

cd "$ROOT/src/embench-iot"
# -std=gnu17: wikisort definiert "bool" selbst und baut mit dem C23-Standard von GCC 16 nicht.
scons -j"$(nproc)" --config-dir=examples/native/speed/ --build-dir="$BD" \
  cc=riscv32-unknown-elf-gcc ld=riscv32-unknown-elf-gcc \
  cflags="-O2 -g -std=gnu17 $ARCH -fdata-sections -ffunction-sections" \
  ldflags="$ARCH -Wl,--gc-sections" user_libs=-lm gsf=1 warmup_heat=1

fail=0
for dir in src/*/; do
  n="$(basename "$dir")"
  if timeout 300 spike --isa=rv32gc_zifencei "$PK" "$BD/src/$n/$n" >/dev/null 2>&1; then
    echo "OK     $n"
  else
    echo "FEHLER $n"; fail=1
  fi
done
exit $fail
