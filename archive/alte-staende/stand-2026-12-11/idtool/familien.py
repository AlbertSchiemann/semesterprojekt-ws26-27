"""Wählbare Konstanten: Muster, die sich nur in einer Zahl unterscheiden, zu EINEM Befehl machen.

Beispiel:  (rs1 << 1) + (rs2 >> 31)  und  (rs2 >> 1) + (rs1 << 31)
sind beide  (rs1 << k) | (rs2 >> (32 - k))  mit k = 1 bzw. k = 31.

Ein BAUM ist ("rs", wert), ("k", zahl) oder (operation, teilbaum, ...).
Erlaubt ist höchstens EINE freie Konstante je Befehl; weitere müssen daraus folgen
(gleich k oder 32 − k). Sie braucht höchstens MAX_BITS Bit im Befehlswort.
"""
from . import muster, rv32

MAX_BITS = 7                      # so viele Bit hat das Feld funct7 eines R-Typ-Befehls
KOMMUTATIV = {"add", "and", "or", "xor", "mul", "mulh", "mulhu", "xnor", "max", "maxu", "min", "minu"}
SCHIEBEN = {"sll", "srl", "sra", "rol", "ror", "bclr", "bext", "binv", "bset"}   # 2. Operand: 5 Bit


def baum(graph, treffer):
    def teil(v):
        if v not in treffer.muster:
            return ("k", v[1]) if isinstance(v, tuple) and v[0] == "k" else ("rs", v)
        name = graph.block[v].name
        if name == "li":
            return ("k", graph.eingaenge[v][0][1])
        return (rv32.REGISTER_KONSTANTE.get(name, name), *(teil(x) for x in graph.eingaenge[v]))
    return teil(treffer.ausgang)


def _form(b):
    """Gestalt ohne Registernamen und ohne Zahlenwerte."""
    if b[0] in ("rs", "k"):
        return b[0]
    return f"{b[0]}({','.join(_form(x) for x in b[1:])})"


def _ordnen(b):
    """Einheitliche Schreibweise: Operanden sortieren; add ohne Übertrag ist or."""
    if b[0] in ("rs", "k"):
        return b
    op, kinder = b[0], [_ordnen(x) for x in b[1:]]
    if op in KOMMUTATIV:
        kinder.sort(key=lambda x: (_form(x), repr(x) if x[0] != "rs" else ""))
    if op == "add" and len(kinder) == 2:
        links, rechts = kinder
        # (x << a) + (y >> b) mit a + b >= 32: keine gemeinsamen 1-Bits
        if links[0] == "sll" and rechts[0] == "srl" and links[2][0] == "k" == rechts[2][0] \
                and (links[2][1] & 31) + (rechts[2][1] & 31) >= 32:
            op = "or"
    return (op, *kinder)


def zerlegen(graph, treffer):
    """Liefert (Gestalt, Liste der Konstanten, Liste (Stelle ist Schiebeweite), Registereingänge)."""
    konstanten, schiebe, eingaenge = [], [], []

    def gehe(b, ist_weite=False):
        if b[0] == "k":
            konstanten.append(b[1])
            schiebe.append(ist_weite)
            return "K"
        if b[0] == "rs":
            if b[1] not in eingaenge:
                eingaenge.append(b[1])
            return f"rs{eingaenge.index(b[1]) + 1}"
        teile = [gehe(x, b[0] in SCHIEBEN and n == 1) for n, x in enumerate(b[1:])]
        return f"{b[0]}({','.join(teile)})"

    return gehe(_ordnen(baum(graph, treffer))), konstanten, schiebe, eingaenge


def parameter(vektoren, schiebe):
    """vektoren: Menge der vorkommenden Konstanten-Tupel einer Gestalt.
    Liefert (Texte je Stelle, Werte von k, Bits) oder None, wenn eine freie Konstante nicht reicht."""
    spalten = list(zip(*sorted(vektoren)))
    veraendert = [i for i, s in enumerate(spalten) if len(set(s)) > 1]
    if not veraendert:
        return None
    frei = veraendert[0]
    k = spalten[frei]
    texte = [str(s[0]) for s in spalten]
    for i in veraendert:
        if spalten[i] == k:
            texte[i] = "k"
        elif schiebe[i] and schiebe[frei] and all(a == 32 - b for a, b in zip(spalten[i], k)):
            texte[i] = "(32 - k)"
        else:
            return None
    bits = 5 if schiebe[frei] else max((v if v >= 0 else ~v).bit_length() + 1 for v in k)
    return (texte, sorted(set(k)), bits) if bits <= MAX_BITS else None


