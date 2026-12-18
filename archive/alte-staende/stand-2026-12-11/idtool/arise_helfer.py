"""Läuft mit dem Python von ARISE (nicht mit unserem) und ruft ARISE unverändert von außen auf.
Liest ARISEs Musterliste und schreibt, an welchen Befehlen jedes Muster gezählt wird.

Aufruf: python arise_helfer.py eingabe.etiss_asm arise_ausgabe.txt treffer.json
"""
import json
import re
import sys

import generator as g                      # ARISE
import static
from tools import parse_utils
from model import instruction_model as im

asm, ausgabe, ziel = sys.argv[1:4]
ign = {"mnemonic": im.load + im.store + g.ignore, "opcode": 0x80000000}
befehle = parse_utils.parse_file(asm, static.parse_line, ign).instructions

# Nur die 32-Bit-Befehle: ARISE bildet für 48 Bit eigene Muster mit anderen Konstantenbreiten.
zeile = re.compile(r"^\d+ : 32\.(\S+?)_\(in: (\d+)\)_\(out: \d+\)_\(imms: (\d+)\) :\s+([\d.]+)")
muster = {}
for text in open(ausgabe):
    if m := zeile.match(text):
        muster[m[1]] = {"muster": m[1], "eingaenge": int(m[2]), "konstanten": int(m[3]), "arise_gewinn": float(m[4])}

# ARISEs Muster mit seinen eigenen Funktionen neu bilden (wie in generator.main), denn nur sie
# kennen die erlaubte Breite der Konstanten, die beim Zählen geprüft wird.
neu = g.greedy_inst_gen(befehle, g.BitWitdth.FULL, g.BASE_OP_LEN + g.CUST_OP_LEN, ignore_mem=True, one_imm=True)
objekte = {objekt.get_name(): objekt for objekt in g.merge_patterns(neu)}

for eintrag in muster.values():
    vorlage = eintrag["muster"].split("_")
    probe = objekte[eintrag["muster"]]
    treffer = []
    for start, befehl in enumerate(befehle):
        if befehl.get_base_mnemonic() != vorlage[0] or start + len(vorlage) > len(befehle):
            continue
        passt, gefunden, konstantenbits = g.match_pattern(befehle, probe, start)
        if passt and konstantenbits <= sum(probe.format.imm_widths):
            treffer.append([b.get_address() for b in gefunden])
    eintrag["treffer"] = treffer

json.dump(list(muster.values()), open(ziel, "w"))
