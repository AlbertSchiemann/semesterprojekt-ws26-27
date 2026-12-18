#!/usr/bin/env python3
"""Identifikations-Tool

  ./identifikation.py pruefen                sind alle Werkzeuge vorhanden?
  ./identifikation.py compiler               aktuelles Profil und alle Profile anzeigen
  ./identifikation.py compiler NAME          Profil dauerhaft wählen, z. B. gcc1610 oder gcc1610zb
  ./identifikation.py vergleich              alle ausgewerteten Profile nebeneinander
  ./identifikation.py liste                  welche Programme gibt es?
  ./identifikation.py bauen                  Embench kompilieren
  ./identifikation.py trace   [NAME ...]     in Spike ausführen, Trace speichern
  ./identifikation.py analyse [NAME ...]     Histogramme und Hot Blocks (CSV)
  ./identifikation.py alles   [NAME ...]     alles nacheinander, inkl. Liste und Verilog
  ./identifikation.py graph NAME ADRESSE     Datenflussgraph eines Hot Blocks, z. B. 0x1038a
  ./identifikation.py kandidaten [NAME ...]  nur Liste und Verilog neu erzeugen
  ./identifikation.py arise NAME [NAME ...]  zum Vergleich ARISE ausführen und prüfen (optional)

Ohne NAME werden alle Programme in programme/ bearbeitet.
Statt eines Namens geht auch der Pfad zu einem eigenen RV32-ELF.
"""
import argparse
import shutil
import sys
from concurrent.futures import ProcessPoolExecutor
from functools import partial
from pathlib import Path

from idtool import arise, bauen, bericht, compiler, kandidaten, konfig, muster, trace, vergleich


def programm(angabe):
    """Name oder Pfad -> (Name, ELF-Datei)."""
    pfad = Path(angabe)
    if not pfad.is_file():
        pfad = konfig.PROGRAMME / f"{angabe}.elf"
    if not pfad.is_file():
        sys.exit(f"Programm nicht gefunden: {angabe}\n"
                 "Namen anzeigen: ./identifikation.py liste (vorher einmal: ./identifikation.py bauen)")
    return pfad.name.removesuffix(".elf"), pfad.resolve()


def pruefen():
    """Zeigt je Werkzeug, ob es gefunden wird. Rückgabe 0, wenn alles da ist."""
    werkzeuge = {"Compiler": konfig.CC, "objdump": konfig.OBJDUMP, "addr2line": konfig.ADDR2LINE,
                 "Spike": konfig.SPIKE, "Proxy-Kernel": konfig.PK, "scons": "scons"}
    fehlt = 0
    for titel, pfad in werkzeuge.items():
        da = Path(pfad).is_file() or shutil.which(pfad)
        fehlt += not da
        print(f"{'OK   ' if da else 'FEHLT'}  {titel:13} {pfad}")
    print("Optional, nur für den Schritt arise:")
    for zeile in arise.fehlt() or ["alles vorhanden"]:
        print(f"       {zeile}")
    return 1 if fehlt else 0


def liste():
    namen = sorted(x.stem for x in konfig.PROGRAMME.glob("*.elf"))
    if not namen:
        print("Noch keine Programme. Zuerst: ./identifikation.py bauen")
    for name in namen:
        stand = "ausgewertet" if (konfig.ERGEBNISSE / name / "hot_blocks.csv").is_file() else "noch offen"
        print(f"{name:16} {stand}")


def veraltete_entfernen(name):
    """Nach neuem Trace oder neuer Auswertung passen Kandidaten, Graphen und ARISE-Ergebnisse
    nicht mehr dazu. Nur diese vom Tool selbst erzeugten Dateien werden gelöscht."""
    ordner = konfig.ERGEBNISSE / name
    namen = ("kandidaten.csv", "liste.csv", "befehle.v", "befehle_tb.v", "befehle.c")
    for datei in [*(ordner / n for n in namen), *ordner.glob("graph_*.dot")]:
        datei.unlink(missing_ok=True)
    shutil.rmtree(ordner / "arise", ignore_errors=True)