def als_c(gestalt, texte, formel=muster.c_ausdruck):
    """C-Ausdruck aus der Gestalt; die Konstanten werden der Reihe nach eingesetzt."""
    rest = iter(texte)
    pos = 0

    def lies():
        nonlocal pos
        anfang = pos
        while pos < len(gestalt) and gestalt[pos] not in "(),":
            pos += 1
        wort = gestalt[anfang:pos]
        if pos >= len(gestalt) or gestalt[pos] != "(":
            return next(rest) if wort == "K" else wort
        pos += 1
        teile = [lies()]
        while gestalt[pos] == ",":
            pos += 1
            teile.append(lies())
        pos += 1
        return formel(wort, teile)

    return muster.aussen_ohne_klammer(lies())


def pruefen(graph, treffer, gestalt_von_treffer):
    """Rechnet die einheitliche Form dasselbe wie die Originalbefehle?"""
    _, konstanten, _, eingaenge = gestalt_von_treffer
    form = _ordnen(baum(graph, treffer))

    def rechne(b, belegung):
        if b[0] == "k":
            return b[1] & rv32.M
        if b[0] == "rs":
            return belegung[b[1]]
        return rv32.rechne(b[0], [rechne(x, belegung) for x in b[1:]])

    for werte in muster.TESTWERTE:
        belegung = dict(zip(eingaenge, werte))
        if rechne(form, belegung) != muster.auswerten(graph, treffer.muster, treffer.ausgang, belegung):
            return False
    return True


def aufwand(familie):
    """Grobe Einstufung aus der einheitlichen Form (add ohne Übertrag zählt schon als or)."""
    ops = {w.split("(")[-1] for w in familie["gestalt"].replace(",", "(").split("(")}
    teile = []
    if any(o.startswith("mul") for o in ops):
        teile.append("Multiplizierer")
    if ops & {"add", "sub", "neg", "slt", "sltu", "seqz", "snez", "sltz", "sgtz",
              "sh1add", "sh2add", "sh3add", "max", "maxu", "min", "minu", "clz", "ctz", "cpop"}:
        teile.append("Addierer/Vergleicher")
    if ops & SCHIEBEN:
        teile.append("Shifter mit wählbarem k")
    else:
        teile.append("Logik, k wählbar")
    return " + ".join(teile)


def bilden(bloecke, treffer_je_block):
    """Teilt alle Treffer in Familien (mit wählbarem k) und den Rest.
    treffer_je_block: {Blocknummer: [Treffer]}. Liefert (Familien, übrige Treffer je Block)."""
    nach_gestalt = {}
    for nr, treffer in treffer_je_block.items():
        graph = bloecke[nr][1]
        for t in treffer:
            z = zerlegen(graph, t)
            nach_gestalt.setdefault((z[0], tuple(z[2])), []).append((nr, t, z))
    familien, rest = [], {}
    for (gestalt, schiebe), liste in nach_gestalt.items():
        p = parameter({tuple(z[1]) for _, _, z in liste}, schiebe) if schiebe else None
        if p is None:
            for nr, t, _ in liste:
                rest.setdefault(nr, []).append(t)
            continue
        je_block = {}
        for nr, t, z in liste:
            if not pruefen(bloecke[nr][1], t, z):
                raise RuntimeError(f"Einheitliche Form weicht ab: {gestalt}")
            je_block.setdefault(nr, []).append(t)
        texte, werte, bits = p
        familien.append({"gestalt": gestalt, "c": als_c(gestalt, texte), "werte": werte, "bits": bits,
                         "je_block": je_block, "texte": texte, "ist_weite": schiebe[texte.index("k")],
                         "beispiele": [(z[1][texte.index("k")], bloecke[nr][1], t, z) for nr, t, z in liste]})
    return familien, rest
