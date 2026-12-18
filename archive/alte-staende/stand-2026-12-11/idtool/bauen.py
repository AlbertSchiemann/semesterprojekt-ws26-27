"""Schritt 1: Embench kompilieren. Ergebnis: programme/<name>.elf"""
import os
import shutil
import subprocess

from . import konfig as k


def benchmarks():
    return sorted(p.name for p in (k.EMBENCH / "src").iterdir() if p.is_dir())


def bauen(cc=k.CC, cflags=k.CFLAGS, ldflags=k.LDFLAGS, ld=k.LD):
    # Alte Zwischendateien entfernen, damit ein Compilerwechsel alles neu baut.
    shutil.rmtree(k.BUILD, ignore_errors=True)
    subprocess.run(
        ["scons", f"-j{os.cpu_count()}", "--config-dir=examples/native/speed/", f"--build-dir={k.BUILD}",
         f"cc={cc}", f"ld={ld}", f"cflags={cflags}", f"ldflags={ldflags}",
         "user_libs=-lm", "gsf=1", "warmup_heat=1"],
        cwd=k.EMBENCH, check=True, stdout=subprocess.DEVNULL)
    version = subprocess.run([cc, "--version"], capture_output=True, text=True, check=True).stdout.splitlines()[0]
    k.PROGRAMME.mkdir(parents=True, exist_ok=True)
    for name in benchmarks():
        shutil.copy2(k.BUILD / "src" / name / name, k.PROGRAMME / f"{name}.elf")
    (k.PROGRAMME / "build_info.txt").write_text(
        f"Profil:   {k.PROFIL}\nCompiler: {cc}\nLinker:   {ld}\nVersion:  {version}\nCFLAGS:   {cflags}\nLDFLAGS:  {ldflags}\n", encoding="utf-8")
    print(f"{len(benchmarks())} Programme in {k.PROGRAMME}")
