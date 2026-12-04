"""Gegenprobe: Rechnet der Block mit den neuen Befehlen dasselbe wie das Original?"""
import random

from . import muster, rv32


def ausfuehren(graph, reihenfolge, ersetzt, start):
    """Führt den Block auf Registern aus. ersetzt: {Ausgang: Treffer} für neue Befehle."""
    register = dict(start)
    gespeichert, zweige, eingabe = [], [], {}
    # Die neuen Befehle lesen Register; dafür je Eingangswert den Registernamen merken.
    quelle = lambda v: v[1] if isinstance(v, tuple) else graph.wirkung[v].ziel
    for i in reihenfolge:
        w = graph.wirkung[i]
        if i in ersetzt:
            t = ersetzt[i]
            belegung = {v: register[quelle(v)] for v in t.eingaenge}
            register[w.ziel] = muster.auswerten(graph, t.muster, t.ausgang, belegung)
            continue
        werte = [register[q] if isinstance(q, str) else q & rv32.M for q in w.quellen]
        if w.art == "rechnen":
            neu = rv32.rechne(graph.block[i].name, werte)
        elif w.art == "kopie":
            neu = werte[0]
        elif w.art == "load":
            adresse = (werte[0] + werte[1]) & rv32.M
            neu = random.Random(f"{graph.block[i].name} {adresse} {len(gespeichert)}").getrandbits(32)
        else:
            if w.art == "store":
                gespeichert.append(((werte[1] + werte[2]) & rv32.M, werte[0]))
            elif w.art == "zweig":
                zweige.append((graph.block[i].name, *werte))
            continue
        if w.ziel:
            register[w.ziel] = neu
    return register, gespeichert, zweige


def gleich(graph, treffer, nach_block_lebendig, laeufe=200):
    reihenfolge = graph.reihenfolge([(t.muster, t.ausgang) for t in treffer])
    if reihenfolge is None:
        return False
    ersetzt = {t.ausgang: t for t in treffer}
    zufall = random.Random(2)
    for _ in range(laeufe):
        start = {r: zufall.choice([zufall.getrandbits(32), 0, 1, rv32.M, 0x80000000]) for r in sorted(rv32.ALLE)}
        alt = ausfuehren(graph, range(len(graph.block)), {}, start)
        neu = ausfuehren(graph, reihenfolge, ersetzt, start)
        if alt[1:] != neu[1:] or any(alt[0][r] != neu[0][r] for r in nach_block_lebendig):
            return False
    return True
