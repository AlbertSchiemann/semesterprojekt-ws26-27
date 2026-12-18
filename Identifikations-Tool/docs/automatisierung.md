# Wie die Handanalyse automatisiert ist, und warum so

| Schritt von Hand | Modul | So macht es das Programm |
|---|---|---|
| Befehl verstehen | `rv32.py` | je Befehl: Zielregister, Quellen, Rechnung |
| "Wer hat das zuletzt geschrieben?" | `datenfluss.py` | merkt sich je Register den letzten Schreiber |
| "Wird der Wert später noch gebraucht?" | `lebendig.py` | rechnet rückwärts durch das ganze Programm |
| Muster finden | `muster.py` | wächst vom Ergebnisbefehl rückwärts |
| Wo darf der neue Befehl stehen? | `datenfluss.py` `reihenfolge()` | sortiert alle Befehle nach ihren Abhängigkeiten |
| Gleiche Muster erkennen | `muster.py` | vergleicht Ergebnisse auf 128 Testpaaren |
| Zahlen als `k` wählbar machen | `familien.py` | gleiche Gestalt, nur andere Zahl → ein Befehl |
| Gewinn | `kandidaten.py` | Ausführungen × gesparte Befehle, ohne Überlappung |
| Nachprüfen | `pruefung.py` | Original- und neuen Block mit Zufallswerten ausführen |
| Verilog schreiben | `verilog.py` | je Listeneintrag ein Modul; Testbench mit Sollwerten aus den Originalbefehlen |

## Entscheidungen und Gründe

**1. Auf Maschinenbefehlen arbeiten, nicht im Compiler.**
Funktioniert mit jedem Compiler, der ein RV32-ELF erzeugt, und braucht kein angepasstes LLVM.
Nachteil: Die Registerwahl des Compilers ist vorgegeben.

**2. Eigenes Programm statt ARISE oder isaac-toolkit.**
ARISE sucht laut Code nur Ketten und erzwingt die 2 Eingänge nicht. `fsl1` hat zwei Zweige.
isaac-toolkit braucht Werkzeuge, die wir nicht haben. Nur Python-Standardbibliothek, damit die
Übersetzung nach Rust einfach bleibt. Vergleich: [vergleich_arise.md](vergleich_arise.md).

**3. Lebendigkeit über das ganze Programm, im Zweifel "wird gebraucht".**
Bei Aufruf (`jal`), Rücksprung, `ecall` und Unbekanntem gelten alle Register als gebraucht.
Das kann Kandidaten kosten, erlaubt aber keinen falschen. Beispiel: In Block `0x10540` bleibt
dadurch ein `fsr1` unerkannt, weil `t6` wegen eines späteren `jal montmul` als gebraucht gilt.

**4. Vom Ergebnis rückwärts suchen.**
Ein Befehl darf nur ins Muster, wenn **alle** seine Leser schon drin sind (sonst zweites Ergebnis).
Dadurch entfallen Mengen, die ohnehin verworfen würden. Geprüft: bei Grenze 6 für alle
19 Programme dieselben Ergebnisdateien wie beim Durchprobieren aller Teilgraphen.

**5. Mustergröße bis 12 (`--max-groesse`).**
Bei 6 findet man in `nettle-sha256` nur Bruchstücke (Speedup 1,363), bei 12 die ganzen
SHA-256-Sigma-Funktionen (2,126). Mit 16 änderte sich bei keinem Programm der Gesamtwert.

**6. Gleichheit über Testwerte.**
`add` und `or` liefern bei `fsl1` dasselbe. Ein Vergleich der Befehlsnamen sähe zwei Kandidaten.
Nachteil: kein mathematischer Beweis, nur 128 Testpaare inklusive Randwerten.

**7. Einfache Auswahl (immer der größte Zusatzgewinn).**
Leicht nachzurechnen, aber nicht garantiert die beste Kombination. Deshalb wird zweimal gewählt,
mit und ohne `k`, und das Bessere genommen. Anlass: Bei `nettle-sha256` nahm die Auswahl zuerst
"rotiere um k" und zerlegte damit die großen Sigma-Muster (1,458 statt 2,126).

**8. Höchstens eine freie Konstante `k` je Befehl.**
Weitere Zahlen müssen daraus folgen (gleich `k` oder `32 − k`). `k` braucht höchstens 7 Bit
(Feld `funct7`; bei Schiebeweiten 5 Bit). `k` ist keine Registereingabe, die Schnittstelle bleibt
bei 2 Registern. **Im Team bestätigen, dass eine Konstante im Befehlswort erlaubt ist.**
Die Spalte `konstante` nennt nur die im Trace gesehenen Werte; die C-Funktion ist nur dafür geprüft.

**9. `li` zählt als eingebaute Zahl.**
`li a4,84` + `mul a4,a1,a4` wird zu `rd = rs1 * 84`. Nur erlaubt, wenn die Zahl sonst niemand
liest. Anlass: Der ARISE-Vergleich fand bei `ud` genau diese Lücke. Geändert hat sich nur `ud`
(ein Kandidat mehr, 1.786 gesparte Befehle).

## Was geprüft wurde
- Block `0x1038a`: Graph und neue Reihenfolge stimmen mit der Handanalyse überein.
- `fsl1`: 544.896 Ausführungen, wie in der früheren Zählung.
- Jeder in der Kombination veränderte Block rechnet mit 200 Zufallsbelegungen wie das Original.
- Alle 562 C-Ausdrücke (mit und ohne `k`, Stand 04.12.2026) mit dem Host-GCC gegen die Rechnung des Tools.
- Mit `--feste-konstanten` entstehen dieselben Kandidaten wie vor Einführung von `k`.
- Mit `k` ist der Gesamtwert für kein Programm schlechter (besser: `edn`, `nettle-aes`, `qrduino`).
- Falsch platziertes `fsl1` wird von der Blockausführung als Abweichung erkannt.

## Grenzen
- Nur Hot Blocks; Muster über Blockgrenzen werden nicht gefunden.
- `lui`, `mv`, `div`, `rem` und Gleitkomma sind nie Teil eines Musters.
- Mit `li` kann ein Muster auch einem vorhandenen Befehl entsprechen (`li` + `add` = `addi`);
  das wird nicht automatisch markiert.
- Speedup ist eine Schätzung: 1 Takt je Befehl, auch für große neue Befehle.
- Die Spalte `aufwand` ist grob: Ein `add`, das nur wie ODER wirkt (`fsl1`), zählt als Addierer,
  obwohl die Hardware reine Verdrahtung ist. `stufen` zählt Befehlsstufen, nicht Gatterlaufzeit.
- Die Kandidatenliste enthält überlappende Varianten desselben Codes; Gewinne nicht addieren.
- Einige Kandidaten gibt es schon in standardisierten RISC-V-Erweiterungen (siehe unten).
  Zba, Zbb, Zbs: Profile mit `zb`. Zknh nicht getestet.

| Muster | vorhandener Befehl |
|---|---|
| `(rs1 << 2) + rs2` | `sh2add` (Zba) |
| `(int32_t)(rs1 << 24) >> 24` | `sext.b` (Zbb) |
| Rotationen | `rori` (Zbb) |
| SHA-256-Sigma-Funktionen (ohne das zusätzliche `+ rs2`) | `sha256sig0/1`, `sha256sum0/1` (Zknh) |
