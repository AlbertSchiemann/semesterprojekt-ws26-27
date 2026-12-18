"""Vorhandene Befehle markieren und gleiche Varianten in liste.csv zusammenfassen.

"existiert": Der Kandidat rechnet genau dasselbe wie EIN vorhandener Befehl aus RV32I/M, Zba,
Zbb, Zbs oder Zknh (auch mit vertauschten rs1/rs2). Geprüft wird mit Zufalls- und Randwerten
für alle Eingänge und alle vorkommenden Werte von k.

Varianten: Einträge mit derselben C-Funktion, denselben Operanden und denselben Konstanten
beschreiben denselben Befehl. Sie entstehen, weil die gemeinsame Auswahl zusätzlich nur mit
festen Konstanten probiert wird (Namen f1, f2, ...) und danach die normale Liste (k1, k2, ...)
angehängt wird. Übrig bleibt ein Eintrag: zuerst einer aus der Auswahl, dann der mit dem
größeren Gewinn.
"""
import random
import re

from . import familien, rv32

M = rv32.M
_zufall = random.Random(2)
WERTE = [0, 1, 2, 3, 31, 32, 0x7F, 0x80, 0xFF, 0x100, 0x7FFF, 0x8000, 0xFFFF, 0x7FFFFFFF,
         0x80000000, 0x80000001, M] + [_zufall.getrandbits(32) for _ in range(48)]
PAARE = [(a, b) for a in WERTE for b in WERTE[::3]]


def _ror(a, n):
    n &= 31
    return ((a >> n) | (a << (-n & 31))) & M


def _rol(a, n):
    n &= 31
    return ((a << n) | (a >> (-n & 31))) & M


def _sext(a, bits):
    a &= (1 << bits) - 1
    return (a - (1 << bits) if a & (1 << (bits - 1)) else a) & M


# (Erweiterung, Befehl, Anzahl Registereingänge, Rechnung)
BEFEHLE = [
    ("RV32I", "add", 2, lambda a, b: a + b), ("RV32I", "sub", 2, lambda a, b: a - b),
    ("RV32I", "and", 2, lambda a, b: a & b), ("RV32I", "or", 2, lambda a, b: a | b),
    ("RV32I", "xor", 2, lambda a, b: a ^ b),
    ("RV32I", "sll", 2, lambda a, b: a << (b & 31)), ("RV32I", "srl", 2, lambda a, b: a >> (b & 31)),
    ("RV32I", "sra", 2, lambda a, b: rv32.vz(a) >> (b & 31)),
    ("RV32I", "slt", 2, lambda a, b: int(rv32.vz(a) < rv32.vz(b))),
    ("RV32I", "sltu", 2, lambda a, b: int(a < b)),
    ("RV32M", "mul", 2, lambda a, b: a * b),
    ("RV32M", "mulh", 2, lambda a, b: (rv32.vz(a) * rv32.vz(b)) >> 32),
    ("RV32M", "mulhu", 2, lambda a, b: (a * b) >> 32),
    ("Zba", "sh1add", 2, lambda a, b: (a << 1) + b), ("Zba", "sh2add", 2, lambda a, b: (a << 2) + b),
    ("Zba", "sh3add", 2, lambda a, b: (a << 3) + b),
    ("Zbb", "andn", 2, lambda a, b: a & ~b), ("Zbb", "orn", 2, lambda a, b: a | ~b),
    ("Zbb", "xnor", 2, lambda a, b: ~(a ^ b)),
    ("Zbb", "min", 2, lambda a, b: min(rv32.vz(a), rv32.vz(b))),
    ("Zbb", "max", 2, lambda a, b: max(rv32.vz(a), rv32.vz(b))),
    ("Zbb", "minu", 2, min), ("Zbb", "maxu", 2, max),
    ("Zbb", "rol", 2, _rol), ("Zbb", "ror", 2, _ror),
    ("Zbb", "sext.b", 1, lambda a, b: _sext(a, 8)), ("Zbb", "sext.h", 1, lambda a, b: _sext(a, 16)),
    ("Zbb", "zext.h", 1, lambda a, b: a & 0xFFFF),
    ("Zbb", "rev8", 1, lambda a, b: int.from_bytes(a.to_bytes(4, "little"), "big")),
    ("Zbb", "orc.b", 1, lambda a, b: sum(0xFF << s for s in (0, 8, 16, 24) if (a >> s) & 0xFF)),
    ("Zbb", "clz", 1, lambda a, b: 32 - a.bit_length()),
    ("Zbb", "ctz", 1, lambda a, b: (a & -a).bit_length() - 1 if a else 32),
    ("Zbb", "cpop", 1, lambda a, b: bin(a).count("1")),
    ("Zbs", "bset", 2, lambda a, b: a | (1 << (b & 31))),
    ("Zbs", "bclr", 2, lambda a, b: a & ~(1 << (b & 31))),
    ("Zbs", "binv", 2, lambda a, b: a ^ (1 << (b & 31))),
    ("Zbs", "bext", 2, lambda a, b: (a >> (b & 31)) & 1),
    ("Zknh", "sha256sum0", 1, lambda a, b: _ror(a, 2) ^ _ror(a, 13) ^ _ror(a, 22)),
    ("Zknh", "sha256sum1", 1, lambda a, b: _ror(a, 6) ^ _ror(a, 11) ^ _ror(a, 25)),
    ("Zknh", "sha256sig0", 1, lambda a, b: _ror(a, 7) ^ _ror(a, 18) ^ (a >> 3)),
    ("Zknh", "sha256sig1", 1, lambda a, b: _ror(a, 17) ^ _ror(a, 19) ^ (a >> 10)),
]
# Befehle mit fester Konstante statt rs2; bei wählbarem k ist k diese Konstante.
KONSTANT = [
    ("Zbb", "rori", _ror), ("Zbb", "roli", _rol),
    ("Zbs", "bseti", lambda a, c: a | (1 << (c & 31))),
    ("Zbs", "bclri", lambda a, c: a & ~(1 << (c & 31))),
    ("Zbs", "binvi", lambda a, c: a ^ (1 << (c & 31))),
    ("Zbs", "bexti", lambda a, c: (a >> (c & 31)) & 1),
]


