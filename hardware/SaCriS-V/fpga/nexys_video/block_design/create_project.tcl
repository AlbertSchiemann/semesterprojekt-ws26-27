# SaCriS-V auf dem Digilent Nexys Video: Vivado-Projekt und Block Design per Skript.
#
# Aufruf aus dem Projektverzeichnis:
#   vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl
#     -> legt vivado_proj/sacris_v_nexys.xpr an (Block Design fertig, validiert, Wrapper, XDC)
#   vivado -mode batch -source fpga/nexys_video/block_design/create_project.tcl -tclargs build
#     -> zusaetzlich Synthese, Implementierung und Bitstream
#   SACRIS_CFG=IMB_SPI vivado -mode batch -source ...   -> andere Konfiguration (Standard: I_SPI)
#
# Oder in der Vivado-GUI: Tcl Console -> source <Pfad zu>/create_project.tcl
#
# Die nummerierten Abschnitte sind im README unter "FPGA" beschrieben.
# Dort steht zu jedem Schritt, warum er noetig ist.

set here  [file dirname [file normalize [info script]]]
set kurs  [file normalize $here/../../..]
set cfg   [expr {[info exists ::env(SACRIS_CFG)] ? $::env(SACRIS_CFG) : "I_SPI"}]
set proj  $kurs/vivado_proj
set build [expr {[info exists argv] && [lsearch -exact $argv build] >= 0}]

set netlist $kurs/prebuilt/$cfg/TopLevel.sv
if {![file exists $netlist]} {
  error "Netzliste $netlist fehlt. Konfiguration $cfg erst mit 'sbt \"runMain sacris_v.TopLevel $cfg\"' erzeugen und nach prebuilt/$cfg/ kopieren."
}
puts "==> Projekt: $kurs"
puts "==> Konfiguration: $cfg ($netlist)"

# ---------------------------------------------------------------------------
# 1. Projekt fuer das Board anlegen (Artix-7 XC7A200T, Board-Files Nexys Video 1.2)
# ---------------------------------------------------------------------------
create_project sacris_v_nexys $proj -part xc7a200tsbg484-1 -force
set_property board_part digilentinc.com:nexys_video:part0:1.2 [current_project]

# ---------------------------------------------------------------------------
# 2. Quellen: die Netzliste des Prozessors und die Verilog-Huelle darum
# ---------------------------------------------------------------------------
add_files -norecurse [list $netlist $here/sacris_v_ip.v]
update_compile_order -fileset sources_1

# ---------------------------------------------------------------------------
# 3. Block Design aufbauen
# ---------------------------------------------------------------------------
create_bd_design design_1

# 3.1 Takt: 100 MHz vom Board -> Clocking Wizard -> 50 MHz fuer den Prozessor
set sys_clock [create_bd_port -dir I -type clk -freq_hz 100000000 sys_clock]
set clk_wiz [create_bd_cell -type ip -vlnv xilinx.com:ip:clk_wiz:6.0 clk_wiz_0]
set_property -dict [list \
  CONFIG.USE_BOARD_FLOW            {true} \
  CONFIG.CLK_IN1_BOARD_INTERFACE   {sys_clock} \
  CONFIG.RESET_BOARD_INTERFACE     {reset} \
  CONFIG.CLKOUT1_REQUESTED_OUT_FREQ {50.000} \
  CONFIG.RESET_TYPE                {ACTIVE_LOW} \
  CONFIG.USE_LOCKED                {true} \
] $clk_wiz
connect_bd_net [get_bd_ports sys_clock] [get_bd_pins clk_wiz_0/clk_in1]

