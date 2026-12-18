# Nächste Sitzung: Einstieg (Stand 11.12.2026)

Zuerst diese Datei lesen. Rückblick: [protokoll/fortschritt_2026-12-11.md](protokoll/fortschritt_2026-12-11.md).

## Auftrag
- Befehle **identifizieren**, die optimiert werden sollen, und sie **in Verilog** beschreiben
  (Vorgabe Prof).
- Den Einbau in den Compiler übernimmt eine andere Gruppe. VHDL ist nicht Ziel.
- Listen knapp halten (CSV), keine ausführlichen Ergebnis-Berichte.

## Arbeitsregeln
- **Nur ausführen, was konkret verlangt wird.** Bei Fragen nur antworten.
- Alles nachvollziehbar erklären: Schritte, Datei, getesteter Befehl, Beispiel mit echten Zahlen.
- Bei Änderungen am Tool die `ANLEITUNG.md` mitpflegen (jeder Befehl muss dort stehen).

## Vorgehen laut Team (11.12.2026)
- Mit Absprache des Profs: eigenes Tool, gegengeprüft mit ARISE (statt isaac-toolkit als Hauptweg).
- **Stand ARISE:** `gcc1610` (04.12.) und `gcc1610zb` (11.12., 16 von 19, ohne Rotationen; siehe
  `vergleich_arise.md`). Die anderen Profile sind nicht gegengeprüft. Für `gcc1610` liegen Detaildateien nur noch für
  `aha-mont64`; die Zusammenfassung steht in `vergleich_arise.md`.

## Wo wir stehen
- `liste.csv` ist nach Gewinn und Aufwand sortiert und enthält die C-Funktion; dazu `befehle.c`.
  C und Verilog bestehen dieselben Tests (101 Programm-Profil-Paare, je 27.820 Tests).
- 19 Programme sind in 6 Compiler-Profilen ausgewertet; je Programm `liste.csv` und `befehle.v`.
- Eingestellt: `gcc1610zb` (Stand 11.12., 14:02).
- Verilog: reine Rechenwerke (`assign`), Testbenches in Vivado xsim fehlerfrei
  (101 Testbenches, 27.820 Tests).

## Geklärt (11.12.2026, Rückmeldung Team)
- Der Zielkern **kann Zb**. Der Prof möchte speziell sehen, was Zb bewirkt und wie es sich auf
  Projekt und Identifikations-Tool auswirkt (Zahlen: `compiler_profile.md`).
- Compiler der anderen Gruppe ist unbekannt; deshalb bleibt das Tool modular (Profile).
- Konstante `k` im Befehlswort: ziemlich sicher erlaubt (noch nicht vom Prof bestätigt).

## Offene Fragen
1. Welcher Kern genau (Befehlsschnittstelle)?
2. Heißt "zur Laufzeit feststellen" nur: unser Tool beim Programmlauf im Simulator?
   (Bisher so umgesetzt; eine Erkennung in Hardware wäre ein eigenes Vorhaben.)

## Mögliche nächste Schritte (erst beginnen, wenn verlangt)
- Kurze Vorwärtssprünge als `rd = Bedingung ? a : b` untersuchen (gemessen bei `gcc1610zb`:
  höchstens 2,6 % der Ausführungen, `picojpeg`; angeboten, nicht entschieden).
- Kontrollflussgraph je Programm (Blöcke als Knoten, Kanten mit Häufigkeit) (angeboten, nicht entschieden).
- Zicond als Profil testen (angeboten, nicht entschieden).
- Ähnliche Varianten in `liste.csv` zusammenfassen (vereinbart am 04.12., noch offen).
- Vorhandene Befehle markieren, z. B. Zknh bei `nettle-sha256` (vereinbart am 04.12., noch offen).
- Verilog an die Schnittstelle des Kerns anschließen; Fläche und Timing mit Vivado messen.
- Weitere Compiler-Versionen herunterladen und als Profil ergänzen (angeboten, nicht entschieden).

## Weitere offene Punkte
- Bibliotheken (`libc`, `libm`, `libgcc`) sind in allen Profilen ohne Zb gebaut.
- `lui` wie `li` in Muster aufnehmen?
- ABI-Regel bei `jal` fände weitere Kandidaten (z. B. ein `fsr1`); bisher bewusst vorsichtig.
- Handanalyse im Team durchgehen.
- ARISE: nur Profil `gcc1610` verglichen; Restabweichungen beim Nachzählen (bis rund 6 %) ungeklärt.
- `.dot`-Graphen: Passen die Abstände? Womit werden sie geöffnet?
