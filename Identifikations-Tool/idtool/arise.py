"""Optionaler Schritt: ARISE auf einem Programm ausführen und seine Treffer prüfen.

Ergebnis: ergebnisse/<name>/arise/vergleich.md. Unsere Kandidaten bleiben davon unberührt.
"""
import gzip
import json
import os
import subprocess
from collections import Counter
from pathlib import Path

from . import bericht, datenfluss, disassembly, histogramm, hotblocks, lebendig, muster
from . import konfig as k

GUELTIG = "gültig"


def fehlt():
    """Liste der fehlenden Voraussetzungen."""
    noetig = {"ARISE": k.ARISE / "generator.py", "Python für ARISE": Path(k.ARISE_PYTHON),
              "llvm-objdump": Path(k.LLVM_OBJDUMP)}
    return [f"{titel}: {pfad}" for titel, pfad in noetig.items() if not pfad.is_file()]


def ausfuehren(name, elf, ordner):
    """Eingaben im Format von ARISE erzeugen, ARISE und den Helfer starten."""
    ordner.mkdir(parents=True, exist_ok=True)
    asm, trace = ordner / f"{name}.etiss_asm", ordner / f"{name}_trace.txt"
    with open(asm, "w") as datei:
        subprocess.run([k.LLVM_OBJDUMP, "-r", "-M", "no-aliases", "-d", str(elf)], stdout=datei, check=True)
    # ARISE liest vom Trace nur die Adresse: eine Zeile je ausgeführtem Befehl wie bei ETISS.
    with gzip.open(k.TRACES / f"{name}.trace.gz", "rt") as quelle, open(trace, "w") as datei:
        for zeile in quelle:
            teile = zeile.split()
            datei.write(f"0x{int(teile[2], 16):016x}: {teile[4]}\n")
    umgebung = {**os.environ, "PYTHONDONTWRITEBYTECODE": "1", "MPLBACKEND": "Agg", "PYTHONPATH": str(k.ARISE),
                # ARISE sammelt Muster in Mengen; mit festem Startwert ist jeder Lauf gleich.
                "PYTHONHASHSEED": "0"}
    try:
        with open(ordner / "arise_ausgabe.txt", "w") as datei:
            subprocess.run([k.ARISE_PYTHON, str(k.ARISE / "generator.py"), "--dynamic", "True", "--count", "True",
                            "--results", "True", "--path", ".", asm.name],
                           cwd=ordner, env=umgebung, stdout=datei, stderr=subprocess.STDOUT, check=True)
        subprocess.run([k.ARISE_PYTHON, str(Path(__file__).with_name("arise_helfer.py")),
                        asm.name, "arise_ausgabe.txt", "treffer.json"], cwd=ordner, env=umgebung, check=True)
    finally:
        trace.unlink()                    # mehrere 100 MB, jederzeit neu erzeugbar
    return json.loads((ordner / "treffer.json").read_text())


class Programm:
    """Datenflussgraphen aller ausgeführten Blöcke."""

    def __init__(self, name):
        befehle, ziele = disassembly.einlesen(k.ERGEBNISSE / name / "programm.objdump")
        self.pcs, _ = histogramm.zaehlen(name)
        self.gesamt = sum(self.pcs.values())
        lebt = lebendig.analysiere(befehle)
        alle = hotblocks.gewichten(befehle, ziele, self.pcs)
        self.heiss = {z["start"] for z in hotblocks.auswahl(alle, k.MIN_ANTEIL, k.MIN_BLOCKS)}
        self.ort = {}                     # pc -> (Graph, Nummer im Block)
        for z in alle:
            graph = datenfluss.Graph(z["block"], lebt[z["ende"]])
            for i, b in enumerate(z["block"]):
                self.ort[b.pc] = (graph, i)
        self._unsere = {}

    def urteil(self, adressen):
        """Kann dieser Treffer EIN Befehl mit höchstens 2 Eingängen und 1 Ergebnis sein?"""
        orte = [self.ort.get(a) for a in adressen]
        if None in orte:
            return "nie ausgeführt"
        graph = orte[0][0]
        if any(o[0] is not graph for o in orte):
            return "über Blockgrenze"
        m = frozenset(o[1] for o in orte)
        erreicht = {min(m)}
        for _ in m:                       # hängen alle Befehle über Datenfluss zusammen?
            erreicht |= {i for i in m if graph.nutzer[i] & erreicht or any(i in graph.nutzer[j] for j in erreicht)}
        if erreicht != m:
            return "kein Datenfluss"
        if len(graph.externe_eingaenge(m)) > 2:
            return "mehr als 2 Eingänge"
        ausgaenge = graph.ausgaenge(m)
        if len(ausgaenge) != 1:
            return "nicht genau 1 Ergebnis"
        if graph.reihenfolge([(m, ausgaenge[0])]) is None:
            return "nicht umsortierbar"
        return GUELTIG

    def bei_uns(self, adressen, max_groesse):
        """Findet unsere Suche genau diese Befehlsmenge?"""
        graph = self.ort[adressen[0]][0]
        if id(graph) not in self._unsere:
            self._unsere[id(graph)] = {t.muster for t in muster.suchen(graph, max_groesse)}
        return frozenset(self.ort[a][1] for a in adressen) in self._unsere[id(graph)]


