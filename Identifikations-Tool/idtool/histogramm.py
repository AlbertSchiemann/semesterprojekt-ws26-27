"""Schritt 3: aus dem Trace zählen, wie oft jede Adresse und jeder Befehl lief."""
import gzip
from collections import Counter

from . import konfig as k
from .disassembly import kategorie


def zaehlen(name):
    """Liefert (Zähler je PC, Zähler je Befehlsname wie von Spike geschrieben)."""
    pcs, namen = Counter(), Counter()
    with gzip.open(k.TRACES / f"{name}.trace.gz", "rt") as datei:
        for zeile in datei:
            # core   0: 0x000100fe (0x00002197) auipc   gp, 0x2
            teile = zeile.split()
            pcs[int(teile[2], 16)] += 1
            namen[teile[4]] += 1
    return pcs, namen


def normalisieren(name):
    name = name.removeprefix("c.")
    return {"addi16sp": "addi", "addi4spn": "addi", "lwsp": "lw", "swsp": "sw"}.get(name, name)


def befehlsfrequenz(namen):
    """Komprimierte und lange Form zusammenfassen, nach Häufigkeit sortiert."""
    gesamt = sum(namen.values())
    anzahl, komprimiert = Counter(), Counter()
    for name, n in namen.items():
        kurz = normalisieren(name)
        anzahl[kurz] += n
        if name.startswith("c."):
            komprimiert[kurz] += n
    zeilen, summe = [], 0
    for befehl, n in sorted(anzahl.items(), key=lambda x: (-x[1], x[0])):
        summe += n
        zeilen.append({"befehl": befehl, "anzahl": n, "komprimiert": komprimiert[befehl],
                       "anteil": n / gesamt, "kumuliert": summe / gesamt, "kategorie": kategorie(befehl)})
    return zeilen


def pc_tabelle(befehle, pcs):
    """Histogramm je Adresse, in Programmreihenfolge, nur ausgeführte Befehle."""
    gesamt = sum(pcs.values())
    return [{"pc_hex": hex(b.pc), "pc_dez": b.pc, "anzahl": pcs[b.pc], "anteil": pcs[b.pc] / gesamt,
             "funktion": b.funktion, "befehl": b.name, "operanden": b.operanden}
            for b in befehle if pcs[b.pc]]
