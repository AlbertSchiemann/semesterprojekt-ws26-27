"""Schritt 5: CSV-Dateien und lesbaren Bericht je Programm schreiben."""
import csv
import re
import subprocess
from collections import Counter
from pathlib import Path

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


def quellzeilen(elf, adressen):
    aus = subprocess.run([k.ADDR2LINE, "-e", str(elf), *map(hex, adressen)],
                         capture_output=True, text=True, check=True).stdout
    gefunden = {}
    for zeile in aus.splitlines():
        if (m := re.match(r"(.*):(\d+)", zeile)) and int(m[2]):
            gefunden.setdefault(Path(m[1]).name, set()).add(int(m[2]))
    teile = [f"{d}:{min(z)}" + (f"–{max(z)}" if max(z) != min(z) else "") for d, z in gefunden.items()]
    return ", ".join(teile) or "keine Debug-Information"


def analysieren(name, elf):
    ordner = k.ERGEBNISSE / name
    befehle, ziele = disassembly.einlesen(ordner / "programm.objdump")
    pcs, namen = histogramm.zaehlen(name)
    gesamt = sum(pcs.values())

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

    komplett, abschnitte, uebersicht, summe = [], [], [], 0
    for rang, z in enumerate(heiss, 1):
        summe += z["anteil"]
        code = hotblocks.listing(z["block"])
        komplett += [f"Block {rang}: {z['funktion']} {z['start']:#x}-{z['ende']:#x}", *code, ""]
        if len(code) > k.MAX_ZEILEN:
            code = code[:k.MAX_ZEILEN] + [f"... {z['befehle'] - k.MAX_ZEILEN} weitere Befehle, siehe hot_blocks.txt"]
        uebersicht.append((rang, f"`{z['funktion']}`", f"`{z['start']:#x}`–`{z['ende']:#x}`", z["befehle"],
                           zahl(z["ausfuehrungen"]), prozent(z["anteil"]), prozent(summe),
                           f"{z['integer']} / {z['befehle']}"))
        abschnitte.append("\n".join(
            [f"### Block {rang}: `{z['funktion']}` ({prozent(z['anteil'])})", "",
             f"{zahl(z['ausfuehrungen'])} Ausführungen × {z['befehle']} Befehle = {zahl(z['gewicht'])}. "
             f"Quelle: {quellzeilen(elf, [b.pc for b in z['block']])}", "", "```asm", *code, "```"]))
    (ordner / "hot_blocks.txt").write_text("\n".join(komplett), encoding="utf-8")

    kategorien = Counter()
    for z in haeufig:
        kategorien[z["kategorie"]] += z["anzahl"]
    (ordner / "bericht.md").write_text("\n\n".join([
        f"# {name}",
        "Automatisch erzeugt vom Identifikations-Tool, nicht von Hand ändern.",
        f"**Ausgeführte Befehle:** {zahl(gesamt)} (nur Programmcode, inklusive Initialisierung, Warm-up "
        "und Ergebnisprüfung). Befehle sind keine Takte.",
        "## 1. Befehlsfrequenz",
        "`c.`-Befehle sind mit der Langform zusammengefasst.",
        tabelle(["Befehl", "Kategorie", "Anzahl", "davon komprimiert", "Anteil", "kumuliert"],
                [(f"`{z['befehl']}`", z["kategorie"], zahl(z["anzahl"]), zahl(z["komprimiert"]),
                  prozent(z["anteil"]), prozent(z["kumuliert"])) for z in haeufig]),
        tabelle(["Kategorie", "Anzahl", "Anteil"],
                [(t, zahl(n), prozent(n / gesamt)) for t, n in kategorien.most_common()]),
        "## 2. Funktionen (ab 0,5 %)",
        tabelle(["Funktion", "Befehle", "Anteil"],
                [(f"`{z['funktion']}`", zahl(z["befehle"]), prozent(z["anteil"]))
                 for z in funktionen if z["anteil"] >= 0.005]),
        f"## 3. Hot Blocks ({len(heiss)} Stück: alle ab {k.MIN_ANTEIL:.0%} Anteil, mindestens {k.MIN_BLOCKS})",
        "Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, "
        "die weder Speicherzugriff noch Sprung sind.",
        tabelle(["Rang", "Funktion", "PC-Bereich", "Befehle", "Ausführungen", "Anteil", "kumuliert", "Integer"],
                uebersicht),
        *abschnitte,
    ]) + "\n", encoding="utf-8")
    return gesamt, bloecke[0]["anteil"]


def uebersicht_schreiben():
    namen = sorted(p.parent.name for p in k.ERGEBNISSE.glob("*/bericht.md"))
    (k.ERGEBNISSE / "README.md").write_text(
        "# Ergebnisse je Programm\n\nJedes Programm wird einzeln ausgewertet.\n\n"
        + "\n".join(f"- [{n}]({n}/bericht.md)" for n in namen) + "\n", encoding="utf-8")
