package myCpld.pld

import chisel3.RawModule
import _root_.circt.stage.ChiselStage

object Emit {
  def verilog(gen: => RawModule, targetDir: String): Unit =
    ChiselStage.emitSystemVerilogFile(
      gen,
      args = Array("--target-dir", targetDir),
      firtoolOpts = Array(
        "-disable-all-randomization",
        "-strip-debug-info",
        "--lowering-options=disallowLocalVariables,disallowPackedArrays",
      ),
    )
}