def bearbeiten(schritt, optionen, eintrag):
    name, elf = eintrag
    if schritt == "analyse" and not (konfig.TRACES / f"{name}.trace.gz").is_file():
        return f"{name:16} kein Trace vorhanden, zuerst: ./identifikation.py alles {name}"
    if schritt in ("trace", "alles"):
        trace.aufzeichnen(name, elf)
        veraltete_entfernen(name)
    if schritt == "trace":
        return f"{name:16} Trace gespeichert"
    gesamt, top = bericht.analysieren(name)
    veraltete_entfernen(name)
    if schritt == "alles":
        return kandidaten.schreiben(name, **optionen)
    return f"{name:16} {gesamt:>10} Befehle, schwerster Block {100 * top:.2f} %"


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument("schritt", choices=["pruefen", "compiler", "vergleich", "liste", "bauen", "trace", "analyse", "alles", "graph", "kandidaten", "arise"])
    p.add_argument("namen", nargs="*")
    p.add_argument("--cc", help="anderer Compiler einmalig für bauen/alles")
    p.add_argument("--cflags", default=konfig.CFLAGS)
    p.add_argument("--ldflags", default=konfig.LDFLAGS)
    p.add_argument("--max-groesse", type=int, default=muster.MAX_GROESSE, help="Befehle je Muster")
    p.add_argument("--feste-konstanten", action="store_true", help="keine wählbare Konstante k")
    p.add_argument("--befehle", type=int, default=4, help="neue Befehle in der gemeinsamen Auswertung")
    p.add_argument("--schwelle", type=float, default=100 * konfig.SCHWELLE, help="Liste: Mindestersparnis in Prozent")
    p.add_argument("-j", "--jobs", type=int, default=4, help="Programme gleichzeitig")
    if len(sys.argv) == 1:
        p.print_help()
        return
    a = p.parse_args()
    optionen = dict(max_groesse=a.max_groesse, anzahl=a.befehle, konstanten=not a.feste_konstanten,
                    schwelle=a.schwelle / 100)

    if a.schritt == "pruefen":
        sys.exit(pruefen())
    if a.schritt == "compiler":
        if len(a.namen) > 1:
            sys.exit("Aufruf: ./identifikation.py compiler [NAME]")
        return compiler.waehlen(a.namen[0]) if a.namen else compiler.anzeigen()
    if a.schritt == "vergleich":
        return vergleich.zeigen()
    if a.schritt == "liste":
        return liste()
    if a.schritt == "arise":
        if not a.namen:
            sys.exit("Aufruf: ./identifikation.py arise NAME")
        if arise.fehlt():
            sys.exit("Für ARISE fehlt:\n  " + "\n  ".join(arise.fehlt()))
        for name, elf in map(programm, a.namen):
            if not (konfig.TRACES / f"{name}.trace.gz").is_file():
                sys.exit(f"Erst ausführen: ./identifikation.py alles {name}")
            print(arise.vergleichen(name, elf, a.max_groesse), flush=True)
        return
    if a.schritt == "graph":
        if len(a.namen) != 2:
            sys.exit("Aufruf: ./identifikation.py graph NAME ADRESSE")
        return kandidaten.graph_zeigen(a.namen[0], int(a.namen[1], 16))
    if a.schritt == "kandidaten":
        namen = a.namen or sorted(x.parent.name for x in konfig.ERGEBNISSE.glob("*/hot_blocks.csv"))
        fehlt = [n for n in namen if not (konfig.TRACES / f"{n}.trace.gz").is_file()]
        if fehlt:
            sys.exit(f"Erst ausführen: ./identifikation.py alles {' '.join(fehlt)}")
        with ProcessPoolExecutor(a.jobs) as pool:
            for meldung in pool.map(partial(kandidaten.schreiben, **optionen), namen):
                print(meldung, flush=True)
        return
    if a.schritt == "bauen" or (a.schritt == "alles" and not a.namen):
        bauen.bauen(a.cc or konfig.CC, a.cflags, a.ldflags, a.cc or konfig.LD)
        if a.schritt == "bauen":
            return
    elif warnung := compiler.veraltet():
        print(warnung)
    namen = a.namen or sorted(x.stem for x in konfig.PROGRAMME.glob("*.elf"))
    if not namen:
        sys.exit("Keine Programme. Zuerst: ./identifikation.py bauen")
    with ProcessPoolExecutor(a.jobs) as pool:
        for meldung in pool.map(partial(bearbeiten, a.schritt, optionen), [programm(n) for n in namen]):
            print(meldung)


if __name__ == "__main__":
    main()
