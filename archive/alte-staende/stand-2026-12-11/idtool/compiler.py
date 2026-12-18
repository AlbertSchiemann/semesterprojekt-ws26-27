"""Befehl "compiler": anzeigen, womit gebaut wird, und die Einstellung dauerhaft ändern."""
import json
import subprocess
import tempfile
from pathlib import Path

from . import konfig as k


def version(cc):
    try:
        aus = subprocess.run([cc, "--version"], capture_output=True, text=True, check=True).stdout
    except (OSError, subprocess.CalledProcessError):
        return None
    return aus.splitlines()[0]


def probe(profil):
    """Übersetzt und linkt ein kleines Programm mit dem Profil. Rückgabe: Fehlertext oder None."""
    p = k.PROFILE[profil]
    arch = [*p["zusatz"].split(), f"-march={p['isa']}", "-mabi=ilp32d"]
    for cc in (p["cc"], p["ld"]):
        if not version(cc):
            return f"nicht gefunden: {cc}"
    with tempfile.TemporaryDirectory() as ordner:
        quelle, objekt = Path(ordner) / "probe.c", f"{ordner}/probe.o"
        quelle.write_text("#include <string.h>\n#include <math.h>\nvolatile char a[64]; volatile double d;\n"
                          "int main(void){memset((void *)a, 0, 64); d = sqrt(d); return 0;}\n")
        for befehl in ([p["cc"], *arch, "-O2", "-std=gnu17", "-c", str(quelle), "-o", objekt],
                       [p["ld"], *arch, objekt, "-o", f"{ordner}/probe.elf", "-lm"]):
            lauf = subprocess.run(befehl, capture_output=True, text=True)
            if lauf.returncode:
                return "\n".join(lauf.stderr.strip().splitlines()[:3])
    return None


def gebaut_mit():
    """(Compiler, Version) laut programme/build_info.txt, oder None."""
    datei = k.PROGRAMME / "build_info.txt"
    if not datei.is_file():
        return None
    info = dict(z.split(":", 1) for z in datei.read_text(encoding="utf-8").splitlines())
    return info["Compiler"].strip(), info["Version"].strip()


def veraltet():
    """Warntext, wenn die vorhandenen Programme mit einem anderen Compiler gebaut wurden."""
    alt = gebaut_mit()
    if alt and alt != (k.CC, version(k.CC)):
        return (f"ACHTUNG: Die Programme in {k.PROGRAMME} wurden mit {alt[1]} ({alt[0]}) gebaut,\n"
                f"eingestellt ist {k.CC}. Neu bauen: ./identifikation.py alles")
    return None


def anzeigen():
    print(f"Profil:    {k.PROFIL}\nCompiler:  {k.CC}\nVersion:   {version(k.CC) or 'NICHT GEFUNDEN'}")
    print(f"-march:    {k.ISA}\nAblage:    {k.ABLAGE}")
    if warnung := veraltet():
        print(warnung)
    print(f"\n  {'Profil':12} {'-march':28} {'nutzbar':8} ausgewertet")
    for name, p in k.PROFILE.items():
        anzahl = len(list((k.ablage(name) / "ergebnisse").glob("*/liste.csv")))
        print(f"{'*' if name == k.PROFIL else ' '} {name:12} {p['isa']:28} {'ja' if not probe(name) else 'NEIN':8} "
              f"{anzahl} Programme")


def waehlen(profil):
    """Prüft das Profil und speichert es in einstellungen.json."""
    if profil not in k.PROFILE:
        raise SystemExit(f"Unbekanntes Profil {profil}, möglich: {', '.join(k.PROFILE)}")
    if fehler := probe(profil):
        raise SystemExit(f"Nicht gespeichert: {profil} kann das Probeprogramm nicht übersetzen:\n{fehler}")
    k.EINSTELLUNGEN.write_text(json.dumps({"profil": profil}) + "\n", encoding="utf-8")
    print(f"Profil {profil} gespeichert. Ergebnisse liegen in {k.ablage(profil) / 'ergebnisse'}")
    if not list((k.ablage(profil) / "ergebnisse").glob("*/liste.csv")):
        print("Noch nicht ausgewertet. Jetzt ausführen: ./identifikation.py alles")
