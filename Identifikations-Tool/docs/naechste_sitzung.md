# Nächste Sitzung: Einstieg (Stand 18.12.2026)

Zuerst diese Datei lesen. Rückblick: [protokoll/fortschritt_2026-12-18.md](protokoll/fortschritt_2026-12-18.md),
davor [protokoll/fortschritt_2026-12-11.md](protokoll/fortschritt_2026-12-11.md).

## Auftrag
- Befehle **identifizieren**, die optimiert werden sollen, und sie **in Verilog** beschreiben
  (Vorgabe Prof).
- Den Einbau in den Compiler übernimmt eine andere Gruppe. VHDL ist nicht Ziel.
- Listen knapp halten (CSV), keine ausführlichen Ergebnis-Berichte.

## Arbeitsregeln
- **Nur ausführen, was konkret verlangt wird.** Bei Fragen nur antworten.
- Alles nachvollziehbar erklären: Schritte, Datei, getesteter Befehl, Beispiel mit echten Zahlen.
- Bei Änderungen am Tool die `ANLEITUNG.md` mitpflegen (jeder Befehl muss dort stehen).
- Vor Änderungen den alten Stand sichern, damit Änderungen nachprüfbar bleiben.

## Wo wir stehen
- 19 Programme sind in 6 Compiler-Profilen ausgewertet; je Programm `liste.csv`, `befehle.c`,
  `befehle.v` und `befehle_tb.v`. Primärprofil `gcc1610zb`, Gegenprobe `clang18zb`.
- Seit 18.12.: gleiche Varianten in `liste.csv` zusammengefasst (855 → 823 Zeilen über alle
  Profile) und neue Spalte `existiert` für Befehle, die es schon in RV32I/M, Zba, Zbb, Zbs oder
  Zknh gibt (`idtool/vorhanden.py`).
- Seit 18.12.: Fläche und Timing von 19 Top-Kandidaten aus `gcc1610zb` mit Vivado gemessen
  (Vergleich `ALU`/`BExtALU` von SaCriS-V). Alle schaffen 50 MHz in 1 Takt; Tabelle in
  [vivado_area_timing_gcc1610zb.csv](vivado_area_timing_gcc1610zb.csv).
- Stand vom 11.12. gesichert (Labor-PC `archive/alte-staende/stand-2026-12-11/`, Git-Tag
  `stand-2026-12-11`).

## Geklärt (18.12.2026)
- Zielhardware: Nexys Video (`xc7a200tsbg484-1`) mit SaCriS-V, 50 MHz. Zba, Zbb, Zbc, Zbs
  vorhanden, kein Zknh. `custom-0` (`7'b0001011`) mit `funct3` und `k` in `funct7`.
- Wählbare Konstante `k` ist laut Prof. Hübner erlaubt; Simulation reicht.
- Die offenen Fragen vom 11.12. (welcher Kern; "zur Laufzeit feststellen") sind damit beantwortet.

## Nächste Schritte (erst beginnen, wenn verlangt)
1. Änderungen vom 18.12. mit dem Stand vom 11.12. vergleichen (Review durch Peer):
   `git diff stand-2026-12-11..main` oder Vergleich mit `archive/alte-staende/stand-2026-12-11/`.
2. Kandidaten-Auswahlliste mit Thorben bzw. der Gruppe abstimmen und Rückmeldung einholen,
   besonders: Zählen Standard-Befehle aus Zknh als eigene Kandidaten, oder dienen sie nur als
   Vergleich zu den fusionierten `f1`/`f2`/`f5`/`f6`?
3. Endgültige Priorisierung / Empfehlungsliste von Gruppe 1 festlegen: welche allgemeinen und
   welche benchmarkspezifischen Befehle an Hardware- und Compiler-Gruppe gehen (z. B. `crc32`
   `k5` wegen 3 DSPs und 11,13 ns ausschließen?).
4. Übergabeformat mit Hardware- und Compiler-Gruppe abstimmen: Opcode `custom-0`, `funct3`,
   `k` in `funct7`, C-Bedeutung aus `befehle.c`, Verilog-Vorlage aus `befehle.v`.
5. Optional (nur bei Bedarf und Zeit), Punkte aus Block 3C: Hot-Block-Schwelle senken,
   `lui`/`jal`-Regel für `matmult-int`/`nsichneu`, kurze Vorwärtssprünge, Zicond-Profil.

## Weitere offene Punkte
- Bibliotheken (`libc`, `libm`, `libgcc`) sind in allen Profilen ohne Zb gebaut.
- Handanalyse im Team durchgehen.
- ARISE: nur Profile `gcc1610` und `gcc1610zb` verglichen; Restabweichungen beim Nachzählen
  (bis rund 6 %) ungeklärt.
- `.dot`-Graphen: Passen die Abstände? Womit werden sie geöffnet?
