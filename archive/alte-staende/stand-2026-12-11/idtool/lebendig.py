"""Welche Register werden nach einem Befehl noch gelesen? (Liveness, ganzes Programm)

Rückwärtsrechnung:  davor = gelesen ∪ (danach − beschrieben)
Bei Aufruf, Rücksprung, ecall und unbekannten Befehlen gelten vorsichtshalber alle Register
als noch gebraucht. Das kann Kandidaten kosten, erlaubt aber nie einen falschen.
"""
import re

from . import rv32


def analysiere(befehle):
    """Liefert {pc: Menge der Register, die NACH diesem Befehl noch gebraucht werden}."""
    index = {b.pc: i for i, b in enumerate(befehle)}
    wirkungen, nachfolger = [], []
    for i, b in enumerate(befehle):
        w = rv32.wirkung(b)
        wirkungen.append(w)
        weiter = [i + 1] if i + 1 < len(befehle) else []
        if w.art in ("zweig", "sprung"):
            ziel = re.search(r"\b([0-9a-f]+) <", b.operanden)
            ziel_index = index.get(int(ziel[1], 16)) if ziel else None
            if ziel_index is None:
                wirkungen[i] = rv32.Wirkung(None, (), "sonst")
            else:
                weiter = [ziel_index] + (weiter if w.art == "zweig" else [])
        nachfolger.append(weiter)

    davor = [frozenset()] * len(befehle)
    danach = [frozenset()] * len(befehle)
    geaendert = True
    while geaendert:                      # wiederholen, bis sich nichts mehr ändert
        geaendert = False
        for i in range(len(befehle) - 1, -1, -1):
            w = wirkungen[i]
            if w.art == "sonst" or befehle[i].name in rv32.UNBEKANNTES_ZIEL:
                neu_davor = neu_danach = rv32.ALLE
            else:
                neu_danach = frozenset().union(*(davor[j] for j in nachfolger[i]))
                gelesen = {q for q in w.quellen if isinstance(q, str)}
                neu_davor = frozenset(gelesen | (neu_danach - {w.ziel}))
            if neu_davor != davor[i] or neu_danach != danach[i]:
                davor[i], danach[i], geaendert = neu_davor, neu_danach, True
    return {b.pc: danach[i] for i, b in enumerate(befehle)}
