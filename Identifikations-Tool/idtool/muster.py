"""Muster suchen: zusammenhängende Teilgraphen, die ein neuer Befehl ersetzen kann."""
import random
from typing import NamedTuple

from . import rv32

MAX_GROESSE = 12
_zufall = random.Random(1)
_RAND = [0, 1, 2, 31, 0x7FFFFFFF, 0x80000000, 0x80000001, rv32.M]
TESTWERTE = [(a, b) for a in _RAND for b in _RAND] + \
            [(_zufall.getrandbits(32), _zufall.getrandbits(32)) for _ in range(64)]


class Treffer(NamedTuple):
    muster: frozenset     # Befehlsnummern im Block
    ausgang: int          # Befehl, dessen Ergebnis rd wird
    eingaenge: tuple      # Werte in der Reihenfolge rs1, rs2
    schluessel: tuple     # gleiche Funktion -> gleicher Schlüssel


def teilgraphen(graph, max_groesse):
    """Alle Mengen aus 2..max_groesse Rechenbefehlen mit genau EINEM Ergebnis.

    Vom Ergebnisbefehl aus rückwärts wachsen: Ein Erzeuger darf nur dazu, wenn ALLE seine
    Leser schon im Muster sind und sein Wert den Block nicht verlässt. Sonst wäre er ein
    zweites Ergebnis. So entstehen keine Mengen, die später ohnehin verworfen würden.
    """
    # li lädt nur eine feste Zahl: Im Muster wird daraus eine eingebaute Konstante.
    erlaubt = {i for i, w in enumerate(graph.wirkung)
               if w.ziel and (w.art == "rechnen" or graph.block[i].name == "li")}
    stufe = {frozenset([i]) for i in erlaubt}
    for _ in range(max_groesse - 1):
        stufe = {m | {v} for m in stufe for i in m for v in graph.eingaenge[i]
                 if isinstance(v, int) and v in erlaubt and v not in m
                 and v not in graph.ausserhalb and graph.nutzer[v] <= m}
        yield from sorted(stufe, key=sorted)


def auswerten(graph, muster, ausgang, belegung):
    """Rechnet das Muster für eine Belegung {externer Wert: Zahl} aus."""
    werte = dict(belegung)
    for i in sorted(muster):
        eingang = [v[1] & rv32.M if isinstance(v, tuple) and v[0] == "k" else werte[v]
                   for v in graph.eingaenge[i]]
        werte[i] = rv32.rechne(graph.block[i].name, eingang)
    return werte[ausgang]


def suchen(graph, max_groesse=MAX_GROESSE):
    """Alle Muster mit höchstens 2 Registereingängen und genau 1 Ergebnis."""
    for muster in teilgraphen(graph, max_groesse):
        eingaenge = graph.externe_eingaenge(muster)
        if not 1 <= len(eingaenge) <= 2:
            continue
        ausgaenge = graph.ausgaenge(muster)
        if len(ausgaenge) != 1:
            continue
        aus = ausgaenge[0]
        if graph.reihenfolge([(muster, aus)]) is None:
            continue
        # Funktion an Testwerten bestimmen; beide Reihenfolgen für rs1/rs2 probieren.
        varianten = []
        for folge in ([eingaenge, eingaenge[::-1]] if len(eingaenge) == 2 else [eingaenge]):
            ergebnis = tuple(auswerten(graph, muster, aus, dict(zip(folge, t))) for t in TESTWERTE)
            varianten.append((ergebnis, tuple(folge)))
        ergebnis, folge = min(varianten, key=lambda v: v[0])
        # Unbrauchbar: Ergebnis ist konstant oder gleich einem Eingang.
        if len(set(ergebnis)) == 1 or any(ergebnis == tuple(t[n] for t in TESTWERTE) for n in range(len(folge))):
            continue
        yield Treffer(muster, aus, folge, (len(folge), ergebnis))


ZEICHEN = {"add": "+", "sub": "-", "and": "&", "or": "|", "xor": "^", "sll": "<<", "srl": ">>",
           "mul": "*", "sra": ">>", "slt": "<", "sltu": "<"}


