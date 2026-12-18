"""Befehl "vergleich": je Programm Befehlszahl und Speedup aller ausgewerteten Profile."""
import csv

from . import konfig as k


def _werte(ordner):
    befehle = sum(int(z["anzahl"]) for z in csv.DictReader(open(ordner / "pc_histogramm.csv", encoding="utf-8")))
    liste = csv.DictReader(open(ordner / "liste.csv", encoding="utf-8"))
    speedup = max((float(z["speedup_zusammen"]) for z in liste if z["speedup_zusammen"]), default=1.0)
    return befehle, speedup


def zeigen():
    zeilen = []
    for profil in k.PROFILE:
        for liste in sorted((k.ablage(profil) / "ergebnisse").glob("*/liste.csv")):
            befehle, speedup = _werte(liste.parent)
            zeilen.append({"programm": liste.parent.name, "profil": profil, "befehle": befehle,
                           "speedup": f"{speedup:.3f}", "rest_mit_neuen_befehlen": round(befehle / speedup)})
    if not zeilen:
        raise SystemExit("Noch nichts ausgewertet. Zuerst: ./identifikation.py alles")
    zeilen.sort(key=lambda z: z["programm"])
    with open(k.WURZEL / "profile" / "vergleich.csv", "w", newline="", encoding="utf-8") as datei:
        schreiber = csv.DictWriter(datei, list(zeilen[0]), lineterminator="\n")
        schreiber.writeheader()
        schreiber.writerows(zeilen)
    profile = [p for p in k.PROFILE if any(z["profil"] == p for z in zeilen)]
    werte = {(z["programm"], z["profil"]): z for z in zeilen}
    print("Ausgeführte Befehle / Speedup mit bis zu 4 neuen Befehlen\n")
    print(f"{'Programm':15}" + "".join(f"{p:>18}" for p in profile))
    for name in sorted({z["programm"] for z in zeilen}):
        print(f"{name:15}" + "".join(
            f"{z['befehle']:>11} {z['speedup']:>6}" if (z := werte.get((name, p))) else f"{'-':>18}" for p in profile))
    print(f"\nAuch als Tabelle: {k.WURZEL / 'profile' / 'vergleich.csv'}")