# 3.2 Reset: Taster CPU_RESETN (low-aktiv, asynchron) -> Processor System Reset
#     -> high-aktiver, synchroner Reset fuer den Prozessor
set reset [create_bd_port -dir I -type rst reset]
set_property CONFIG.POLARITY {ACTIVE_LOW} $reset
set psr [create_bd_cell -type ip -vlnv xilinx.com:ip:proc_sys_reset:5.0 proc_sys_reset_0]
set_property CONFIG.C_AUX_RESET_HIGH {1} $psr   ;# aux_reset_in ist io_END, high-aktiv
connect_bd_net [get_bd_ports reset]          [get_bd_pins clk_wiz_0/resetn] [get_bd_pins proc_sys_reset_0/ext_reset_in]
connect_bd_net [get_bd_pins clk_wiz_0/clk_out1] [get_bd_pins proc_sys_reset_0/slowest_sync_clk]
connect_bd_net [get_bd_pins clk_wiz_0/locked]   [get_bd_pins proc_sys_reset_0/dcm_locked]

# 3.3 SaCriS-V als RTL-Modul einfuegen (ueber die Verilog-Huelle sacris_v_ip)
set cpu [create_bd_cell -type module -reference sacris_v_ip sacris_v_ip_0]
connect_bd_net [get_bd_pins clk_wiz_0/clk_out1]              [get_bd_pins sacris_v_ip_0/clock]
connect_bd_net [get_bd_pins proc_sys_reset_0/peripheral_reset] [get_bd_pins sacris_v_ip_0/reset]
connect_bd_net [get_bd_pins sacris_v_ip_0/io_END]            [get_bd_pins proc_sys_reset_0/aux_reset_in]

# 3.4 Ungenutzte Eingaenge auf festen Pegel legen (jeder Eingang braucht eine Quelle)
set c0 [create_bd_cell -type ip -vlnv xilinx.com:ip:xlconstant:1.1 const_zero]
set_property -dict [list CONFIG.CONST_WIDTH {1}  CONFIG.CONST_VAL {0}] $c0
set c1 [create_bd_cell -type ip -vlnv xilinx.com:ip:xlconstant:1.1 const_one]
set_property -dict [list CONFIG.CONST_WIDTH {1}  CONFIG.CONST_VAL {1}] $c1
set crv [create_bd_cell -type ip -vlnv xilinx.com:ip:xlconstant:1.1 const_reset_vector]
set_property -dict [list CONFIG.CONST_WIDTH {32} CONFIG.CONST_VAL {0}] $crv
connect_bd_net [get_bd_pins const_zero/dout]         [get_bd_pins sacris_v_ip_0/io_faultIRQ] [get_bd_pins sacris_v_ip_0/io_spi_miso]
connect_bd_net [get_bd_pins const_one/dout]          [get_bd_pins sacris_v_ip_0/io_i2c_sda_i]
connect_bd_net [get_bd_pins const_reset_vector/dout] [get_bd_pins sacris_v_ip_0/io_reset_vector]
# io_timerIRQ, io_seg, io_an, io_i2c_* sind Ausgaenge und bleiben offen.

# 3.5 LEDs: die unteren 8 der 16 GPO-Bits nach aussen
set slice [create_bd_cell -type ip -vlnv xilinx.com:ip:xlslice:1.0 xlslice_0]
set_property -dict [list CONFIG.DIN_WIDTH {16} CONFIG.DIN_FROM {7} CONFIG.DIN_TO {0} CONFIG.DOUT_WIDTH {8}] $slice
create_bd_port -dir O -from 7 -to 0 led
connect_bd_net [get_bd_pins sacris_v_ip_0/io_GPO] [get_bd_pins xlslice_0/Din]
connect_bd_net [get_bd_pins xlslice_0/Dout]       [get_bd_ports led]

# 3.6 UART nach aussen (Portnamen muessen zur XDC passen)
create_bd_port -dir O uart16550_tx
create_bd_port -dir I uart16550_rx
connect_bd_net [get_bd_pins sacris_v_ip_0/io_uart16550_tx] [get_bd_ports uart16550_tx]
connect_bd_net [get_bd_ports uart16550_rx]                 [get_bd_pins sacris_v_ip_0/io_uart16550_rx]

