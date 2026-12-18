"""Datenflussgraph eines Basic Blocks und die neue Befehlsreihenfolge nach einem Ersatz.

Ein WERT ist entweder die Nummer des Befehls im Block, der ihn erzeugt (int), oder
("in", register) für einen Wert, der schon beim Eintritt in den Block vorhanden ist,
oder ("k", zahl) für eine feste Konstante.
"""
from . import rv32


class Graph:
    def __init__(self, block, nach_block_lebendig):
        self.block = block
        self.wirkung = [rv32.wirkung(b) for b in block]
        self.eingaenge = []                  # je Befehl: Liste der gelesenen Werte
        letzter = {}                         # Register -> Befehl, der es zuletzt schrieb
        for i, w in enumerate(self.wirkung):
            werte = []
            for q in w.quellen:
                if isinstance(q, str):
                    werte.append(letzter.get(q, ("in", q)))
                else:
                    werte.append(("k", q))
            self.eingaenge.append(werte)
            if w.ziel:
                letzter[w.ziel] = i
        self.nutzer = [set() for _ in block]  # Kanten: wer liest mein Ergebnis?
        for i, werte in enumerate(self.eingaenge):
            for v in werte:
                if isinstance(v, int):
                    self.nutzer[v].add(i)
        # Ergebnisse, die den Block verlassen und danach noch gelesen werden
        self.ausserhalb = {i for r, i in letzter.items() if r in nach_block_lebendig}

    def externe_eingaenge(self, muster):
        """Verschiedene Registerwerte, die das Muster von außen braucht."""
        werte = []
        for i in sorted(muster):
            for v in self.eingaenge[i]:
                if v not in muster and not (isinstance(v, tuple) and v[0] == "k") and v not in werte:
                    werte.append(v)
        return werte

    def ausgaenge(self, muster):
        """Befehle des Musters, deren Ergebnis außerhalb des Musters gebraucht wird."""
        return [i for i in sorted(muster) if i in self.ausserhalb or self.nutzer[i] - muster]

    def reihenfolge(self, ersetzungen):
        """ersetzungen: Liste von (muster, ausgang). Liefert die neue Reihenfolge als Liste von
        Befehlsnummern (ein Muster steht unter der Nummer seines Ausgangs) oder None, wenn es
        keine Reihenfolge gibt, in der jeder Befehl noch die richtigen Werte liest."""
        gruppe = list(range(len(self.block)))
        for muster, aus in ersetzungen:
            for i in muster:
                gruppe[i] = aus
        knoten = sorted(set(gruppe))
        vor = {k: set() for k in knoten}     # k -> Knoten, die vor k laufen müssen

        def kante(a, b):
            if a != b:
                vor[b].add(a)

        liest = {k: [] for k in knoten}
        for i, werte in enumerate(self.eingaenge):
            for v in werte:
                if isinstance(v, int) and gruppe[v] == gruppe[i] and v != i:
                    continue                  # Zwischenwert innerhalb eines Musters
                if not (isinstance(v, tuple) and v[0] == "k"):
                    liest[gruppe[i]].append(v)

        # Je Register: Schreiber in alter Reihenfolge; Zwischenwerte entfallen.
        schreiber = {}
        for i, w in enumerate(self.wirkung):
            if w.ziel and gruppe[i] == i:
                schreiber.setdefault(w.ziel, []).append(i)
        for k in knoten:
            for v in liest[k]:
                if isinstance(v, int):
                    kante(gruppe[v], k)       # erst erzeugen, dann lesen
                    register = self.wirkung[v].ziel
                    folge = schreiber[register]
                    spaeter = folge[folge.index(v) + 1:]
                else:
                    register = v[1]
                    spaeter = schreiber.get(register, [])
                if spaeter:
                    kante(k, spaeter[0])      # lesen, bevor jemand überschreibt
        for folge in schreiber.values():
            for a, b in zip(folge, folge[1:]):
                kante(a, b)
        speicher = [i for i, w in enumerate(self.wirkung) if w.art in ("load", "store")]
        for a, b in zip(speicher, speicher[1:]):
            kante(a, b)                       # Speicherzugriffe nie vertauschen
        for i, w in enumerate(self.wirkung):
            if w.art in ("zweig", "sprung", "sonst"):
                for k in knoten:              # Sprünge und Unbekanntes bleiben an ihrem Platz
                    if k < i:
                        kante(k, gruppe[i])
                    elif k > i:
                        kante(gruppe[i], k)

        fertig, ergebnis, offen = set(), [], list(knoten)
        while offen:
            for k in offen:                   # den frühesten bereiten Befehl nehmen
                if vor[k] <= fertig:
                    break
            else:
                return None                   # Kreis: nicht zusammenziehbar
            offen.remove(k)
            fertig.add(k)
            ergebnis.append(k)
        return ergebnis
