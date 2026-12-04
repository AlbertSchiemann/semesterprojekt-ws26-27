# HU_Risc-v – Kursprojekt

HU_Risc-v (Safety-Critical RISC-V) ist ein parametrisierbarer 32-Bit-RISC-V-Prozessor
(RV32I, optional M/B/C/F, Dual-Issue, Lockstep-Varianten) mit 5-stufiger Pipeline,
ACLINT-Timer, PLIC, 16550-UART, SPI, I2C und Watchdog, geschrieben in Chisel 6.
Dieses Projekt ist die auf den Kurs zugeschnittene Fassung: es enthält genau das,
was nötig ist, um HU_Risc-v als **SystemVerilog-Modul `TopLevel`** zu erzeugen und in
**Vivado** auf dem **Digilent Nexys Video** zu instanziieren.

Die Schritt-für-Schritt-Anleitung vom Kursprojekt bis zum laufenden Lauflicht auf dem Board steht in
`Doc/Vivado_Anleitung_Nexys_Video.txt`.

## Schnellstart ohne Internet

Für die Arbeit in Vivado wird **keine** Chisel-Toolchain und **kein** Internet gebraucht.
Die fertigen Netzlisten liegen unter `prebuilt/`:

| Datei | Konfiguration | Inhalt |
|---|---|---|
| `prebuilt/I/TopLevel.sv` | `I` | RV32I, Standard für den Kurs |
| `prebuilt/IMB/TopLevel.sv` | `IMB` | RV32I + M (Multiplikation/Division) + B (Bit-Manipulation) |

Beide haben dieselbe Portliste; die Dateien unter `fpga/nexys_video/` passen für beide.
Das Vivado-Projekt mit **Block Design** (IP Integrator) erzeugt ein Skript:

```bash
cd <Kursprojekt>
vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl                   # Projekt + Block Design anlegen
vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl -tclargs build    # plus Synthese, Implementierung, Bitstream
HU_RISCV_CFG=IMB vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl  # andere Konfiguration (Standard: I)
```

Das Projekt entsteht unter `vivado_proj/` und wird danach in der GUI geöffnet
(`vivado vivado_proj/hu_riscv_nexys.xpr`). Das Skript verwendet drei Dateien:

1. `prebuilt/<Konfiguration>/TopLevel.sv` – der Prozessor (ein einziges SystemVerilog-File, selbstständig, enthält den Bootloader als ROM-Konstanten)
2. `fpga/nexys_video/block_design/hu_riscv_ip.v` – Verilog-Hülle um `TopLevel`, damit es im Block Design als RTL-Modul eingefügt werden kann (Vivado lässt keine SystemVerilog-Datei als oberste Datei einer Modulreferenz zu)
3. `fpga/nexys_video/block_design/nexys_video_bd.xdc` – Pin-Zuordnung für LEDs und UART; kommt als Constraint ins Projekt (Takt und Reset-Taster kommen aus den Board-Files)

Was das Skript Schritt für Schritt aufbaut und warum, steht in der Anleitung, Schritt 3.

`fpga/nexys_video/rtl_wrapper/` enthält die Alternative ohne Block Design: ein handgeschriebener
Wrapper mit Reset-Logik plus XDC.

## Netzliste selbst erzeugen