# 3.7 OLED (SSD1306, 128x32) ueber den SPI-Master des Prozessors (Konfiguration
#     mit withSPI, z. B. I_SPI). Das Display hat keinen MISO und CS# liegt auf
#     dem Board fest auf Masse. Die beiden Versorgungsfreigaben VDD# und VBAT#
#     sind low-aktiv und haengen an den freien GPIO-Bits des SPI-Blocks:
#       SPI_GPIO Bit 0 (CS,  Reset 1) -> oled_vdd   (0 = VDD an)
#       SPI_GPIO Bit 1 (DC)           -> oled_dc
#       SPI_GPIO Bit 2 (RST, Reset 1) -> oled_res   (RES#, 0 = Reset)
#       SPI_GPIO Bit 3 (BL,  Reset 0) -> oled_vbat  invertiert (1 = VBAT an)
#     Nach dem Reset sind damit beide Versorgungen aus. Siehe software/oled_demo.
foreach port {oled_sclk oled_sdin oled_dc oled_res oled_vdd oled_vbat} {
  create_bd_port -dir O $port
}
connect_bd_net [get_bd_pins sacris_v_ip_0/io_spi_sclk] [get_bd_ports oled_sclk]
connect_bd_net [get_bd_pins sacris_v_ip_0/io_spi_mosi] [get_bd_ports oled_sdin]
connect_bd_net [get_bd_pins sacris_v_ip_0/io_spi_dc]   [get_bd_ports oled_dc]
connect_bd_net [get_bd_pins sacris_v_ip_0/io_spi_rst]  [get_bd_ports oled_res]
connect_bd_net [get_bd_pins sacris_v_ip_0/io_spi_cs]   [get_bd_ports oled_vdd]
set vbat_not [create_bd_cell -type ip -vlnv xilinx.com:ip:util_vector_logic:2.0 oled_vbat_not]
set_property -dict [list CONFIG.C_OPERATION {not} CONFIG.C_SIZE {1}] $vbat_not
connect_bd_net [get_bd_pins sacris_v_ip_0/io_spi_bl] [get_bd_pins oled_vbat_not/Op1]
connect_bd_net [get_bd_pins oled_vbat_not/Res]       [get_bd_ports oled_vbat]

# 3.8 Pruefen und speichern
regenerate_bd_layout
validate_bd_design
save_bd_design

# ---------------------------------------------------------------------------
# 4. HDL-Wrapper um das Block Design erzeugen und zum Top machen
# ---------------------------------------------------------------------------
make_wrapper -files [get_files design_1.bd] -top
add_files -norecurse $proj/sacris_v_nexys.gen/sources_1/bd/design_1/hdl/design_1_wrapper.v
set_property top design_1_wrapper [current_fileset]
update_compile_order -fileset sources_1

# ---------------------------------------------------------------------------
# 5. Pins zuordnen: XDC als Constraint (nicht als Design Source)
# ---------------------------------------------------------------------------
add_files -fileset constrs_1 -norecurse $here/nexys_video_bd.xdc

# ---------------------------------------------------------------------------
# 6. Optional: Synthese, Implementierung, Bitstream
# ---------------------------------------------------------------------------
if {$build} {
  generate_target all [get_files design_1.bd]
  launch_runs synth_1 -jobs 4
  wait_on_run synth_1
  launch_runs impl_1 -to_step write_bitstream -jobs 4
  wait_on_run impl_1
  puts "==> Status: [get_property STATUS [get_runs impl_1]]"
  puts "==> Bitstream: [glob -nocomplain $proj/sacris_v_nexys.runs/impl_1/*.bit]"
} else {
  puts "==> Projekt angelegt: $proj/sacris_v_nexys.xpr"
  puts "==> Oeffnen mit: vivado $proj/sacris_v_nexys.xpr   (Bitstream: -tclargs build)"
}
close_project
