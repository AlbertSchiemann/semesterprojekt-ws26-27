# Bitstream ueber den PROG-USB-Anschluss des Nexys Video laden (JTAG, fluechtig).
#
#   vivado -mode batch -source fpga/nexys_video/program_fpga.tcl -tclargs <datei.bit>
#
# Ohne Argument wird der Bitstream des Block-Design-Projekts genommen.

set here [file dirname [file normalize [info script]]]
set bit  [expr {[llength $argv] > 0 ? [lindex $argv 0]
              : "$here/../../vivado_proj/sacris_v_nexys.runs/impl_1/design_1_wrapper.bit"}]
if {![file exists $bit]} { error "Bitstream $bit fehlt." }

open_hw_manager
connect_hw_server -allow_non_jtag
# Das Nexys Video meldet beim ersten Oeffnen oft eine leere Scan-Kette;
# dann Server neu verbinden und noch einmal versuchen.
set dev ""
for {set versuch 1} {$versuch <= 3 && $dev eq ""} {incr versuch} {
  if {[catch {open_hw_target} msg]} {
    puts "==> Versuch $versuch: $msg"
    catch {close_hw_target}
    disconnect_hw_server
    after 1000
    connect_hw_server -allow_non_jtag
    continue
  }
  set dev [lindex [get_hw_devices xc7a200t*] 0]
  if {$dev eq ""} { puts "==> Versuch $versuch: kein xc7a200t in der Kette"; close_hw_target; after 1000 }
}
if {$dev eq ""} { error "Kein FPGA gefunden (Board eingeschaltet? PROG-Kabel?)." }
current_hw_device $dev
set_property PROGRAM.FILE $bit $dev
puts "==> Programmiere $dev mit $bit"
program_hw_device $dev
puts "==> fertig: [get_property PROGRAM.FILE $dev]"
close_hw_manager