def _baum_fest(graph, t):
    """Baum eines festen Musters; Register in der Reihenfolge rs1, rs2 des Kandidaten."""
    eingaenge = list(t.eingaenge)

    def um(b):
        if b[0] == "rs":
            return ("rs", eingaenge.index(b[1]) + 1)
        if b[0] == "k":
            return b
        return (b[0], *(um(x) for x in b[1:]))
    return um(familien.baum(graph, t))


def _parsen(text):
    pos = 0

    def lies():
        nonlocal pos
        anfang = pos
        while pos < len(text) and text[pos] not in "(),":
            pos += 1
        wort = text[anfang:pos]
        if pos < len(text) and text[pos] == "(":
            pos += 1
            teile = [lies()]
            while text[pos] == ",":
                pos += 1
                teile.append(lies())
            pos += 1
            return (wort, *teile)
        if wort.startswith("rs"):
            return ("rs", int(wort[2:]))
        if wort == "K":
            return ("K",)
        return ("k", int(wort, 0))
    return lies()


def _baum_familie(f):
    """Baum einer Familie; Stellen mit wählbarem k werden ("K", "k") oder ("K", "(32 - k)")."""
    rest = iter(f["texte"])

    def um(b):
        if b[0] == "K":
            t = next(rest)
            return ("K", t) if "k" in t else ("k", int(t))
        return b if b[0] == "rs" else (b[0], *(um(x) for x in b[1:]))
    return um(_parsen(f["gestalt"]))


def _rechne(b, w, k):
    if b[0] == "rs":
        return w[b[1] - 1]
    if b[0] == "k":
        return b[1] & M
    if b[0] == "K":
        return (k if b[1] == "k" else 32 - k) & M
    return rv32.rechne(b[0], [_rechne(x, w, k) for x in b[1:]])


def _formen(eintrag, bloecke):
    """Je gewähltem Treffer: (Baum, Anzahl Eingänge, Wert von k oder None)."""
    if f := eintrag.get("familie"):
        baum = _baum_familie(f)
        return [(baum, len(t.eingaenge), k) for k, _, t, _ in f["beispiele"]]
    return [(_baum_fest(bloecke[nr][1], t), len(t.eingaenge), None)
            for nr, treffer in eintrag["gewaehlt"].items() for t in treffer]


def _gleich(baum, eingaenge, k, soll):
    proben = [(a, 0) for a in WERTE] if eingaenge == 1 else PAARE
    return all(_rechne(baum, (a, b), k or 0) == soll(a, b, k) & M for a, b in proben)


def _konstanten(baum):
    if b_k := [baum[1]] if baum[0] == "k" else []:
        return b_k
    return [c for x in baum[1:] if baum[0] not in ("rs", "K") for c in _konstanten(x)] if baum[0] not in ("rs", "k", "K") else []


def markieren(eintrag, bloecke):
    """Vorhandener Befehl, z. B. "Zbb (rori)", oder ""."""
    formen = _formen(eintrag, bloecke)
    if not formen:
        return ""
    eingaenge = formen[0][1]
    familie = bool(eintrag.get("familie"))
    for erw, name, n, f in BEFEHLE:
        if n == eingaenge:
            ordnungen = [f] if n == 1 else [f, lambda a, b, f=f: f(b, a)]
            for g in ordnungen:
                if all(_gleich(b, eingaenge, k, lambda a, bb, k, g=g: g(a, bb)) for b, _, k in formen):
                    return f"{erw} ({name})"
        elif n == 2 and eingaenge == 1 and familie:
            # rs1 und das wählbare k als die zwei Register, z. B. ror(rs1, k)
            for g in (f, lambda a, b, f=f: f(b, a)):
                if all(_gleich(b, 1, k, lambda a, _, k, g=g: g(a, k)) for b, _, k in formen):
                    return f"{erw} ({name})"
    if eingaenge == 1:
        for erw, name, f in KONSTANT:
            if familie:
                if all(_gleich(b, 1, k, lambda a, _, k, f=f: f(a, k)) for b, _, k in formen):
                    return f"{erw} ({name})"
            else:
                konstanten = sorted({c for b, _, _ in formen for c in _konstanten(b)})
                if len(konstanten) == 1 and all(
                        _gleich(b, 1, None, lambda a, _, k, f=f, c=konstanten[0]: f(a, c)) for b, _, _ in formen):
                    return f"{erw} ({name})"
    return ""


def _schluessel(e):
    return re.sub(r"\s+", "", e["c"]), e["eingaenge"], e["konstante"]


def zusammenfassen(eintraege):
    """Einträge mit gleicher Funktion nur einmal behalten."""
    beste = {}
    for e in eintraege:
        s = _schluessel(e)
        rang = (e["auswahl"] == "", -e["gespart"], e["aufwandsstufe"], e["stufen"])
        if s not in beste or rang < beste[s][0]:
            beste[s] = (rang, e)
    behalten = {id(e) for _, e in beste.values()}
    return [e for e in eintraege if id(e) in behalten]
