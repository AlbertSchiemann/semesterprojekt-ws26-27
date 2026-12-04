# Nächste Sitzung: Einstieg (Stand 04.12.2026)

## Arbeitsregeln
- **Nur ausführen, was konkret verlangt wird.** Bei Fragen nur antworten.
- Alles nachvollziehbar erklären: Schritte, Datei, getesteter Befehl, Beispiel mit echten Zahlen.

## Wo wir stehen
Das Identifikations-Tool baut, tracet und wertet alle 19 Benchmarks aus (siehe `../README.md`).

## Plan
1. Block `0x1038a`–`0x103ba` (`aha-mont64`) von Hand als Datenflussgraph zeichnen (Referenz).
2. Modul für den Datenflussgraphen; muss denselben Graphen liefern.
3. Mustersuche: höchstens 2 Registereingänge, 1 Ergebnis, kein Load/Store/Sprung; Zwischenwerte
   auch in anderen Blöcken nicht mehr benutzt; zusammenziehbar; keine Doppelzählung.
   Gegenprobe: `fsl1`, 544.896 Ausführungen.
4. Je Kandidat: C-Funktion, VHDL, grober Hardwareaufwand, Speedup (Annahme 1 Takt je Befehl).
5. C-Funktionen mit Zufallswerten gegen die Originalbefehle testen, später das VHDL.
6. Mit ARISE vergleichen.

## Offen
- Für welchen Kern ist die VHDL gedacht?
- ARISE sucht laut Code nur Ketten und erzwingt die Schnittstelle nicht; noch nie ausgeführt.
- isaac-toolkit-Mustersuche braucht angepasstes LLVM und `memgraph_experiments` (nicht gefunden).
- Andere Compiler als GCC sind noch nicht getestet.
- Aufgeräumt am 04.12.2026: alter Stand in `archive/identifikation-2026-11-27/`, Werkzeuge in `extern/`.
- Leeren Platzhalter `Semesterprojekt/identifikation/` nach der Sitzung löschen.
