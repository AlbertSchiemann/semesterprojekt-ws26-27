"""Kandidaten als Verilog: je Befehl ein Modul (befehle.v) und eine Testbench (befehle_tb.v).

Die Sollwerte der Testbench werden aus den ORIGINALBEFEHLEN berechnet (muster.auswerten),
nicht aus dem erzeugten Verilog-Text. So prüft die Simulation die Übersetzung.
"""
import re

from . import familien, muster, rv32

ZWEI = {"add": "+", "sub": "-", "and": "&", "or": "|", "xor": "^", "mul": "*"}
# Hilfsfunktionen; in ein Modul kommen nur die, die es benutzt.
FUNKTIONEN = {
    "f_ror": "input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]}));",
    "f_rol": "input [31:0] a, b; f_rol = (a << b[4:0]) | (a >> (6'd32 - {1'b0, b[4:0]}));",
    "f_max": "input [31:0] a, b; f_max = ($signed(a) > $signed(b)) ? a : b;",
    "f_min": "input [31:0] a, b; f_min = ($signed(a) < $signed(b)) ? a : b;",
    "f_maxu": "input [31:0] a, b; f_maxu = (a > b) ? a : b;",
    "f_minu": "input [31:0] a, b; f_minu = (a < b) ? a : b;",
    "f_mulh": "input [31:0] a, b; reg signed [63:0] p; begin p = $signed(a) * $signed(b); f_mulh = p[63:32]; end",
    "f_mulhsu": "input [31:0] a, b; reg signed [63:0] p; begin p = $signed(a) * $signed({1'b0, b}); "
                "f_mulhsu = p[63:32]; end",
    "f_mulhu": "input [31:0] a, b; reg [63:0] p; begin p = {32'd0, a} * {32'd0, b}; f_mulhu = p[63:32]; end",
    "f_sextb": "input [31:0] a; f_sextb = {{24{a[7]}}, a[7:0]};",
    "f_sexth": "input [31:0] a; f_sexth = {{16{a[15]}}, a[15:0]};",
    "f_clz": "input [31:0] a; integer i; begin f_clz = 32; for (i = 0; i < 32; i = i + 1) "
             "if (a[i]) f_clz = 31 - i; end",
    "f_ctz": "input [31:0] a; integer i; begin f_ctz = 32; for (i = 31; i >= 0; i = i - 1) "
             "if (a[i]) f_ctz = i; end",
    "f_cpop": "input [31:0] a; integer i; begin f_cpop = 0; for (i = 0; i < 32; i = i + 1) "
              "f_cpop = f_cpop + a[i]; end",
    "f_rev8": "input [31:0] a; f_rev8 = {a[7:0], a[15:8], a[23:16], a[31:24]};",
    "f_orcb": "input [31:0] a; f_orcb = {{8{|a[31:24]}}, {8{|a[23:16]}}, {8{|a[15:8]}}, {8{|a[7:0]}}};",
}


def _operand(text):
    if text == "k":
        return "kk"
    if text == "(32 - k)":
        return "(32'd32 - kk)"
    if m := re.fullmatch(r"\(?(-?\d+)\)?", text):
        return f"32'h{int(m[1]) & rv32.M:08x}"
    return text


def formel(name, operanden):
    """Ein RV32-Befehl als Verilog-Ausdruck (alle Werte 32 Bit)."""
    n = rv32.REGISTER_KONSTANTE.get(name, name)
    a = [_operand(x) for x in operanden]
    x, y = a[0], a[-1]
    if n in ZWEI:
        return f"({x} {ZWEI[n]} {y})"
    if n in ("sll", "srl"):
        return f"({x} {'<<' if n == 'sll' else '>>'} ({y} & 32'd31))"
    if n == "sra":
        return f"$unsigned($signed({x}) >>> ({y} & 32'd31))"
    if n in ("sh1add", "sh2add", "sh3add"):
        return f"(({x} << {n[2]}) + {y})"
    if n in ("ror", "rol", "max", "min", "maxu", "minu", "mulh", "mulhsu", "mulhu"):
        return f"f_{n}({x}, {y})"
    if n in ("sext.b", "sext.h", "clz", "ctz", "cpop", "rev8", "orc.b"):
        return f"f_{n.replace('.', '')}({x})"
    bit = f"(32'd1 << ({y} & 32'd31))"
    return {"andn": f"({x} & ~{y})", "orn": f"({x} | ~{y})", "xnor": f"(~({x} ^ {y}))",
            "bclr": f"({x} & ~{bit})", "binv": f"({x} ^ {bit})", "bset": f"({x} | {bit})",
            "bext": f"(({x} >> ({y} & 32'd31)) & 32'd1)",
            "slt": f"{{31'd0, $signed({x}) < $signed({y})}}", "sltu": f"{{31'd0, {x} < {y}}}",
            "neg": f"(32'd0 - {x})", "not": f"(~{x})",
            "seqz": f"{{31'd0, {x} == 32'd0}}", "snez": f"{{31'd0, {x} != 32'd0}}",
            "sltz": f"{{31'd0, $signed({x}) < 32'sd0}}", "sgtz": f"{{31'd0, $signed({x}) > 32'sd0}}",
            "zext.b": f"({x} & 32'h000000ff)", "zext.h": f"({x} & 32'h0000ffff)"}[n]


