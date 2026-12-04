# Nächste Sitzung: Einstieg (Stand 04.12.2026)

Zuerst diese Datei lesen. Rückblick: [protokoll/fortschritt_2026-12-04.md](protokoll/fortschritt_2026-12-04.md).

## Arbeitsregeln
- **Nur ausführen, was konkret verlangt wird.** Bei Fragen nur antworten.
- Alles nachvollziehbar erklären: Schritte, Datei, getesteter Befehl, Beispiel mit echten Zahlen.
- Bei Änderungen am Tool die `ANLEITUNG.md` mitpflegen (jeder Befehl muss dort stehen).

## Wo wir stehen
Pipeline und Kandidatensuche laufen für alle 19 Programme (`../README.md`, `automatisierung.md`).

## Vereinbart: Kandidatenliste statt nur Top 10
Vom Team am 04.12. so beschlossen, noch **nicht** umgesetzt:

1. **Schwelle nach Gewinn:** alle Muster aufnehmen, die mindestens einen Anteil der Befehle sparen,
   einstellbar. Start mit **1 %**. Nicht nach Anzahl der Stellen filtern: Bei `crc32` und `tarfind`
   gäbe "mindestens 5 Stellen" gar keinen Kandidaten.
2. **Stellen** als Zusatzangabe behalten.
3. **Varianten zusammenfassen** (Teilstücke voneinander nicht mehrfach bauen).
4. **Hardwareaufwand** neben den Gewinn stellen.
5. **Vorhandene Befehle markieren** (Basisbefehle, Zba, Zbb, Zknh).

## Danach (noch nicht beginnen, bis das Team es verlangt)
- Programm, das aus den Kandidaten VHDL erzeugt. Vorbereitung: maschinenlesbare Liste je Kandidat
  mit Rechengraph, Operanden, `k`, Gewinn und Testwerten (für die Testbench).

## Offene Fragen an Team oder Betreuung
- Für welchen Kern ist die VHDL gedacht?
- Ist eine Konstante `k` im Befehlswort erlaubt?
- Reicht das eigene Tool, oder müssen isaac-toolkit/ARISE der Hauptweg sein?
- `.dot`-Graphen waren zu gequetscht: Passen die neuen Abstände? Womit werden sie geöffnet?
  (Abstände: `nodesep`, `ranksep` in `idtool/kandidaten.py`, Funktion `graph_zeigen`.)

## Weitere offene Punkte
- `lui` wie `li` in Muster aufnehmen?
- ABI-Regel bei `jal` fände weitere Kandidaten (z. B. ein `fsr1`); bisher bewusst vorsichtig.
- Andere Compiler als GCC testen.
- Handanalyse (`handanalyse_0x1038a.md`) im Team durchgehen.
- ARISE: Restabweichungen beim Nachzählen (bis rund 6 %) sind ungeklärt.
- Leeren Platzhalter `Semesterprojekt/identifikation/` löschen und Claude in `Semesterprojekt/` starten.
