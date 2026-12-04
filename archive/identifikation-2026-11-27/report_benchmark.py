#!/usr/bin/env python3
"""Erzeugt für JEDES Programm einen eigenen Bericht aus dessen Spike-Session.

Aufruf: venv-isaac/bin/python report_benchmark.py <name> [<name> ...]
Ausgabe je Programm:
  aufgaben_docs/benchmarks/<name>.md
  results/<name>/{befehle.csv, funktionen.csv, hot_blocks.csv, hot_blocks.txt}
"""
import re
import subprocess
import sys
from pathlib import Path

import pandas as pd

ROOT = Path(__file__).resolve().parent
ADDR2LINE = "/opt/riscv/bin/riscv32-unknown-elf-addr2line"
MIN_ANTEIL = 0.01  # alle Blöcke ab 1 % Anteil zeigen ...
MIN_BLOCKS = 5     # ... mindestens aber so viele
MAX_LINES = 60  # längere Blöcke werden im Bericht gekürzt, vollständig in hot_blocks.txt

LOADS = {"lb", "lbu", "lh", "lhu", "lw", "flw", "fld"}
STORES = {"sb", "sh", "sw", "fsw", "fsd"}
CONTROL = {"beq", "bne", "blt", "bge", "bltu", "bgeu", "beqz", "bnez", "blez", "bgez", "bltz", "bgtz",
           "bgt", "ble", "bgtu", "bleu", "j", "jal", "jr", "jalr", "ret", "call", "tail",
           "ecall", "ebreak", "mret"}
INTEGER = {"add", "addi", "sub", "neg", "and", "andi", "or", "ori", "xor", "xori", "not",
           "sll", "slli", "srl", "srli", "sra", "srai", "slt", "slti", "sltu", "sltiu",
           "seqz", "snez", "sltz", "sgtz", "mv", "li", "lui", "auipc", "zext.b",
           "mul", "mulh", "mulhu", "mulhsu", "div", "divu", "rem", "remu"}
INSN = re.compile(r"^\s*([0-9a-f]+):\t([0-9a-f]+(?: [0-9a-f]+)*)\s*\t(\S+)(?:\t(.*))?$")
LABEL = re.compile(r"^([0-9a-f]+) <([^>]+)>:$")


def normalize(name):
    name = name.removeprefix("c.")
    return {"addi16sp": "addi", "addi4spn": "addi", "lwsp": "lw", "swsp": "sw"}.get(name, name)


def category(name):
    for label, group in (("Load", LOADS), ("Store", STORES), ("Sprung", CONTROL), ("Integer", INTEGER)):
        if name in group:
            return label
    return "Sonstige"


def pct(x):
    return f"{100 * x:.2f} %".replace(".", ",")


def num(x):
    return f"{int(x):,}".replace(",", ".")


def table(header, rows):
    out = ["| " + " | ".join(header) + " |", "|" + " --- |" * len(header)]
    return "\n".join(out + ["| " + " | ".join(map(str, r)) + " |" for r in rows])


