"""Kandidaten als übersetzbare C-Funktionen (befehle.c), passend zu den Verilog-Modulen."""
import re

# Hilfsfunktionen für Operationen, die C nicht direkt kennt; nur benutzte werden geschrieben.
HILFEN = {
    "ror32": "(uint32_t a, uint32_t b) { return (a >> (b & 31)) | (a << ((32 - (b & 31)) & 31)); }",
    "rol32": "(uint32_t a, uint32_t b) { return (a << (b & 31)) | (a >> ((32 - (b & 31)) & 31)); }",
    "max_s": "(uint32_t a, uint32_t b) { return (int32_t)a > (int32_t)b ? a : b; }",
    "min_s": "(uint32_t a, uint32_t b) { return (int32_t)a < (int32_t)b ? a : b; }",
    "max_u": "(uint32_t a, uint32_t b) { return a > b ? a : b; }",
    "min_u": "(uint32_t a, uint32_t b) { return a < b ? a : b; }",
    "clz32": "(uint32_t a) { uint32_t n = 0; while (n < 32 && !(a >> (31 - n) & 1)) n++; return n; }",
    "ctz32": "(uint32_t a) { uint32_t n = 0; while (n < 32 && !(a >> n & 1)) n++; return n; }",
    "cpop32": "(uint32_t a) { uint32_t n = 0; for (; a; a >>= 1) n += a & 1; return n; }",
    "rev8": "(uint32_t a) { return a << 24 | (a & 0xff00) << 8 | (a >> 8 & 0xff00) | a >> 24; }",
    "orc_b": "(uint32_t a) { uint32_t r = 0; for (int s = 0; s < 32; s += 8) "
             "if (a >> s & 0xff) r |= 0xffu << s; return r; }",
}


def name(programm, eintrag):
    """Gleicher Name wie das Verilog-Modul."""
    text = f"{programm}_{eintrag['name']}".replace("-", "_").replace(".", "_")
    return text if text[0].isalpha() else "p_" + text


def schreiben(ordner, programm, eintraege):
    datei = ordner / "befehle.c"
    datei.unlink(missing_ok=True)
    if not eintraege:
        return
    funktionen = []
    for e in eintraege:
        parameter = [f"uint32_t rs{n}" for n in range(1, e["eingaenge"] + 1)] + (["uint32_t k"] if e["konstante"] else [])
        kommentar = f"// ersetzt: {e['folge']}" + (f"   k = {e['konstante']}" if e["konstante"] else "")
        funktionen.append(f"{kommentar}\nuint32_t {name(programm, e)}({', '.join(parameter)}) {{\n"
                          f"    return {e['c']};\n}}")
    text = "\n".join(funktionen)
    hilfen = [f"static inline uint32_t {n}{rumpf}" for n, rumpf in HILFEN.items() if re.search(rf"\b{n}\(", text)]
    datei.write_text("\n\n".join(["#include <stdint.h>", *(["\n".join(hilfen)] if hilfen else []), *funktionen]) + "\n",
                     encoding="utf-8")
