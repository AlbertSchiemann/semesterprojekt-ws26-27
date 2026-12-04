"""Prüft die Treffer, auf denen die ARISE-Zahlen beruhen. Ruft ARISE unverändert von außen auf
und untersucht jeden Treffer mit dem Datenflussgraphen des Identifikations-Tools.

Aufruf (aus Identifikations-Tool/):
  PYTHONPATH=.:../extern/ROT/analysis <python mit numpy, matplotlib, bitstring, tikzplotlib> \
      vergleich_arise/pruefe_arise.py aha-mont64
"""
import sys
from collections import Counter

import generator as g                      # ARISE
import static
from tools import parse_utils
from model import instruction_model as im

from idtool import datenfluss, disassembly, histogramm, hotblocks, konfig, lebendig

name = sys.argv[1]
asm = konfig.WURZEL / "vergleich_arise" / name / f"{name}.etiss_asm"
ign = {"mnemonic": im.load + im.store + g.ignore, "opcode": 0x80000000}
befehle = parse_utils.parse_file(str(asm), static.parse_line, ign).instructions

eigene, ziele = disassembly.einlesen(konfig.ERGEBNISSE / name / "programm.objdump")
pcs, _ = histogramm.zaehlen(name)
lebt = lebendig.analysiere(eigene)
block_von = {}                             # pc -> (Graph, Nummer im Block)
for block in hotblocks.basic_blocks(eigene, ziele, pcs):
    graph = datenfluss.Graph(block, lebt[block[-1].pc])
    for i, b in enumerate(block):
        block_von[b.pc] = (graph, i)


def urteil(adressen):
    """Ist dieser Treffer als EIN Befehl mit 2 Eingängen und 1 Ergebnis möglich?"""
    orte = [block_von.get(a) for a in adressen]
    if None in orte:
        return "nie ausgeführt"
    graph = orte[0][0]
    if any(o[0] is not graph for o in orte):
        return "über Blockgrenze"
    m = frozenset(o[1] for o in orte)
    start, rest = {min(m)}, set(m)
    for i in sorted(m)[1:]:
        if any(isinstance(v, int) and v in m for v in graph.eingaenge[i]):
            start.add(i)
    if len(start) != len(m):
        return "kein Datenfluss"
    if len(graph.externe_eingaenge(m)) > 2:
        return "mehr als 2 Eingänge"
    aus = graph.ausgaenge(m)
    if len(aus) != 1:
        return "mehr als 1 Ergebnis"
    if graph.reihenfolge([(m, aus[0])]) is None:
        return "nicht umsortierbar"
    return "gültig"


gesamt = sum(pcs.values())
for vorlage in (["srli", "add"], ["slli", "add"], ["add", "add"], ["or", "or"], ["addi", "sltu", "add"]):
    muster = g.InstFusion(g.Format(g.BitWitdth.FULL, 9, []))
    muster.template = vorlage
    arise, je_urteil, beispiele = 0.0, Counter(), {}
    for start, inst in enumerate(befehle):
        if inst.get_base_mnemonic() != vorlage[0] or start + len(vorlage) > len(befehle):
            continue
        passt, treffer, _ = g.match_pattern(befehle, muster, start)
        if not passt or len(treffer) != len(vorlage):
            continue
        adressen = [t.get_address() for t in treffer]
        wert = sum(pcs[a] for a in adressen) / len(adressen) * (len(vorlage) - 1)
        arise += wert
        u = urteil(adressen)
        je_urteil[u] += wert
        if wert > beispiele.get(u, (-1,))[0]:
            beispiele[u] = (wert, " + ".join(f"{a:#x}" for a in adressen))
    print(f"{'_'.join(vorlage):14} ARISE-Summe {arise:9.0f} = {100 * arise / gesamt:5.2f} %")
    for u, wert in je_urteil.most_common():
        print(f"      {u:20} {wert:9.0f} ({100 * wert / arise:4.1f} %)   z. B. {beispiele[u][1]}")