def ausdruck(eintrag, bloecke):
    """Verilog-Ausdruck für die rechte Seite von rd."""
    if f := eintrag.get("familie"):
        return familien.als_c(f["gestalt"], f["texte"], formel)
    nr, treffer = next(iter(eintrag["gewaehlt"].items()))
    return muster.als_c(bloecke[nr][1], treffer[0], formel)


def _faelle(eintrag, bloecke):
    """(k oder None, Eingangswerte, Sollwert), gerechnet mit den Originalbefehlen."""
    if f := eintrag.get("familie"):
        je_k = {k: (graph, t, z[3]) for k, graph, t, z in f["beispiele"]}
        quellen = [(k, *v) for k, v in sorted(je_k.items())]
    else:
        nr, treffer = next(iter(eintrag["gewaehlt"].items()))
        quellen = [(None, bloecke[nr][1], treffer[0], treffer[0].eingaenge)]
    for k, graph, t, eingaenge in quellen:
        for werte in muster.TESTWERTE[::5]:
            belegung = dict(zip(eingaenge, werte))
            yield k, werte[:len(eingaenge)], muster.auswerten(graph, t.muster, t.ausgang, belegung)


def schreiben(ordner, programm, eintraege, bloecke):
    """Schreibt befehle.v und befehle_tb.v für die Einträge der Liste."""
    for datei in ("befehle.v", "befehle_tb.v"):
        (ordner / datei).unlink(missing_ok=True)
    if not eintraege:
        return
    module, signale, tests, anzahl = [], [], [], 0
    for e in eintraege:
        modul = f"{programm}_{e['name']}".replace("-", "_").replace(".", "_")
        if not modul[0].isalpha():
            modul = "p_" + modul
        rechts = ausdruck(e, bloecke)
        register = [f"rs{n}" for n in range(1, e["eingaenge"] + 1)]
        f = e.get("familie")
        ports = [f"input  [31:0] {r}" for r in register]
        innen = []
        if f:
            b = f["bits"]
            ports.append(f"input  [{b - 1}:0]  k")
            fuell = "1'b0" if f["ist_weite"] else f"k[{b - 1}]"
            innen.append(f"  wire [31:0] kk = {{{{{32 - b}{{{fuell}}}}}, k}};")
        innen += [f"  function [31:0] {n}; {FUNKTIONEN[n]} endfunction"
                  for n in FUNKTIONEN if re.search(rf"\b{n}\(", rechts)]
        kopf = f"// ersetzt: {e['folge']}" + (f"   k = {e['konstante']}" if f else "")
        module.append("\n".join([kopf, f"module {modul} (",
                                 ",\n".join("  " + p for p in [*ports, "output [31:0] rd"]), ");",
                                 *innen, f"  assign rd = {rechts};", "endmodule"]))

        namen = [*register, *(["k"] if f else [])]
        signale += [f"  reg [31:0] {modul}_{r};" for r in register]
        if f:
            signale.append(f"  reg [{f['bits'] - 1}:0] {modul}_k;")
        signale.append(f"  wire [31:0] {modul}_rd;")
        signale.append(f"  {modul} u_{modul} (" + ", ".join(f".{n}({modul}_{n})" for n in namen)
                       + f", .rd({modul}_rd));")
        for k, werte, soll in _faelle(e, bloecke):
            setzen = [f"{modul}_{r} = 32'h{w:08x};" for r, w in zip(register, werte)]
            if k is not None:
                setzen.append(f"{modul}_k = {f['bits']}'h{k & ((1 << f['bits']) - 1):x};")
            tests.append(f"    {' '.join(setzen)} #1; pruefe({modul}_rd, 32'h{soll:08x});")
            anzahl += 1
    (ordner / "befehle.v").write_text("`timescale 1ns/1ns\n\n" + "\n\n".join(module) + "\n", encoding="utf-8")
    # Viele kurze initial-Blöcke wären parallel; deshalb ein Block mit allen Fällen nacheinander.
    (ordner / "befehle_tb.v").write_text("\n".join([
        "`timescale 1ns/1ns", "module befehle_tb;", "  integer fehler = 0;", *signale,
        "  task pruefe; input [31:0] ist, soll;",
        "    if (ist !== soll) begin fehler = fehler + 1; $display(\"FEHLER %h statt %h bei %0t\", ist, soll, $time); end",
        "  endtask", "  initial begin", *tests,
        f"    $display(\"ERGEBNIS {anzahl} Tests, %0d Fehler\", fehler);", "    $finish;", "  end", "endmodule", ""]),
        encoding="utf-8")