def read_objdump(path):
    instrs, targets, func = [], set(), "?"
    for line in path.read_text().splitlines():
        if m := LABEL.match(line):
            func = m[2]
            targets.add(int(m[1], 16))
        elif m := INSN.match(line):
            pc, raw, op, args = int(m[1], 16), m[2].replace(" ", ""), m[3], m[4] or ""
            instrs.append((pc, len(raw) // 2, op, args, func))
            if op in CONTROL and (t := re.search(r"\b([0-9a-f]+) <", args)):
                targets.add(int(t[1], 16))
    return instrs, targets


def basic_blocks(instrs, targets, counts):
    """Überlappungsfreie Basic Blocks: Schnitt an Sprungzielen, nach Sprüngen
    und überall dort, wo sich die Ausführungszahl ändert."""
    blocks, cur = [], []
    for ins in instrs:
        pc = ins[0]
        if cur:
            last = cur[-1]
            if (pc in targets or last[2] in CONTROL or last[0] + last[1] != pc
                    or counts.get(pc, 0) != counts.get(last[0], 0)):
                blocks.append(cur)
                cur = []
        cur.append(ins)
    blocks.append(cur)
    return [b for b in blocks if counts.get(b[0][0], 0)]


def source_lines(elf, pcs):
    out = subprocess.run([ADDR2LINE, "-e", str(elf), *map(hex, pcs)],
                         capture_output=True, text=True, check=True).stdout
    found = {}
    for line in out.splitlines():
        if m := re.match(r"(.*):(\d+)", line):
            if int(m[2]):
                found.setdefault(Path(m[1]).name, set()).add(int(m[2]))
    parts = []
    for file, lines in found.items():
        lo, hi = min(lines), max(lines)
        parts.append(f"{file}:{lo}" + (f"–{hi}" if hi != lo else ""))
    return ", ".join(parts) or "keine Debug-Information"


def report(name):
    sess = ROOT / "sessions" / "rv32" / name
    out = ROOT / "results" / name
    doc = ROOT / "aufgaben_docs" / "benchmarks" / f"{name}.md"
    elf = ROOT / "embench" / "bd-rv32" / "src" / name / name
    out.mkdir(parents=True, exist_ok=True)
    doc.parent.mkdir(parents=True, exist_ok=True)

    # 1) Befehlsfrequenz
    hist = pd.read_csv(sess / "instrs_hist.csv")
    total = int(hist["count"].sum())
    hist["befehl"] = hist["instr"].map(normalize)
    hist["komprimiert"] = hist["count"].where(hist["instr"].str.startswith("c."), 0)
    freq = hist.groupby("befehl")[["count", "komprimiert"]].sum().sort_values("count", ascending=False)
    freq = freq.rename(columns={"count": "anzahl"}).reset_index()
    freq["anteil"] = freq["anzahl"] / total
    freq["kumuliert"] = freq["anteil"].cumsum()
    freq["kategorie"] = freq["befehl"].map(category)
    freq.to_csv(out / "befehle.csv", index=False, float_format="%.6f")
    cats = freq.groupby("kategorie")["anzahl"].sum().sort_values(ascending=False)

    # 2) Funktionen und Basic Blocks
    counts = {int(r.pc): int(r.count_) for r in
              pd.read_csv(sess / "pcs_hist.csv").rename(columns={"count": "count_"}).itertuples()}
    instrs, targets = read_objdump(ROOT / "traces" / "rv32" / f"{name}.objdump")
    per_func = {}
    for pc, _, _, _, func in instrs:
        per_func[func] = per_func.get(func, 0) + counts.get(pc, 0)
    funcs = pd.DataFrame(sorted(per_func.items(), key=lambda x: -x[1]), columns=["funktion", "befehle"])
    funcs = funcs[funcs["befehle"] > 0].assign(anteil=lambda d: d["befehle"] / total)
    funcs.to_csv(out / "funktionen.csv", index=False, float_format="%.6f")

    blocks = basic_blocks(instrs, targets, counts)
    rows = []
    for b in blocks:
        freq_b = counts[b[0][0]]
        rows.append({"funktion": b[0][4], "start": b[0][0], "ende": b[-1][0], "befehle": len(b),
                     "ausfuehrungen": freq_b, "gewicht": freq_b * len(b),
                     "integer": sum(category(i[2]) == "Integer" for i in b), "instrs": b})
    rows.sort(key=lambda r: -r["gewicht"])
    checked = sum(r["gewicht"] for r in rows)
    if checked != total:
        raise SystemExit(f"{name}: Blocksumme {checked} != Trace {total}")
    pd.DataFrame(rows).drop(columns="instrs").assign(
        anteil=lambda d: d["gewicht"] / total,
        start=lambda d: d["start"].map(hex), ende=lambda d: d["ende"].map(hex),
    ).to_csv(out / "hot_blocks.csv", index=False, float_format="%.6f")

    def listing(block):
        return [f"{pc:6x}:  {op:<8} {args:<32} # {category(op)}" for pc, _, op, args, _ in block]

    hot = [r for i, r in enumerate(rows) if i < MIN_BLOCKS or r["gewicht"] / total >= MIN_ANTEIL]
    full, sections, block_table, covered = [], [], [], 0
    for rank, r in enumerate(hot, 1):
        share = r["gewicht"] / total
        covered += share
        src = source_lines(elf, [i[0] for i in r["instrs"]])
        head = f"Block {rank}: {r['funktion']} {r['start']:#x}-{r['ende']:#x}"
        code = listing(r["instrs"])
        full += [head, *code, ""]
        if len(code) > MAX_LINES:
            code = code[:MAX_LINES] + [f"... {len(r['instrs']) - MAX_LINES} weitere Befehle, "
                                       f"siehe results/{name}/hot_blocks.txt"]
        block_table.append((rank, f"`{r['funktion']}`", f"`{r['start']:#x}`–`{r['ende']:#x}`", r["befehle"],
                            num(r["ausfuehrungen"]), pct(share), pct(covered),
                            f"{r['integer']} / {r['befehle']}"))
        sections.append("\n".join([f"### Block {rank}: `{r['funktion']}` ({pct(share)})", "",
                                   f"{num(r['ausfuehrungen'])} Ausführungen × {r['befehle']} Befehle = "
                                   f"{num(r['gewicht'])}. Quelle: {src}", "", "```asm", *code, "```"]))
    (out / "hot_blocks.txt").write_text("\n".join(full), encoding="utf-8")

    doc.write_text("\n\n".join([
        f"# {name}",
        "Automatisch erzeugt von `report_benchmark.py`, nicht von Hand ändern.",
        f"**Ausgeführte Befehle:** {num(total)} (nur Programmcode, inklusive Initialisierung, Warm-up "
        "und Ergebnisprüfung). Befehle sind keine Takte.",
        "## 1. Befehlsfrequenz",
        "`c.`-Befehle sind mit der Langform zusammengefasst.",
        table(["Befehl", "Kategorie", "Anzahl", "davon komprimiert", "Anteil", "kumuliert"],
              [(f"`{r.befehl}`", r.kategorie, num(r.anzahl), num(r.komprimiert), pct(r.anteil),
                pct(r.kumuliert)) for r in freq.itertuples()]),
        table(["Kategorie", "Anzahl", "Anteil"], [(k, num(v), pct(v / total)) for k, v in cats.items()]),
        "## 2. Funktionen (ab 0,5 %)",
        table(["Funktion", "Befehle", "Anteil"],
              [(f"`{r.funktion}`", num(r.befehle), pct(r.anteil)) for r in funcs.itertuples() if r.anteil >= 0.005]),
        f"## 3. Hot Blocks ({len(hot)} Stück: alle ab {MIN_ANTEIL:.0%} Anteil, mindestens {MIN_BLOCKS})",
        "Überlappungsfrei; Anteil = Ausführungen × Befehle / alle Befehle. *Integer* zählt die Befehle, "
        "die weder Speicherzugriff noch Sprung sind.",
        table(["Rang", "Funktion", "PC-Bereich", "Befehle", "Ausführungen", "Anteil", "kumuliert", "Integer"],
              block_table),
        *sections,
    ]) + "\n", encoding="utf-8")
    print(f"    Bericht: {doc.relative_to(ROOT)}  (Top-Block {pct(rows[0]['gewicht'] / total)})")


def index():
    names = sorted(p.stem for p in (ROOT / "aufgaben_docs" / "benchmarks").glob("*.md") if p.stem != "README")
    (ROOT / "aufgaben_docs" / "benchmarks" / "README.md").write_text(
        "# Berichte je Programm\n\nJedes Programm wird einzeln ausgewertet.\n\n"
        + "\n".join(f"- [{n}]({n}.md)" for n in names) + "\n", encoding="utf-8")


if __name__ == "__main__":
    if len(sys.argv) < 2:
        sys.exit(__doc__)
    for n in sys.argv[1:]:
        report(n)
    index()
