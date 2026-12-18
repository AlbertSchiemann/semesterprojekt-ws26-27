"""Disassembly erzeugen und einlesen."""
import re
import subprocess
from typing import NamedTuple

from . import konfig as k

BEFEHL = re.compile(r"^\s*([0-9a-f]+):\t([0-9a-f]+(?: [0-9a-f]+)*)\s*\t(\S+)(?:\t(.*))?$")
MARKE = re.compile(r"^([0-9a-f]+) <([^>]+)>:$")
LOADS = {"lb", "lbu", "lh", "lhu", "lw", "flw", "fld"}
STORES = {"sb", "sh", "sw", "fsw", "fsd"}
SPRUENGE = {"beq", "bne", "blt", "bge", "bltu", "bgeu", "beqz", "bnez", "blez", "bgez", "bltz", "bgtz",
            "bgt", "ble", "bgtu", "bleu", "j", "jal", "jr", "jalr", "ret", "call", "tail",
            "ecall", "ebreak", "mret"}
INTEGER = {"add", "addi", "sub", "neg", "and", "andi", "or", "ori", "xor", "xori", "not",
           "sll", "slli", "srl", "srli", "sra", "srai", "slt", "slti", "sltu", "sltiu",
           "seqz", "snez", "sltz", "sgtz", "mv", "li", "lui", "auipc", "zext.b",
           "mul", "mulh", "mulhu", "mulhsu", "div", "divu", "rem", "remu",
           "sh1add", "sh2add", "sh3add", "andn", "orn", "xnor", "max", "maxu", "min", "minu",
           "rol", "ror", "rori", "zext.h", "sext.b", "sext.h", "clz", "ctz", "cpop", "rev8", "orc.b",
           "bclr", "bclri", "bext", "bexti", "binv", "binvi", "bset", "bseti"}


class Befehl(NamedTuple):
    pc: int
    laenge: int      # 2 (komprimiert) oder 4 Byte
    name: str
    operanden: str
    funktion: str


def kategorie(name):
    for titel, gruppe in (("Load", LOADS), ("Store", STORES), ("Sprung", SPRUENGE), ("Integer", INTEGER)):
        if name in gruppe:
            return titel
    return "Sonstige"


def erzeugen(elf, ziel):
    with open(ziel, "w", encoding="utf-8") as datei:
        # -M max: Sonst bleiben Zb-Befehle hinter Bibliothekscode ohne Zb unlesbar (".insn"), z. B. bei Clang.
        subprocess.run([k.OBJDUMP, "-d", "-M", "max", str(elf)], stdout=datei, check=True)


def einlesen(pfad):
    """Liefert (Befehle in Adressreihenfolge, Menge der Sprungziele)."""
    befehle, ziele, funktion = [], set(), "?"
    for zeile in pfad.read_text(encoding="utf-8").splitlines():
        if m := MARKE.match(zeile):
            funktion = m[2]
            ziele.add(int(m[1], 16))
        elif m := BEFEHL.match(zeile):
            pc, roh, name, operanden = int(m[1], 16), m[2].replace(" ", ""), m[3], m[4] or ""
            befehle.append(Befehl(pc, len(roh) // 2, name, operanden, funktion))
            if name in SPRUENGE and (t := re.search(r"\b([0-9a-f]+) <", operanden)):
                ziele.add(int(t[1], 16))
    return befehle, ziele
