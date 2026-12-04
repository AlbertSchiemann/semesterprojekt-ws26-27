"""Ordner, Werkzeuge und Grenzwerte an einer Stelle."""
import os
import shutil
from pathlib import Path

WURZEL = Path(__file__).resolve().parent.parent
EMBENCH = WURZEL / "benchmarks" / "embench-iot"
BUILD = WURZEL / "build" / "embench"      # Zwischendateien von scons
PROGRAMME = WURZEL / "programme"          # fertige ELF-Dateien
TRACES = WURZEL / "traces"                # gepackte Spike-Traces
ERGEBNISSE = WURZEL / "ergebnisse"        # je Programm ein Ordner

# Werkzeuge; jedes lässt sich mit einer Umgebungsvariable ersetzen.
PRAEFIX = os.environ.get("RISCV_PRAEFIX", "/opt/riscv/bin/riscv32-unknown-elf-")
CC = os.environ.get("RISCV_CC", PRAEFIX + "gcc")
OBJDUMP = os.environ.get("RISCV_OBJDUMP", PRAEFIX + "objdump")
ADDR2LINE = os.environ.get("RISCV_ADDR2LINE", PRAEFIX + "addr2line")
SPIKE = os.environ.get("SPIKE") or shutil.which("spike") or str(Path.home() / ".local/bin/spike")
PK = os.environ.get("PK") or str(Path.home() / ".local/riscv32-unknown-elf/bin/pk")

# Nur für den optionalen Vergleich mit ARISE (Schritt "arise"):
ARISE = Path(os.environ.get("ARISE") or WURZEL.parent / "extern" / "ROT" / "analysis")
ARISE_PYTHON = os.environ.get("ARISE_PYTHON") or str(WURZEL.parent / "extern" / "venv-arise" / "bin" / "python")
LLVM_OBJDUMP = os.environ.get("LLVM_OBJDUMP") or "/usr/lib/llvm-18/bin/llvm-objdump"

ISA = "rv32gc_zifencei"
ARCH = f"-march={ISA} -mabi=ilp32d"
# -std=gnu17: wikisort definiert "bool" selbst und baut mit C23 nicht.
CFLAGS = f"-O2 -g -std=gnu17 {ARCH} -fdata-sections -ffunction-sections"
LDFLAGS = f"{ARCH} -Wl,--gc-sections"

MIN_ANTEIL = 0.01   # Bericht: alle Blöcke ab 1 % Anteil ...
MIN_BLOCKS = 5      # ... mindestens aber so viele
MAX_ZEILEN = 60     # längere Blöcke im Bericht kürzen
