package tessera.pld

import chisel3._

class ProductTerm(val nInputs: Int) extends RawModule {
  require(nInputs > 0, "a product term needs at least one input")

  val configBits: Int = 2 * nInputs + 1

  val io = IO(new Bundle {
    val inputs = Input(Vec(nInputs, Bool()))
    val config = Input(Vec(configBits, Bool()))
    val y      = Output(Bool())
  })

  private val valid    = io.config(0)
  private val literals = Seq.tabulate(nInputs) { j =>
    val includeTrue = io.config(1 + 2 * j)
    val includeComp = io.config(2 + 2 * j)

    (!includeTrue || io.inputs(j)) && (!includeComp || !io.inputs(j))
  }

  io.y := valid && literals.reduce(_ && _)
}
