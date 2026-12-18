# Projekt: Custom Instructions für RISC-V finden (ISA-Erweiterung)

Antworte auf Deutsch.

## Arbeitsweise
Das Team will **alles im Detail selbst nachvollziehen** können. Deshalb bei jeder Analyse:
- zuerst den Weg erklären, in nummerierten Schritten, dann das Ergebnis,
- zu jedem Schritt die verwendete Datei und den Terminal-Befehl nennen (getestet),
- ein durchgehendes Beispiel mit echten Zahlen verwenden und jede Rechnung zeigen,
- Fachbegriffe, Spaltennamen und Zahlenformate (dezimal/hex) beim ersten Auftreten erklären,
- Skripte nicht als Blackbox einsetzen: erklären, was sie tun und wie man das Ergebnis von Hand prüft.

## Ziel
Typische Programme ausführen und herausfinden, wo die meiste Rechenzeit verbraucht wird. Darin
Befehlsfolgen suchen, die sich durch **einen einzigen neuen Befehl** ersetzen lassen. Die besten
Kandidaten nach Speedup bewerten.

**Schnittstelle (harte Bedingung):** Nur Kandidaten mit
- höchstens **zwei 32-Bit-Eingängen** (rs1, rs2),
- **einem 32-Bit-Ergebnis** (rd),
- **keinem Speicherzugriff** (keine Loads/Stores im Muster).

Kandidaten, die das verletzen, verwerfen oder ausdrücklich als „nicht passend“ kennzeichnen.

**Jedes Programm einzeln auswerten** (eigene Befehlsfrequenz, eigene Hot Blocks, eigene Kandidaten),
nicht über Benchmarks mitteln. Ziel ist, die Hot Blocks eines einzelnen Programms durch Hardware zu verkürzen.

## Vorgehen
1. Beispielprogramme (zuerst Embench, später eigene Anwendungen) für RISC-V (RV32) kompilieren.
2. Im Simulator ausführen (Spike oder ETISS) und den **Ausführungstrace** aufzeichnen, also welche Befehle wie oft ausgeführt wurden.
3. Mit **isaac-toolkit** und **ARISE** (Teil von ROT) häufige Befehlsfolgen suchen. Grundlage ist der **Datenflussgraph** (welcher Befehl gibt welche Daten an welchen weiter).
4. Kandidaten nach **Gewinn** (dynamische Häufigkeit × eingesparte Befehle/Zyklen → Speedup) und **Hardwareaufwand** ordnen.

**Start:** isaac-toolkit installieren und mit dem Trace eines Embench-Programms ausprobieren.
Danach die Ergebnisse mit ARISE aus ROT vergleichen.

## Ergebnisformat
Kandidatenliste mit diesen Spalten:

| Name | Operanden | Funktion in C | Erwarteter Gewinn |
|------|-----------|---------------|-------------------|
| z. B. `maddshr` | rs1, rs2 → rd | `rd = (rs1 * rs2) >> 8;` | ~x % Speedup bei <Benchmark> |

Beim Gewinn immer angeben, auf welchem Benchmark/Trace er beruht und wie er berechnet wurde.

## Repos
- isaac-toolkit: https://github.com/tum-ei-eda/isaac-toolkit
- ROT (enthält Sizalizer und ARISE): https://github.com/AndHager/ROT
- Embench: https://github.com/embench/embench-iot
- Spike: https://github.com/riscv-software-src/riscv-isa-sim
- ETISS (TUM): https://github.com/tum-ei-eda/etiss

## Dokumentation
- ARISE-Paper: https://arxiv.org/abs/2508.07725
- CIDRE-Paper (nur lesen, das Tool braucht Synopsys-Software): https://arxiv.org/abs/2509.15782

## Wichtige Hinweise
- **ROT:** Das Skript `bax.sh` enthält feste Pfade vom Entwickler-Rechner, und im Hauptordner liegt eine `.env`.
  Beides **vor dem Gebrauch ansehen und an unsere Umgebung anpassen**. Keine Secrets aus `.env` committen.
- **Umgebung:** Memgraph-Datenbank, LLVM, ETISS und Seal5 werden **einmal gemeinsam per Docker** aufgesetzt.
  Nichts davon lokal einzeln bauen. Erst prüfen, ob der Docker-Container/das Image schon existiert.

## Projektordner
Wurzel: `/home/dsuser4/Desktop/Semesterprojekt`. Claude darf diesen Ordner nutzen und so
umstrukturieren, dass er für Claude und das Team lesbarer ist.
Beim Umstrukturieren beachten: venvs, `artifacts.yml`, `.env` und CMake-Builds enthalten absolute Pfade.

## Auftrag (Klarstellung 2026-12-11)
- Befehle identifizieren, die optimiert werden sollen, und sie **in Verilog** beschreiben (Vorgabe Prof).
- Den Einbau in den Compiler übernimmt eine andere Gruppe.
- Listen sind nur Übersicht für das Team: knappe CSV statt ausführlicher Ergebnis-Berichte.

- Mit Absprache des Profs: eigenes Tool, gegengeprüft mit ARISE (Profile `gcc1610` und teilweise `gcc1610zb`).

## Fortschritt
**Zu Beginn jeder Sitzung zuerst `Identifikations-Tool/docs/naechste_sitzung.md` lesen.**

**Vor der Arbeit lesen:** `Identifikations-Tool/README.md` und `docs/README.md` (Übersicht der Dokumente).
Neue Ergebnisse dort nachtragen.

## Identifikations-Tool (seit 2026-12-04)
Eigenes Werkzeug in `Identifikations-Tool/`: Python, nur Standardbibliothek, später Übersetzung nach Rust.
Start: `./identifikation.py alles`. Ausgabe je Programm: `liste.csv`, `befehle.c`, `befehle.v`, `befehle_tb.v`
in `profile/<profil>/ergebnisse/<name>/`.

Compiler-Profile (`./identifikation.py compiler [NAME]`): `gcc1610` (Standard), `gcc1510`, `clang18`,
je auch mit `zb` (Zba, Zbb, Zbs). Zahlen immer mit Profil nennen.

## Ordnerübersicht (Stand 2026-12-11)
- `Identifikations-Tool/` unsere Arbeit (Einstieg: `README.md`, `ANLEITUNG.md`)
- `extern/` fremde Werkzeuge: `ROT/`, `isaac-toolkit/`, `riscv-isa-sim/`, `riscv-pk/`, `mgclient/`,
  `mgconsole/`, `venv-isaac/` (Python-Umgebung für isaac-toolkit), `venv-arise/` (Python für ARISE)
- `hardware/`, `fpga-demos/` RISC-V-Kerne und Board-Beispiele (Zweck aus den Namen abgeleitet, nicht geprüft)
- `archive/identifikation-2026-11-27/` früherer Stand (alte Skripte, Doku, Sessions); `archive/alte-staende/` gepackte Stände

## Bekannte Punkte
- `extern/ROT` hat lokale, nicht committete Änderungen (`.env`, `CMakeLists.txt`,
  `src/generator.py`, `analysis/`). Nicht verwerfen.
- Alte venvs und Sessions im Archiv sowie der CMake-Build in `extern/ROT/llvm-pass-plugin`
  enthalten veraltete absolute Pfade.
