"""Schritt 2: Programm in Spike ausführen und den Trace gepackt speichern."""
import gzip
import subprocess

from . import disassembly
from . import konfig as k


def aufzeichnen(name, elf, isa=k.ISA):
    """Behält nur Befehle, deren Adresse im Disassembly des Programms steht
    (also ohne Spike-BootROM und Proxy-Kernel), unabhängig vom Compiler."""
    ordner = k.ERGEBNISSE / name
    ordner.mkdir(parents=True, exist_ok=True)
    k.TRACES.mkdir(parents=True, exist_ok=True)
    objdump = ordner / "programm.objdump"
    disassembly.erzeugen(elf, objdump)
    eigene = {f"0x{b.pc:08x}".encode() for b in disassembly.einlesen(objdump)[0]}

    ziel = k.TRACES / f"{name}.trace.gz"
    # spike -l schreibt jeden ausgeführten Befehl auf stderr.
    prozess = subprocess.Popen([k.SPIKE, "-l", f"--isa={isa}", k.PK, str(elf)],
                               stdout=subprocess.DEVNULL, stderr=subprocess.PIPE)
    with gzip.open(ziel, "wb", compresslevel=1) as datei:
        for zeile in prozess.stderr:
            teile = zeile.split(None, 3)
            if len(teile) > 3 and teile[0] == b"core" and teile[2] in eigene:
                datei.write(zeile)
    if prozess.wait() != 0:
        ziel.unlink()
        raise RuntimeError(f"{name}: Spike endete mit Code {prozess.returncode}")
