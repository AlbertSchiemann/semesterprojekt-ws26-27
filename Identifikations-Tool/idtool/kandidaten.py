"""Kandidaten für ein Programm: Muster in allen Hot Blocks suchen, bewerten, prüfen."""
from . import bericht, datenfluss, disassembly, histogramm, hotblocks, lebendig, muster, pruefung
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


def suchen(name, max_groesse):
    gesamt, bloecke = laden(name)
    arten = {}                                    # Schlüssel -> {Blocknummer: [Treffer]}
    for nr, (_, graph, _) in enumerate(bloecke):
        for t in muster.suchen(graph, max_groesse):
            arten.setdefault(t.schluessel, {}).setdefault(nr, []).append(t)

    liste = []
    for schluessel, je_block in arten.items():
        gespart, stellen, gewaehlt = 0, 0, {}
        for nr, treffer in je_block.items():
            z, graph, _ = bloecke[nr]
            auswahl = waehlen(graph, sorted(treffer, key=lambda t: (-len(t.muster), sorted(t.muster))), [])
            gewaehlt[nr] = auswahl
            gespart += z["ausfuehrungen"] * sum(len(t.muster) - 1 for t in auswahl)
            stellen += len(auswahl)
        nr, erste = next(iter(gewaehlt.items()))
        graph, t = bloecke[nr][1], erste[0]
        klasse, tiefe = muster.aufwand(graph, t)
        liste.append({"schluessel": schluessel, "gespart": gespart, "stellen": stellen, "gewaehlt": gewaehlt,
                      "eingaenge": len(t.eingaenge), "befehle": len(t.muster), "c": muster.als_c(graph, t),
                      "aufwand": klasse, "stufen": tiefe,
                      "folge": " ".join(graph.block[i].name for i in sorted(t.muster)),
                      "pcs": " ".join(hex(graph.block[i].pc) for i in sorted(t.muster))})
    # Bei gleichem Gewinn zuerst das Muster mit weniger Stufen.
    liste.sort(key=lambda e: (-e["gespart"], e["stufen"], e["c"]))
    return gesamt, bloecke, liste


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


def schreiben(name, max_groesse=muster.MAX_GROESSE, anzahl=4):
    gesamt, bloecke, liste = suchen(name, max_groesse)
    ordner = k.ERGEBNISSE / name
    zeilen = []
    for rang, e in enumerate(liste, 1):
        zeilen.append({**e, "name": f"k{rang}", "anteil": e["gespart"] / gesamt,
                       "speedup": gesamt / (gesamt - e["gespart"])})
    bericht.csv_schreiben(ordner / "kandidaten.csv", zeilen,
                          ["name", "eingaenge", "c", "befehle", "stellen", "gespart", "anteil", "speedup",
                           "aufwand", "stufen", "folge", "pcs"])
    kombi, geprueft, fehler = kombinieren(gesamt, bloecke, zeilen, anzahl)
    if fehler:
        raise RuntimeError(f"{name}: Gegenprobe in {fehler} Block/Blöcken fehlgeschlagen")

    def operanden(n):
        return "rs1 → rd" if n == 1 else "rs1, rs2 → rd"

    kopf = ["Name", "Operanden", "Funktion in C", "Erwarteter Gewinn", "ersetzt", "Stellen", "Aufwand (Stufen)"]
    tabelle = [(f"`{e['name']}`", operanden(e["eingaenge"]), "`rd = " + e["c"].replace("|", "\\|") + ";`",
                f"Speedup {e['speedup']:.3f} ({bericht.prozent(e['anteil'])} weniger Befehle)",
                f"{e['befehle']} → 1", e["stellen"], f"{e['aufwand']} ({e['stufen']})") for e in zeilen[:10]]
    summe, schritte = 0, []
    for e, gewinn in kombi:
        summe += gewinn
        schritte.append((f"`{e['name']}`", "`rd = " + e["c"].replace("|", "\\|") + ";`", bericht.zahl(gewinn), bericht.zahl(summe),
                         f"{gesamt / (gesamt - summe):.3f}"))
    (ordner / "kandidaten.md").write_text("\n\n".join([
        f"# Kandidaten: {name}",
        "Automatisch erzeugt vom Identifikations-Tool.",
        f"Grundlage: {bericht.zahl(gesamt)} ausgeführte Befehle, {len(bloecke)} Hot Blocks, Muster bis "
        f"{max_groesse} Befehle. Annahme: 1 Takt je Befehl. Speedup = N / (N − gesparte Befehle).",
        "## Beste 10, jeder für sich (nicht addieren)",
        bericht.tabelle(kopf, tabelle),
        "`rs1`, `rs2` sind `uint32_t`. Alle Muster: `kandidaten.csv`.",
        f"## Zusammen (höchstens {anzahl} neue Befehle, ohne Doppelzählung)",
        bericht.tabelle(["Name", "Funktion in C", "zusätzlich gespart", "Summe", "Speedup"], schritte),
        f"Gegenprobe: {geprueft} veränderte Blöcke mit je 200 Zufallsbelegungen gegen das Original, "
        f"{fehler} Abweichungen.",
    ]) + "\n", encoding="utf-8")
    best = f"Speedup zusammen {gesamt / (gesamt - summe):.3f}" if kombi else "kein Kandidat"
    return f"{name:16} {len(liste):5} Muster, {best}, {geprueft} Blöcke geprüft"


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
    dot = ["digraph block {", "  node [shape=box, fontname=monospace];"]
    for i, b in enumerate(g.block):
        text = f"{b.name} {b.operanden.split('#')[0].split('<')[0].strip()}"
        liest = ", ".join(wert(v) for v in g.eingaenge[i] if not (isinstance(v, tuple) and v[0] == "k"))
        nutzer = [f"#{n + 1}" for n in sorted(g.nutzer[i])] + (["nach dem Block"] if i in g.ausserhalb else [])
        print(f"{i + 1:>3}  {b.pc:<#7x} {text:26} {liest:34} {', '.join(nutzer) or '-'}")
        dot.append(f'  n{i} [label="#{i + 1} {text}"];')
        for v in g.eingaenge[i]:
            if isinstance(v, int):
                dot.append(f'  n{v} -> n{i} [label="{g.wirkung[v].ziel}"];')
            elif v[0] == "in":
                dot.append(f'  "{v[1]}" [shape=ellipse]; "{v[1]}" -> n{i};')
    eingang = sorted({v[1] for w in g.eingaenge for v in w if isinstance(v, tuple) and v[0] == "in"})
    ziele = sorted({w.ziel for w in g.wirkung if w.ziel})
    print(f"\nEingänge von außen ({len(eingang)}): {', '.join(eingang)}")
    print(f"Beschrieben ({len(ziele)}): {', '.join(ziele)}")
    print(f"Nach dem Block noch gebraucht: {', '.join(sorted(set(ziele) & nach))}")
    pfad = k.ERGEBNISSE / name / f"graph_{start:x}.dot"
    pfad.write_text("\n".join([*dot, "}"]) + "\n", encoding="utf-8")
    print(f"Graphviz-Datei: {pfad.relative_to(k.WURZEL)}")
