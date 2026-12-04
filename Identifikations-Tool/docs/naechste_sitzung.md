# Nächste Sitzung: Einstieg (Stand 04.12.2026)

## Arbeitsregeln
- **Nur ausführen, was konkret verlangt wird.** Bei Fragen nur antworten.
- Alles nachvollziehbar erklären: Schritte, Datei, getesteter Befehl, Beispiel mit echten Zahlen.

## Wo wir stehen
Pipeline und Kandidatensuche laufen für alle 19 Programme (`../README.md`, `automatisierung.md`).

## Plan
1. Handanalyse (`handanalyse_0x1038a.md`) im Team durchgehen.
2. Kandidaten auswählen; überlappende Varianten zusammenfassen.
3. VHDL je Kandidat erzeugen und testen; Hardwareaufwand genauer schätzen.
4. Erledigt: wählbare Konstante `k`; ARISE-Schritt für alle 19 Programme (`vergleich_arise.md`).
5. Erledigt: `li` in Mustern. Offen: `lui` ebenso?; Muster markieren, die es schon als Befehl gibt.
6. Vergleich mit Zba/Zbb/Zknh: Welche Kandidaten gibt es schon?

## Offen
- Für welchen Kern ist die VHDL gedacht?
- Ist eine Konstante `k` im Befehlswort für das Projekt erlaubt? (Team/Betreuung)
- ABI-Regel bei `jal` würde weitere Kandidaten finden (z. B. ein `fsr1`); bisher bewusst vorsichtig.
- Andere Compiler als GCC sind noch nicht getestet.
- Aufgeräumt am 04.12.2026: alter Stand in `archive/identifikation-2026-11-27/`, Werkzeuge in `extern/`.
- Leeren Platzhalter `Semesterprojekt/identifikation/` nach der Sitzung löschen.
