"""Kandidaten für ein Programm: Muster in allen Hot Blocks suchen, bewerten, prüfen."""
from . import bericht, cfunktionen, datenfluss, disassembly, familien, histogramm, hotblocks, lebendig, muster, pruefung, verilog, vorhanden
from . import konfig as k


def laden(name):
    """Hot Blocks eines ausgewerteten Programms als Datenflussgraphen."""
    befehle, ziele = disassembly.einlesen(k.ERGEBNISSE / name / "programm.objdump")
    pcs, _ = histogramm.zaehlen(name)
    alle = hotblocks.gewichten(befehle, ziele, pcs)
    lebt = lebendig.analysiere(befehle)
    bloecke = []
    for z in hotblocks.auswahl(alle, k.MIN_ANTEIL, k.MIN_BLOCKS):
        nach = lebt[z["block"][-1].pc]
        bloecke.append((z, datenfluss.Graph(z["block"], nach), nach))
    return sum(pcs.values()), bloecke


def waehlen(graph, treffer, belegt):
    """Nimmt nacheinander Muster, die sich nicht überlappen und zusammen sortierbar sind."""
    for t in treffer:
        benutzt = set().union(*(x.muster for x in belegt)) if belegt else set()
        if not t.muster & benutzt and graph.reihenfolge([(x.muster, x.ausgang) for x in [*belegt, t]]) is not None:
            belegt.append(t)
    return belegt


def bewerten(bloecke, je_block):
    """Gewinn eines Kandidaten: je Block überlappungsfreie Stellen × Ausführungen."""
    gespart, stellen, gewaehlt = 0, 0, {}
    for nr, treffer in je_block.items():
        z, graph, _ = bloecke[nr]
        auswahl = waehlen(graph, sorted(treffer, key=lambda t: (-len(t.muster), sorted(t.muster))), [])
        gewaehlt[nr] = auswahl
        gespart += z["ausfuehrungen"] * sum(len(t.muster) - 1 for t in auswahl)
        stellen += len(auswahl)
    return {"gespart": gespart, "stellen": stellen, "gewaehlt": gewaehlt}


def eintrag(bloecke, je_block, konstanten_werte="", c=None):
    e = bewerten(bloecke, je_block)
    nr, erste = next(iter(e["gewaehlt"].items()))
    graph, t = bloecke[nr][1], erste[0]
    klasse, tiefe = muster.aufwand(graph, t)
    return {**e, "eingaenge": len(t.eingaenge), "befehle": len(t.muster), "c": c or muster.als_c(graph, t),
            "konstante": konstanten_werte, "aufwand": klasse + (" + k wählbar" if konstanten_werte else ""),
            "stufen": tiefe, "folge": " ".join(graph.block[i].name for i in sorted(t.muster)),
            "pcs": " ".join(hex(graph.block[i].pc) for i in sorted(t.muster))}


def suchen(name, max_groesse, konstanten=True):
    gesamt, bloecke = laden(name)
    alle = {nr: list(muster.suchen(graph, max_groesse)) for nr, (_, graph, _) in enumerate(bloecke)}
    gefunden, rest = familien.bilden(bloecke, alle) if konstanten else ([], alle)

    liste = []
    for f in gefunden:
        e = eintrag(bloecke, f["je_block"], ", ".join(map(str, f["werte"])), f["c"])
        e["aufwand"] = familien.aufwand(f)
        liste.append({**e, "familie": f})
    liste += feste(bloecke, rest)
    return gesamt, bloecke, sortiert(liste)


def feste(bloecke, treffer_je_block):
    """Kandidaten mit fest verdrahteten Konstanten: je Funktion ein Eintrag."""
    arten = {}                                    # Schlüssel -> {Blocknummer: [Treffer]}
    for nr, treffer in treffer_je_block.items():
        for t in treffer:
            arten.setdefault(t.schluessel, {}).setdefault(nr, []).append(t)
    return [{**eintrag(bloecke, je_block), "schluessel": s} for s, je_block in arten.items()]


def sortiert(liste):
    # Bei gleichem Gewinn zuerst das Muster mit weniger Stufen.
    return sorted(liste, key=lambda e: (-e["gespart"], e["stufen"], e["c"]))


