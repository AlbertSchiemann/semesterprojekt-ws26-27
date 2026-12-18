"""Was liest, schreibt und rechnet ein RV32-Befehl?"""
from typing import NamedTuple

from .disassembly import LOADS, STORES

M = 0xFFFFFFFF


def vz(x):
    """32-Bit-Wert als vorzeichenbehaftete Zahl."""
    return x - (1 << 32) if x & 0x80000000 else x


# Name -> Rechnung. Nur diese Befehle dürfen in einem Muster stehen.
ZWEI_REGISTER = {
    "add": lambda a, b: a + b, "sub": lambda a, b: a - b, "and": lambda a, b: a & b,
    "or": lambda a, b: a | b, "xor": lambda a, b: a ^ b,
    "sll": lambda a, b: a << (b & 31), "srl": lambda a, b: a >> (b & 31),
    "sra": lambda a, b: vz(a) >> (b & 31),
    "slt": lambda a, b: int(vz(a) < vz(b)), "sltu": lambda a, b: int(a < b),
    "mul": lambda a, b: a * b, "mulh": lambda a, b: (vz(a) * vz(b)) >> 32,
    "mulhu": lambda a, b: (a * b) >> 32, "mulhsu": lambda a, b: (vz(a) * b) >> 32,
    # Zba
    "sh1add": lambda a, b: (a << 1) + b, "sh2add": lambda a, b: (a << 2) + b, "sh3add": lambda a, b: (a << 3) + b,
    # Zbb
    "andn": lambda a, b: a & ~b, "orn": lambda a, b: a | ~b, "xnor": lambda a, b: ~(a ^ b),
    "max": lambda a, b: max(vz(a), vz(b)), "min": lambda a, b: min(vz(a), vz(b)),
    "maxu": max, "minu": min,
    "rol": lambda a, b: (a << (b & 31)) | (a >> (-b & 31)),
    "ror": lambda a, b: (a >> (b & 31)) | (a << (-b & 31)),
    # Zbs
    "bclr": lambda a, b: a & ~(1 << (b & 31)), "bext": lambda a, b: (a >> (b & 31)) & 1,
    "binv": lambda a, b: a ^ (1 << (b & 31)), "bset": lambda a, b: a | (1 << (b & 31)),
}
REGISTER_KONSTANTE = {
    "addi": "add", "andi": "and", "ori": "or", "xori": "xor", "slli": "sll", "srli": "srl",
    "srai": "sra", "slti": "slt", "sltiu": "sltu",
    "rori": "ror", "bclri": "bclr", "bexti": "bext", "binvi": "binv", "bseti": "bset",
}
EIN_REGISTER = {
    "neg": lambda a: -a, "not": lambda a: ~a, "seqz": lambda a: int(a == 0), "snez": lambda a: int(a != 0),
    "sltz": lambda a: int(vz(a) < 0), "sgtz": lambda a: int(vz(a) > 0), "zext.b": lambda a: a & 255,
    # Zbb
    "zext.h": lambda a: a & 0xFFFF,
    "sext.b": lambda a: ((a & 0xFF) ^ 0x80) - 0x80, "sext.h": lambda a: ((a & 0xFFFF) ^ 0x8000) - 0x8000,
    "clz": lambda a: 32 - a.bit_length(), "ctz": lambda a: (a & -a).bit_length() - 1 if a else 32,
    "cpop": lambda a: bin(a).count("1"),
    "rev8": lambda a: int.from_bytes(a.to_bytes(4, "little"), "big"),
    "orc.b": lambda a: sum(0xFF << s for s in (0, 8, 16, 24) if (a >> s) & 0xFF),
}
VERZWEIGUNG2 = {"beq", "bne", "blt", "bge", "bltu", "bgeu", "bgt", "ble", "bgtu", "bleu"}
VERZWEIGUNG1 = {"beqz", "bnez", "blez", "bgez", "bltz", "bgtz"}
# Hier ist unbekannt, wo es weitergeht oder was gelesen wird.
UNBEKANNTES_ZIEL = {"jal", "jalr", "jr", "ret", "call", "tail", "ecall", "ebreak", "mret"}
ALLE = frozenset("ra sp gp tp t0 t1 t2 s0 s1 a0 a1 a2 a3 a4 a5 a6 a7 "
                 "s2 s3 s4 s5 s6 s7 s8 s9 s10 s11 t3 t4 t5 t6".split())


class Wirkung(NamedTuple):
    ziel: str | None       # beschriebenes Register
    quellen: tuple         # Operanden: Registername oder Zahl (feste Konstante)
    art: str               # "rechnen", "kopie", "load", "store", "zweig", "sprung", "sonst"


def operanden(befehl):
    text = befehl.operanden.split("#")[0].split("<")[0].strip()
    return [t.strip() for t in text.split(",")] if text else []


def wert(text):
    """Registername bleibt Text, Konstante wird Zahl, "zero" wird 0."""
    if text == "zero":
        return 0
    return text if text in ALLE else int(text, 0)


def wirkung(b):
    o, n = operanden(b), b.name
    if n in ZWEI_REGISTER or n in REGISTER_KONSTANTE:
        w = Wirkung(o[0], (wert(o[1]), wert(o[2])), "rechnen")
    elif n in EIN_REGISTER:
        w = Wirkung(o[0], (wert(o[1]),), "rechnen")
    elif n == "mv":
        w = Wirkung(o[0], (wert(o[1]),), "kopie")
    elif n in ("li", "lui", "auipc"):
        zahl = int(o[1], 0) if n == "li" else (int(o[1], 0) << 12) + (b.pc if n == "auipc" else 0)
        w = Wirkung(o[0], (vz(zahl & M),), "kopie")   # mit Vorzeichen lesbar: -5
    elif n in LOADS | STORES and not n.startswith("f"):
        versatz, basis = o[1].rstrip(")").split("(")
        if n in LOADS:
            w = Wirkung(o[0], (wert(basis), int(versatz)), "load")
        else:
            w = Wirkung(None, (wert(o[0]), wert(basis), int(versatz)), "store")
    elif n in VERZWEIGUNG2:
        w = Wirkung(None, (wert(o[0]), wert(o[1])), "zweig")
    elif n in VERZWEIGUNG1:
        w = Wirkung(None, (wert(o[0]),), "zweig")
    elif n == "j":
        w = Wirkung(None, (), "sprung")
    else:
        w = Wirkung(None, (), "sonst")
    return w._replace(ziel=None) if w.ziel == "zero" else w


def rechne(name, werte):
    """Ergebnis eines Rechenbefehls (oder von li) für 32-Bit-Werte."""
    if name == "li":
        return werte[0] & M
    if name in EIN_REGISTER:
        return EIN_REGISTER[name](werte[0]) & M
    return ZWEI_REGISTER[REGISTER_KONSTANTE.get(name, name)](werte[0], werte[1] & M) & M