def c_ausdruck(name, a):
    """Ein Befehl als C-Ausdruck; a sind die schon fertigen Operanden-Texte."""
    basis = rv32.REGISTER_KONSTANTE.get(name, name)
    a = list(a)
    if basis in ("sll", "srl", "sra", "rol", "ror", "bclr", "bext", "binv", "bset") and not a[1].isdigit() and "k" not in a[1]:
        a[1] = f"({a[1]} & 31)"
    zb = {"sh1add": "(({0} << 1) + {1})", "sh2add": "(({0} << 2) + {1})", "sh3add": "(({0} << 3) + {1})",
          "andn": "({0} & ~{1})", "orn": "({0} | ~{1})", "xnor": "(~({0} ^ {1}))",
          "max": "max_s({0}, {1})", "min": "min_s({0}, {1})", "maxu": "max_u({0}, {1})", "minu": "min_u({0}, {1})",
          "rol": "rol32({0}, {1})", "ror": "ror32({0}, {1})",
          "bclr": "({0} & ~(1u << {1}))", "bext": "(({0} >> {1}) & 1)",
          "binv": "({0} ^ (1u << {1}))", "bset": "({0} | (1u << {1}))",
          "zext.h": "({0} & 65535)", "sext.b": "(uint32_t)(int8_t){0}", "sext.h": "(uint32_t)(int16_t){0}",
          "clz": "clz32({0})", "ctz": "ctz32({0})", "cpop": "cpop32({0})", "rev8": "rev8({0})",
          "orc.b": "orc_b({0})"}
    if basis in zb:
        return zb[basis].format(*a)
    if basis == "sra":
        return f"(uint32_t)((int32_t){a[0]} >> {a[1]})"
    if basis == "slt":
        return f"((int32_t){a[0]} < (int32_t){a[1]})"
    if basis in ZEICHEN:
        return f"({a[0]} {ZEICHEN[basis]} {a[1]})"
    if name in ("mulh", "mulhsu", "mulhu"):
        x = "(int64_t)(int32_t)" if name != "mulhu" else "(uint64_t)"
        y = "(int64_t)(int32_t)" if name == "mulh" else "(uint64_t)"
        return f"(uint32_t)(({x}{a[0]} * {y}{a[1]}) >> 32)"
    return {"neg": "(-{})", "not": "(~{})", "seqz": "({} == 0)", "snez": "({} != 0)",
            "sltz": "((int32_t){} < 0)", "sgtz": "((int32_t){} > 0)", "zext.b": "({} & 255)"}[name].format(*a)


def aussen_ohne_klammer(text):
    return text[1:-1] if text.startswith("(") and text.endswith(")") and not text.startswith("(uint32_t)") else text


def als_c(graph, treffer, formel=c_ausdruck):
    """Ausdruck des Musters, standardmäßig in C (verilog.formel liefert Verilog)."""
    namen = {v: f"rs{n}" for n, v in enumerate(treffer.eingaenge, 1)}

    def ausdruck(v):
        if v in namen:
            return namen[v]
        if isinstance(v, tuple):
            return str(v[1])
        if graph.block[v].name == "li":
            zahl = graph.eingaenge[v][0][1]
            return str(zahl) if zahl >= 0 else f"({zahl})"
        return formel(graph.block[v].name, [ausdruck(x) for x in graph.eingaenge[v]])

    return aussen_ohne_klammer(ausdruck(treffer.ausgang))


def _konstant(graph, treffer, v):
    if isinstance(v, tuple):
        return v[0] == "k"
    return v in treffer.muster and graph.block[v].name == "li"


def aufwand(graph, treffer):
    """Grobe Einstufung des Hardwareaufwands und Zahl der hintereinandergeschalteten Rechenstufen."""
    namen = {rv32.REGISTER_KONSTANTE.get(graph.block[i].name, graph.block[i].name): i for i in treffer.muster}
    variabel = any(rv32.REGISTER_KONSTANTE.get(graph.block[i].name, graph.block[i].name) in ("sll", "srl", "sra", "rol", "ror")
                   and not _konstant(graph, treffer, graph.eingaenge[i][1]) for i in treffer.muster)
    if any(n.startswith("mul") for n in namen):
        klasse = "Multiplizierer"
    elif variabel:
        klasse = "variabler Shifter"
    elif set(namen) & {"add", "sub", "neg", "slt", "sltu", "seqz", "snez", "sltz", "sgtz",
                        "sh1add", "sh2add", "sh3add", "max", "maxu", "min", "minu", "clz", "ctz", "cpop"}:
        klasse = "Addierer/Vergleicher"
    else:
        klasse = "nur Logik/Verdrahtung"
    tiefe = {}
    for i in sorted(treffer.muster):
        if graph.block[i].name == "li":
            continue                      # eine Konstante ist keine Rechenstufe
        tiefe[i] = 1 + max((tiefe[v] for v in graph.eingaenge[i] if v in tiefe), default=0)
    return klasse, tiefe[treffer.ausgang]