def kombinieren(gesamt, bloecke, liste, anzahl):
    """Die besten Befehle gemeinsam einsetzen, ohne einen Originalbefehl doppelt zu zählen."""
    belegt = {nr: [] for nr in range(len(bloecke))}
    gewaehlt, offen = [], list(liste)
    while offen and len(gewaehlt) < anzahl:
        def zusatz(e):
            summe = 0
            for nr, treffer in e["gewaehlt"].items():
                z, graph, _ = bloecke[nr]
                neu = waehlen(graph, treffer, list(belegt[nr]))[len(belegt[nr]):]
                summe += z["ausfuehrungen"] * sum(len(t.muster) - 1 for t in neu)
            return summe
        beste = max(offen, key=zusatz)
        gewinn = zusatz(beste)
        if not gewinn:
            break
        for nr, treffer in beste["gewaehlt"].items():
            waehlen(bloecke[nr][1], treffer, belegt[nr])
        gewaehlt.append((beste, gewinn))
        offen.remove(beste)
    # Gegenprobe jedes veränderten Blocks mit Zufallswerten
    geprueft = fehler = 0
    for nr, treffer in belegt.items():
        if treffer:
            geprueft += 1
            fehler += not pruefung.gleich(bloecke[nr][1], treffer, bloecke[nr][2])
    return gewaehlt, geprueft, fehler


def schreiben(name, max_groesse=muster.MAX_GROESSE, anzahl=4, konstanten=True, schwelle=k.SCHWELLE):
    gesamt, bloecke, liste = suchen(name, max_groesse, konstanten)
    ordner = k.ERGEBNISSE / name
    def benennen(eintraege, buchstabe):
        return [{**e, "name": f"{buchstabe}{rang}", "anteil": e["gespart"] / gesamt,
                 "speedup": gesamt / (gesamt - e["gespart"])} for rang, e in enumerate(eintraege, 1)]

    zeilen = benennen(liste, "k")
    bericht.csv_schreiben(ordner / "kandidaten.csv", zeilen,
                          ["name", "eingaenge", "c", "konstante", "befehle", "stellen", "gespart", "anteil", "speedup",
                           "aufwand", "stufen", "folge", "pcs"])
    kombi, geprueft, fehler = kombinieren(gesamt, bloecke, zeilen, anzahl)
    # Die Auswahl nimmt immer den größten Zusatzgewinn und kann sich damit größere Muster
    # verbauen. Deshalb zusätzlich nur mit festen Konstanten wählen und das Bessere nehmen.
    if konstanten:
        _, _, nur_fest = suchen(name, max_groesse, False)
        kombi_fest, geprueft_fest, fehler_fest = kombinieren(gesamt, bloecke, benennen(nur_fest, "f"), anzahl)
        if sum(g for _, g in kombi_fest) > sum(g for _, g in kombi):
            kombi, geprueft, fehler = kombi_fest, geprueft_fest, fehler_fest
    if fehler:
        raise RuntimeError(f"{name}: Gegenprobe in {fehler} Block/Blöcken fehlgeschlagen")

    # Liste: zuerst die gemeinsam gewählten Befehle, dann alle weiteren ab der Schwelle.
    eintraege, summe = [], 0
    for rang, (e, gewinn) in enumerate(kombi, 1):
        summe += gewinn
        eintraege.append({**e, "auswahl": rang, "speedup_zusammen": gesamt / (gesamt - summe)})
    gewaehlt = {e["name"] for e in eintraege}
    eintraege += [{**e, "auswahl": "", "speedup_zusammen": ""} for e in zeilen
                  if e["anteil"] >= schwelle and e["name"] not in gewaehlt]
    eintraege = ordnen(eintraege)
    eintraege = ordnen(vorhanden.zusammenfassen(eintraege))
    for e in eintraege:
        e["existiert"] = vorhanden.markieren(e, bloecke)
        e["verilog"] = verilog.ausdruck(e, bloecke)
    bericht.csv_schreiben(ordner / "liste.csv", eintraege,
                          ["rang", "name", "operanden", "c_funktion", "konstante", "gespart", "anteil_prozent", "speedup",
                           "aufwandsstufe", "stufen", "aufwand", "optimal", "existiert", "auswahl", "speedup_zusammen", "befehle",
                           "folge", "stellen", "verilog", "pcs"])
    verilog.schreiben(ordner, name, eintraege, bloecke)
    cfunktionen.schreiben(ordner, name, eintraege)
    best = f"Speedup zusammen {gesamt / (gesamt - summe):.3f}" if kombi else "kein Kandidat"
    return f"{name:16} {len(eintraege):3} Befehle in liste.csv, {best}, {geprueft} Blöcke geprüft"


def aufwandsstufe(text):
    """1 nur Logik/Verdrahtung, 2 Addierer/Vergleicher, 3 Shifter, 4 Multiplizierer (teuerster Teil zählt)."""
    for stufe, wort in ((4, "Multiplizierer"), (3, "Shifter"), (2, "Addierer")):
        if wort in text:
            return stufe
    return 1


