"""Schritt 5: CSV-Dateien je Programm schreiben. tabelle() nutzt nur noch der ARISE-Vergleich."""
import csv

from . import disassembly, histogramm, hotblocks
from . import konfig as k


def prozent(x):
    return f"{100 * x:.2f} %".replace(".", ",")


def zahl(x):
    return f"{x:,}".replace(",", ".")


def tabelle(kopf, zeilen):
    aus = ["| " + " | ".join(kopf) + " |", "|" + " --- |" * len(kopf)]
    return "\n".join(aus + ["| " + " | ".join(map(str, z)) + " |" for z in zeilen])


def csv_schreiben(pfad, zeilen, spalten):
    with open(pfad, "w", newline="", encoding="utf-8") as datei:
        schreiber = csv.DictWriter(datei, spalten, extrasaction="ignore", lineterminator="\n")
        schreiber.writeheader()
        for z in zeilen:
            schreiber.writerow({s: f"{v:.6f}" if isinstance(v := z[s], float) else v for s in spalten})


def analysieren(name):
    ordner = k.ERGEBNISSE / name
    befehle, ziele = disassembly.einlesen(ordner / "programm.objdump")
    pcs, namen = histogramm.zaehlen(name)
    gesamt = sum(pcs.values())
    if unlesbar := sum(pcs[b.pc] for b in befehle if b.name == ".insn"):
        raise RuntimeError(f"{name}: {unlesbar} ausgeführte Befehle kann objdump nicht lesen (.insn)")

    haeufig = histogramm.befehlsfrequenz(namen)
    funktionen = hotblocks.je_funktion(befehle, pcs)
    bloecke = hotblocks.gewichten(befehle, ziele, pcs)
    heiss = hotblocks.auswahl(bloecke, k.MIN_ANTEIL, k.MIN_BLOCKS)

    csv_schreiben(ordner / "pc_histogramm.csv", histogramm.pc_tabelle(befehle, pcs),
                  ["pc_hex", "pc_dez", "anzahl", "anteil", "funktion", "befehl", "operanden"])
    csv_schreiben(ordner / "befehle.csv", haeufig,
                  ["befehl", "anzahl", "komprimiert", "anteil", "kumuliert", "kategorie"])
    csv_schreiben(ordner / "funktionen.csv", funktionen, ["funktion", "befehle", "anteil"])
    csv_schreiben(ordner / "hot_blocks.csv",
                  [{**z, "start": hex(z["start"]), "ende": hex(z["ende"])} for z in bloecke],
                  ["funktion", "start", "ende", "befehle", "ausfuehrungen", "gewicht", "integer", "anteil"])

    komplett = []
    for rang, z in enumerate(heiss, 1):
        komplett += [f"Block {rang}: {z['funktion']} {z['start']:#x}-{z['ende']:#x}", *hotblocks.listing(z["block"]), ""]
    (ordner / "hot_blocks.txt").write_text("\n".join(komplett), encoding="utf-8")
    return gesamt, bloecke[0]["anteil"]
