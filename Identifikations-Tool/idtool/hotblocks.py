"""Schritt 4: Basic Blocks bilden und nach Gewicht sortieren."""
from collections import Counter

from .disassembly import SPRUENGE, kategorie


def basic_blocks(befehle, ziele, pcs):
    """Überlappungsfrei: Schnitt an Sprungzielen, nach Sprüngen, an Lücken
    und überall dort, wo sich die Ausführungszahl ändert."""
    bloecke, aktuell = [], []
    for b in befehle:
        if aktuell:
            vorher = aktuell[-1]
            if (b.pc in ziele or vorher.name in SPRUENGE or vorher.pc + vorher.laenge != b.pc
                    or pcs[b.pc] != pcs[vorher.pc]):
                bloecke.append(aktuell)
                aktuell = []
        aktuell.append(b)
    bloecke.append(aktuell)
    return [block for block in bloecke if pcs[block[0].pc]]


def gewichten(befehle, ziele, pcs):
    """Je Block Ausführungen, Länge und Gewicht; schwerster zuerst."""
    gesamt = sum(pcs.values())
    zeilen = []
    for block in basic_blocks(befehle, ziele, pcs):
        ausfuehrungen = pcs[block[0].pc]
        gewicht = ausfuehrungen * len(block)
        zeilen.append({"funktion": block[0].funktion, "start": block[0].pc, "ende": block[-1].pc,
                       "befehle": len(block), "ausfuehrungen": ausfuehrungen, "gewicht": gewicht,
                       "integer": sum(kategorie(b.name) == "Integer" for b in block),
                       "anteil": gewicht / gesamt, "block": block})
    zeilen.sort(key=lambda z: -z["gewicht"])
    # Kontrolle: Die Blöcke müssen zusammen genau den Trace ergeben.
    summe = sum(z["gewicht"] for z in zeilen)
    if summe != gesamt:
        raise RuntimeError(f"Blocksumme {summe} != Trace {gesamt}")
    return zeilen


def je_funktion(befehle, pcs):
    summe = Counter()
    for b in befehle:
        summe[b.funktion] += pcs[b.pc]
    gesamt = sum(pcs.values())
    return [{"funktion": f, "befehle": n, "anteil": n / gesamt} for f, n in summe.most_common() if n]


def auswahl(zeilen, min_anteil, min_blocks):
    return [z for i, z in enumerate(zeilen) if i < min_blocks or z["anteil"] >= min_anteil]


def listing(block):
    return [f"{b.pc:6x}:  {b.name:<8} {b.operanden:<32} # {kategorie(b.name)}" for b in block]