def ordnen(eintraege):
    """Sortiert nach Gewinn, bei Gleichstand nach Aufwand. "optimal": Kein anderer Eintrag bringt
    mindestens so viel bei höchstens so viel Aufwand und ist in einem von beiden besser."""
    for e in eintraege:
        e["aufwandsstufe"] = aufwandsstufe(e["aufwand"])
        register = "rs1" if e["eingaenge"] == 1 else "rs1, rs2"
        e["operanden"] = register + (", k" if e["konstante"] else "") + " -> rd"
    liste = sorted(eintraege, key=lambda e: (-e["gespart"], e["aufwandsstufe"], e["stufen"], e["name"]))

    def besser(a, b):
        x, y = (a["gespart"], -a["aufwandsstufe"], -a["stufen"]), (b["gespart"], -b["aufwandsstufe"], -b["stufen"])
        return x != y and all(i >= j for i, j in zip(x, y))

    for rang, e in enumerate(liste, 1):
        e["rang"] = rang
        e["optimal"] = "" if any(besser(a, e) for a in liste) else "ja"
        e["c_funktion"] = f"rd = {e['c']};"
        e["anteil_prozent"] = f"{100 * e['anteil']:.2f}"
    return liste


def graph_zeigen(name, start):
    """Datenflussgraph eines Hot Blocks als Text und als Graphviz-Datei."""
    _, bloecke = laden(name)
    for z, g, nach in bloecke:
        if z["start"] == start:
            break
    else:
        raise SystemExit(f"{hex(start)} ist kein Anfang eines Hot Blocks (siehe hot_blocks.txt)")

    def wert(v):
        if isinstance(v, int):
            return f"#{v + 1}"
        return f"{v[1]}(Eingang)" if v[0] == "in" else str(v[1])

    print(f"Block {z['start']:#x}-{z['ende']:#x}, {z['ausfuehrungen']} Ausführungen")
    print(f"{'Nr':>3}  {'PC':7} {'Befehl':26} {'liest von':34} wird gelesen von")
    dot = ["digraph block {",
           "  // Abstände: nodesep = nebeneinander, ranksep = untereinander (in Zoll)",
           "  graph [nodesep=1.0, ranksep=1.3, pad=0.6, fontname=monospace];",
           '  node  [shape=box, style=rounded, fontname=monospace, fontsize=16, margin="0.3,0.18"];',
           "  edge  [fontname=monospace, fontsize=13, arrowsize=0.9];", ""]
    kanten, quellen = [], []
    for i, b in enumerate(g.block):
        text = f"{b.name} {b.operanden.split('#')[0].split('<')[0].strip()}"
        liest = ", ".join(wert(v) for v in g.eingaenge[i] if not (isinstance(v, tuple) and v[0] == "k"))
        nutzer = [f"#{n + 1}" for n in sorted(g.nutzer[i])] + (["nach dem Block"] if i in g.ausserhalb else [])
        print(f"{i + 1:>3}  {b.pc:<#7x} {text:26} {liest:34} {', '.join(nutzer) or '-'}")
        dot.append(f'  n{i} [label="#{i + 1} {text}"];')
        for v in g.eingaenge[i]:
            if isinstance(v, int):
                kanten.append(f'  n{v} -> n{i} [label="  {g.wirkung[v].ziel}  "];')
            elif v[0] == "in":
                quellen.append(v[1])
                kanten.append(f'  "in_{v[1]}" -> n{i};')
    eingang = sorted({v[1] for w in g.eingaenge for v in w if isinstance(v, tuple) and v[0] == "in"})
    ziele = sorted({w.ziel for w in g.wirkung if w.ziel})
    print(f"\nEingänge von außen ({len(eingang)}): {', '.join(eingang)}")
    print(f"Beschrieben ({len(ziele)}): {', '.join(ziele)}")
    print(f"Nach dem Block noch gebraucht: {', '.join(sorted(set(ziele) & nach))}")
    pfad = k.ERGEBNISSE / name / f"graph_{start:x}.dot"
    # Eingänge von außen: je Register ein Knoten, alle gemeinsam in der obersten Reihe
    oben = [f'    "in_{r}" [label="{r}", shape=ellipse, style=filled, fillcolor=lightgrey];'
            for r in dict.fromkeys(quellen)]
    dot += ["", "  { rank=source;", *oben, "  }", "", *kanten, "}"]
    pfad.write_text("\n".join(dot) + "\n", encoding="utf-8")
    print(f"Graphviz-Datei: {pfad.relative_to(k.WURZEL)}")
