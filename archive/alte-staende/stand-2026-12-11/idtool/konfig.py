"""Ordner, Werkzeuge und Grenzwerte an einer Stelle."""
import json
import os
import shutil
from pathlib import Path

WURZEL = Path(__file__).resolve().parent.parent
EMBENCH = WURZEL / "benchmarks" / "embench-iot"

# Compiler-Profile: Name = Compiler, mit Endung "zb" zusätzlich Zba, Zbb, Zbs.
_GCC16 = "/opt/riscv/bin/riscv32-unknown-elf-gcc"
_GCC15 = str(Path.home() / "opt/riscv/bin/riscv32-unknown-elf-gcc")
_COMPILER = {
    "gcc1610": {"cc": _GCC16, "ld": _GCC16, "zusatz": ""},
    # GCC 15 hat keine Bibliotheken für rv32gc/ilp32d: er übersetzt, GCC 16 linkt.
    "gcc1510": {"cc": _GCC15, "ld": _GCC16, "zusatz": ""},
    # Clang benutzt C-Bibliothek, libgcc und Linker von GCC 16.
    "clang18": {"cc": "/usr/lib/llvm-18/bin/clang", "ld": "/usr/lib/llvm-18/bin/clang",
                "zusatz": "--target=riscv32-unknown-elf --gcc-toolchain=/opt/riscv "
                          "--sysroot=/opt/riscv/riscv32-unknown-elf "},
}
_ERWEITERUNG = {"": "rv32gc_zifencei", "zb": "rv32gc_zba_zbb_zbs_zifencei"}
PROFILE = {name + e: {**c, "isa": isa} for name, c in _COMPILER.items() for e, isa in _ERWEITERUNG.items()}
STANDARD = "gcc1610"

# Dauerhafte Wahl aus "./identifikation.py compiler NAME"; PROFIL=NAME vor einem Befehl hat Vorrang.
EINSTELLUNGEN = WURZEL / "einstellungen.json"
GESPEICHERT = json.loads(EINSTELLUNGEN.read_text(encoding="utf-8")) if EINSTELLUNGEN.is_file() else {}
PROFIL = os.environ.get("PROFIL") or GESPEICHERT.get("profil") or STANDARD
if PROFIL not in PROFILE:
    raise SystemExit(f"Unbekanntes Profil {PROFIL}, möglich: {', '.join(PROFILE)}")


def ablage(profil):
    return WURZEL / "profile" / profil


ABLAGE = ablage(PROFIL)
BUILD = ABLAGE / "build" / "embench"      # Zwischendateien von scons
PROGRAMME = ABLAGE / "programme"          # fertige ELF-Dateien
TRACES = ABLAGE / "traces"                # gepackte Spike-Traces
ERGEBNISSE = ABLAGE / "ergebnisse"        # je Programm ein Ordner

# Werkzeuge; jedes lässt sich mit einer Umgebungsvariable ersetzen.
PRAEFIX = os.environ.get("RISCV_PRAEFIX", "/opt/riscv/bin/riscv32-unknown-elf-")
CC = os.environ.get("RISCV_CC") or PROFILE[PROFIL]["cc"]
LD = os.environ.get("RISCV_CC") or PROFILE[PROFIL]["ld"]
OBJDUMP = os.environ.get("RISCV_OBJDUMP", PRAEFIX + "objdump")
ADDR2LINE = os.environ.get("RISCV_ADDR2LINE", PRAEFIX + "addr2line")
SPIKE = os.environ.get("SPIKE") or shutil.which("spike") or str(Path.home() / ".local/bin/spike")
PK = os.environ.get("PK") or str(Path.home() / ".local/riscv32-unknown-elf/bin/pk")

# Nur für den optionalen Vergleich mit ARISE (Schritt "arise"):
ARISE = Path(os.environ.get("ARISE") or WURZEL.parent / "extern" / "ROT" / "analysis")
ARISE_PYTHON = os.environ.get("ARISE_PYTHON") or str(WURZEL.parent / "extern" / "venv-arise" / "bin" / "python")
LLVM_OBJDUMP = os.environ.get("LLVM_OBJDUMP") or "/usr/lib/llvm-18/bin/llvm-objdump"

ISA = PROFILE[PROFIL]["isa"]
ARCH = f"-march={ISA} -mabi=ilp32d"
_ZUSATZ = PROFILE[PROFIL]["zusatz"]
# -std=gnu17: wikisort definiert "bool" selbst und baut mit C23 nicht.
CFLAGS = f"{_ZUSATZ}-O2 -g -std=gnu17 {ARCH} -fdata-sections -ffunction-sections"
LDFLAGS = f"{_ZUSATZ}{ARCH} -Wl,--gc-sections"

SCHWELLE = 0.01     # Liste: alle Befehle, die mindestens 1 % sparen
MIN_ANTEIL = 0.01   # Bericht: alle Blöcke ab 1 % Anteil ...
MIN_BLOCKS = 5      # ... mindestens aber so viele