def vergleichen(name, elf, max_groesse=muster.MAX_GROESSE):
    ordner = k.ERGEBNISSE / name / "arise"
    daten = ausfuehren(name, elf, ordner)
    programm = Programm(name)
    zeilen, fehlend, abweichung = [], [], []
    for e in sorted(daten, key=lambda x: -x["arise_gewinn"]):
        je_urteil, nachgezaehlt, gueltige = Counter(), 0.0, []
        for adressen in e["treffer"]:
            # So zählt ARISE: mittlere Ausführungszahl × eingesparte Befehle
            mittel = sum(programm.pcs[a] for a in adressen) / len(adressen)
            # ARISE zählt auch nie ausgeführte Stellen, und zwar so, als liefen sie einmal.
            nachgezaehlt += (mittel or 1) * (len(adressen) - 1)
            wert = mittel * (len(adressen) - 1)
            if not wert:
                continue
            urteil = programm.urteil(adressen)
            je_urteil[urteil] += wert
            if urteil == GUELTIG:
                gueltige.append(adressen)
        if abs(nachgezaehlt - e["arise_gewinn"]) > 1 + 0.001 * e["arise_gewinn"]:
            abweichung.append(f"`{e['muster']}`: ARISE {e['arise_gewinn']:.0f}, nachgezählt {nachgezaehlt:.0f}")
        belegt, gespart, da, heiss = set(), 0, 0, 0
        for adressen in sorted(gueltige, key=lambda a: -programm.pcs[a[0]]):
            if programm.ort[adressen[0]][0].block[0].pc in programm.heiss:
                heiss += 1
                if programm.bei_uns(adressen, max_groesse):
                    da += 1
                else:
                    fehlend.append(f"`{e['muster']}`: " + " + ".join(map(hex, adressen)))
            if not belegt & set(adressen):
                belegt |= set(adressen)
                gespart += programm.pcs[adressen[0]] * (len(adressen) - 1)
        summe = sum(je_urteil.values())
        gruende = ", ".join(f"{u} {100 * w / summe:.0f} %" for u, w in je_urteil.most_common() if u != GUELTIG)
        zeilen.append((f"`{e['muster']}`", e["eingaenge"], bericht.zahl(round(e["arise_gewinn"])),
                       f"{100 * je_urteil[GUELTIG] / summe:.0f} %" if summe else "-", bericht.zahl(gespart),
                       f"{da} von {heiss}" if heiss else "-", gruende or "-"))
    (ordner / "vergleich.md").write_text("\n\n".join([
        f"# ARISE-Vergleich: {name}",
        "Automatisch erzeugt vom Identifikations-Tool. Gewinne in eingesparten Befehlen.",
        f"Grundlage: {bericht.zahl(programm.gesamt)} ausgeführte Befehle. Nur ARISEs 32-Bit-Befehle. "
        "Gewinne verschiedener Muster nicht addieren.",
        bericht.tabelle(["ARISE-Muster", "Eingänge", "Gewinn laut ARISE", "davon gültig",
                         "gültiger Gewinn (ohne Überlappung)", "gültige Stellen in Hot Blocks auch bei uns",
                         "ungültig weil"], zeilen),
        "## Gültig bei ARISE, fehlt bei uns", "\n".join(f"- {x}" for x in fehlend) or "Nichts.",
        "## Abweichungen beim Nachzählen", "\n".join(f"- {x}" for x in abweichung) or "Keine.",
    ]) + "\n", encoding="utf-8")
    return f"{name:16} {len(zeilen):3} ARISE-Muster geprüft, bei uns fehlend: {len(fehlend)}"