Voraussetzungen: JDK 17, [sbt](https://www.scala-sbt.org/) 1.9.x. Beim **ersten** Lauf lädt sbt
Chisel 6.6.0, den Scala-Compiler und das Backend `firtool` (ca. 1 GB) aus dem Internet in
`~/.cache/coursier` und `~/.cache/llvm-firtool`.

Die Elaboration ist ein gewöhnliches Scala-Programm: `sbt` übersetzt die Chisel-Quellen und
startet dann `hu_riscv.TopLevel`, das den Schaltkreis aufbaut und über `firtool` nach
SystemVerilog übersetzt. Ein Aufruf, ein Argument (der Konfigurationsname):

```bash
sbt "runMain hu_riscv.TopLevel IMB"
```

Das Ergebnis liegt danach unter `generated/IMB/TopLevel.sv` (plus `hu_riscv.dts`). Ohne
Argument wird die Konfiguration `I` gebaut, also `generated/I/TopLevel.sv`. Ein unbekannter
Name (z. B. `?`) bricht ab und listet alle gültigen Konfigurationsnamen auf.
Der erste Lauf dauert inkl. Kompilieren ca. 1–2 Minuten, jeder weitere ca. eine Minute, weil
sbt jedes Mal eine neue JVM startet. Wer mehrere Konfigurationen hintereinander baut, startet
einmal `sbt` ohne Argument und gibt die `runMain`-Zeilen in der sbt-Shell ein; dort dauert
jede weitere Konfiguration nur wenige Sekunden.
Die Konfigurationen sind in `src/main/scala/hu_riscv/Configs.scala` definiert
(`TopParams.all`), die Parameter in `TopParams.scala`. Wer eine eigene Variante will,
trägt sie dort ein. **Achtung:** `clkHz` (50 MHz) muss zum Takt passen, den der Wrapper liefert,
sonst stimmt die UART-Baudrate nicht.

## Verzeichnisstruktur

```
build.sbt, project/          sbt-Build (Chisel 6.6.0, Scala 2.13.15)
src/main/scala/hu_riscv/     Prozessor: Pipeline, CSR, Peripherie, TopLevel, Konfigurationen
src/main/scala/tessera/      Systolic-Array-Beschleuniger (nur in IM_TESSERA-Konfigurationen)
src/main/scala/pld/          programmierbare Logikeinheit (nur in *_PL-Konfigurationen)
src/Bootloader/              Bootloader (C/Assembler) + instruction_mem.hex, wird bei der
                             Elaboration als BootROM-Inhalt eingelesen
dependencies/hardfloat/      Berkeley HardFloat (F-Erweiterung), eigene Lizenz, siehe NOTICE
prebuilt/                    fertige Netzlisten + Device-Tree (hu_riscv.dts) je Konfiguration,
                             software/: beide Beispielprogramme fertig übersetzt (RV32I)
fpga/nexys_video/            block_design/ (Skript, Hülle, XDC), rtl_wrapper/ (Alternative), Digilent-Master-XDC
software/uart_loader.py      Programm über UART in den laufenden Prozessor laden
software/hello/              Beispielprogramm Hello World (UART, beendet sich über SIMULATION_END)
software/lauflicht/          Beispielprogramm Lauflicht (LEDs über GPO, Timer mtime, endlos)
Doc/                         Schritt-für-Schritt-Anleitung (Textdatei)
```

## Wie der Prozessor benutzt wird

Nach dem Reset startet HU_Risc-v bei Adresse 0 im **BootROM**. Der Bootloader sendet `B` über
die UART (115200 8N1) und wartet dann auf ein Programm: erst ein Rahmen `IMEM` + Länge +
Befehlsworte, dann `DMEM` + Länge + Datenbytes. `software/uart_loader.py` schickt genau das:

```bash
pip3 install pyserial
python3 software/uart_loader.py prebuilt/software/hello --port /dev/ttyUSB1   # Port: der höhere der beiden neuen Einträge in ls /dev/ttyUSB*
```

Danach springt der Bootloader nach `0x8000_0000` und das Programm läuft; seine UART-Ausgabe
erscheint im Terminal des Loaders.
Die Beispielprogramme liegen fertig übersetzt (RV32I) unter `prebuilt/software/`; wer den
Quelltext in `software/hello/` oder `software/lauflicht/` ändert, übersetzt mit
`make -C software/<Name>` neu (braucht `riscv32-unknown-elf-gcc`) und lädt dann aus `software/<Name>`.

Speicherkarte (Auszug, alle Konfigurationen):

| Adresse | Was |
|---|---|
| `0x0000_0000` | Datenspeicher (128 KiB; der Bootloader lädt davon maximal 32 KiB), beim Boot: BootROM auf dem Befehlsport |
| `0x8000_0000` | Befehlsspeicher (128 KiB) |
| `0x0200_0000` | ACLINT (mtime, mtimecmp, msip) |
| `0x0C00_0000` | PLIC |
| `0x6400_0FF8` | **GPO** – 16 Bit Ausgang, Bits 0..7 liegen auf den LEDs |
| `0x6400_0F04` | SIMULATION_END – ein Schreibzugriff setzt `io_END`, der Wrapper löst einen Reset aus |
| `0x6600_0000` | SPI-Master |
| `0x6700_0000` | I2C-Master |
| `0x6800_0000` | Watchdog |
| `0x6900_0000` | UART 16550 (reg-shift 2) |

Die vollständige Karte mit allen Registern steht in `src/main/scala/hu_riscv/AddressMap.scala`,
die für die jeweilige Konfiguration passende Peripherieliste in `prebuilt/<Konfig>/hu_riscv.dts`.

## Lizenz

HU_Risc-v: BSD-3-Clause (`LICENSE`), Humboldt-Universität zu Berlin.
Fremdkomponenten (HardFloat, UART-Kern, Digilent-XDC) behalten ihre Lizenzen, siehe `NOTICE`.
