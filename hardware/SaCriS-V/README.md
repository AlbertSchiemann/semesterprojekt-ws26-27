# SaCriS-V — bare-metal core distribution

SaCriS-V (Safety-Critical RISC-V) is a parameterised 32-bit RISC-V processor generator written in
Chisel 6: RV32I base, optional M, B (Zba/Zbb/Zbc/Zbs), C and F extensions, dual issue, a 5-stage
pipeline, ACLINT timer (mtime/mtimecmp/msip), PLIC, 16550 UART, SPI and I2C masters, watchdog,
16-bit GPO and a BootROM that loads programs over the UART.

This repository is the **course distribution**: it contains exactly what is needed to generate
the processor as a single SystemVerilog file (`TopLevel.sv`), put it on a Digilent Nexys Video FPGA
board and run bare-metal C programs on it, including a demo for the board's OLED display. The
step-by-step guide (German) is `Kurzanleitung_Nexys_Video.txt`. The research material of the
full project (WCET analysis, functional-safety evaluation, fault-injection campaigns, ASIC flows,
Verilator testbench, benchmarks, documentation corpus) is not part of it.

The sources come from the full repository
(<https://gitlab.informatik.hu-berlin.de/wuebbent/SaCriS-V>), with the PL unit and the Tessera
accelerator removed and the comments reduced to a one-line description per file plus the
parameter and address-map annotations. The fully commented sources, the design documents and the
measurements live in that repository.

Licence: BSD 3-Clause (`LICENSE`), Humboldt-Universität zu Berlin. Third-party components
(Berkeley HardFloat, the UART core, the Digilent XDC) keep their own licences, see `NOTICE`.

## Quick start without any toolchain

Ready-made netlists are under `prebuilt/`:

| File | Configuration | Content |
|---|---|---|
| `prebuilt/I_SPI/TopLevel.sv` | `I_SPI` | RV32I + SPI master (5 MHz) for the OLED; default for the course |
| `prebuilt/IMB_SPI/TopLevel.sv` | `IMB_SPI` | RV32I + M (multiply/divide) + B (bit manipulation) + SPI master |

Both have the same port list, so the FPGA files under `fpga/nexys_video/` work for either.
Each directory also holds `sacris_v.dts`, a device tree describing that configuration's peripherals
and addresses. The example programs are included compiled (RV32I) under `prebuilt/software/`.

## Generating the netlist yourself

Prerequisites: JDK 17 and [sbt](https://www.scala-sbt.org/) 1.9.x. The first run downloads Chisel
6.6.0, the Scala compiler and the `firtool` backend (about 1 GB) into `~/.cache`.

```bash
sbt "runMain sacris_v.TopLevel IMB"
```

writes `generated/IMB/TopLevel.sv` and `generated/IMB/sacris_v.dts`. Without an argument the default
configuration `I` is elaborated and the files land at `./TopLevel.sv` and `generated/sacris_v.dts`.
An unknown name (for example `?`) aborts and lists all valid configuration names.

Every invocation starts a fresh JVM, so the first run takes one to two minutes and later runs about
a minute. To build several configurations, start `sbt` once and type the `runMain` lines into the
sbt shell; each further configuration then takes a few seconds.

The configurations are defined in `src/main/scala/sacris_v/Configs.scala` (`TopParams.all`), the
parameters in `TopParams.scala`. The ones most useful for bare-metal work:

| Name | ISA | Notes |
|---|---|---|
| `I_SPI`, `IMB_SPI` | rv32i, rv32im+B | plus SPI master at 5 MHz (the two prebuilt ones) |
| `I`, `IM`, `IB`, `IMB` | rv32i, rv32im, rv32i+B, rv32im+B | single issue, no SPI |
| `IMC`, `IMCB` | plus compressed instructions | |
| `IMF`, `IMFC`, `IMFB`, `IMFCB` | plus single-precision floating point | uses HardFloat |
| `DualI`, `DualIM`, `DualIB`, `DualIMB`, `DualIMF`, `DualIMFB` | as above | dual issue, 64-bit instruction fetch |

The list also contains lockstep (`*_DCLS`, `*_TMR`) variants. They elaborate as well but are
research configurations and not documented here. To add your own, copy an entry in `Configs.scala`. **Note:** `clkHz` (50 MHz) must
match the clock the FPGA wrapper supplies, otherwise the UART baud rate and the mtime rate are
wrong.

## Bare-metal software

Prerequisites: a `riscv32-unknown-elf-gcc` cross compiler on the `PATH` (for example from
[riscv-gnu-toolchain](https://github.com/riscv-collab/riscv-gnu-toolchain), built with
`--with-arch=rv32i_zicsr --with-abi=ilp32`, or a multilib build). The compiler is not part of
this repository.

```bash
export PATH=/path/to/toolchain/bin:$PATH
make -C software/hello          # hello world over the UART, ends via SIMULATION_END
make -C software/lauflicht      # LED chaser on the GPO, timed with mtime, runs forever
make -C software/oled_demo      # text, uptime and a bar on the OLED, runs forever
```

Each produces `instruction_mem.bin` (code, linked at `0x8000_0000`) and `data_mem.bin` (data,
linked at `0x0000_0000`). `start.S` sets up the stack and calls `main`, `linker_script.ld` places
the sections, `mini_printf.c` is a small `printf` that writes to the 16550 UART. For an `IMB`
build use `ARCH=rv32im_zba_zbb_zbc_zbs_zicsr` in `software/lauflicht/Makefile` or edit the
`-march` flags in `software/hello/Makefile`.

Memory map (all configurations; the full register map is in
`src/main/scala/sacris_v/AddressMap.scala`, the per-configuration peripheral list in
`sacris_v.dts`):

| Address | What |
|---|---|
| `0x0000_0000` | data memory (128 KiB; the bootloader loads at most 32 KiB into it); during boot the BootROM is on the instruction port |
| `0x8000_0000` | instruction memory (128 KiB) |
| `0x0200_0000` | ACLINT: `mtime` at `+0xBFF8`, `mtimecmp` at `+0x4000`, `msip` at `+0x0000`; mtime ticks at 1 MHz |
| `0x0C00_0000` | PLIC |
| `0x6400_0FF8` | GPO, 16-bit output; bits 0..7 drive the Nexys Video LEDs |
| `0x6400_0F04` | SIMULATION_END; a write asserts `io_END` and resets the core into the bootloader |
| `0x6600_0000` | SPI master |
| `0x6700_0000` | I2C master |
| `0x6800_0000` | watchdog |
| `0x6900_0000` | UART 16550 (reg-shift 2, 115200 8N1) |

### Loading a program over the UART

After reset the core starts at address 0 in the BootROM. The bootloader (`src/Bootloader/`, whose
`instruction_mem.hex` is read at elaboration time and becomes the ROM contents) sends `B` over
the UART and then waits for a program: a frame `IMEM` + length + instruction words, then `DMEM` +
length + data bytes. `software/uart_loader.py` sends exactly that and afterwards shows the
program's UART output:

```bash
pip3 install pyserial
python3 software/uart_loader.py prebuilt/software/hello --port /dev/ttyUSB0
```

The bootloader then jumps to `0x8000_0000`. If you change the bootloader, rebuild it with
`make -C src/Bootloader` (same cross compiler) and re-elaborate.

## FPGA: Digilent Nexys Video

Files under `fpga/nexys_video/`:

- `block_design/create_project.tcl` builds a Vivado project with an IP Integrator block design:
  100 MHz board clock → Clocking Wizard → 50 MHz core clock, Processor System Reset driven by the
  reset button and by `io_END`, the core as an RTL module, the lower 8 GPO bits on the LEDs, the
  UART on the USB-UART bridge.
- `block_design/sacris_v_ip.v` is a plain-Verilog shell around `TopLevel` (Vivado does not accept a
  SystemVerilog file as the top of an RTL module reference).
- `block_design/nexys_video_bd.xdc` pins for LEDs and UART (clock and reset come from the board
  files).
- `rtl_wrapper/nexys_video_top.sv` + `.xdc`: the alternative without a block design, a hand-written
  top with reset logic that expects a Clocking Wizard IP named `clk_wiz_0`.
- `Nexys-Video-Master.xdc`: Digilent's reference constraints.

```bash
vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl                 # create project
vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl -tclargs build  # plus bitstream
SACRIS_CFG=IMB_SPI vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl  # other config (default I_SPI)
```

The project is created under `vivado_proj/` and uses `prebuilt/<config>/TopLevel.sv`. Tested with
Vivado 2023.2 and the Nexys Video board files 1.2. The board's UART connector appears as one
`/dev/ttyUSB*` entry, the PROG connector as two more (JTAG and a second UART channel).

`fpga/nexys_video/program_fpga.tcl` loads a bitstream over the PROG USB connector (and retries
when the board reports an empty scan chain, which the Nexys Video often does on the first attempt).
Note that Vivado detaches the serial driver from the PROG connector's FT2232H, so use the board's
separate UART connector for the serial link:

```bash
vivado -mode batch -source fpga/nexys_video/program_fpga.tcl -tclargs vivado_proj/sacris_v_nexys.runs/impl_1/design_1_wrapper.bit
```

### On-board OLED (SSD1306, 128x32)

Both FPGA variants route the processor's SPI master to the on-board OLED, so a configuration with
`withSPI` (`I_SPI`, `IMB_SPI`) can drive it; with a configuration without SPI the pins stay at
their reset level and the display remains off. The display has no MISO and its CS# is tied to GND on the board.
Its two power enables are active low and sit on the free bits of the `SPI_GPIO` register
(`0x6600_0008`):

| `SPI_GPIO` bit | Reset | Board signal | Meaning |
|---|---|---|---|
| 0 (CS) | 1 | `oled_vdd` (VDD#) | 0 = logic supply on |
| 1 (DC) | 0 | `oled_dc` | 1 = pixel data, 0 = command |
| 2 (RST) | 1 | `oled_res` (RES#) | 0 = reset |
| 3 (BL) | 0 | `oled_vbat` (VBAT#), inverted | 1 = panel supply on |

The SPI clock is 5 MHz in `I_SPI`/`IMB_SPI` (`spiBaud`); the display allows at most 10 MHz, and at
50 MHz core clock the next possible divider would give 12.5 MHz. `software/oled_demo` follows the
start-up sequence of the Nexys Video reference manual (VDD on, 1 ms, RES# pulse, configuration,
VBAT on, 100 ms, clear, Display On) and then shows text, an uptime counter and a bouncing bar:

```bash
python3 software/uart_loader.py prebuilt/software/oled_demo --port /dev/ttyUSB0
```

Pressing the reset button switches both supplies off at once (the register returns to its reset
value); Digilent recommends Display Off before VBAT off, but the demo has no way to see the button.

## Directory layout

```
build.sbt, project/           sbt build (Chisel 6.6.0, Scala 2.13.15)
src/main/scala/sacris_v/      the processor: pipeline, CSRs, peripherals, TopLevel, configurations
src/Bootloader/               bootloader sources + instruction_mem.hex (read at elaboration)
dependencies/hardfloat/       Berkeley HardFloat (F extension), own licence, see NOTICE
software/                     example programs (hello, lauflicht, oled_demo) and uart_loader.py
prebuilt/                     netlists + device trees for I_SPI and IMB_SPI, compiled example programs
fpga/nexys_video/             Vivado scripts (project/bitstream, programming), Verilog shell, constraints, RTL wrapper
Kurzanleitung_Nexys_Video.txt step-by-step guide for the course (German)
```
