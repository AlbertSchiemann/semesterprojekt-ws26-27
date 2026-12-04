package tessera.pld

import chisel3._

class ProductTermBlock(val nInputs: Int, val nTerms: Int, val nOutputs: Int,
                       val programmableOr: Boolean) extends RawModule {
  require(nInputs > 0 && nTerms > 0 && nOutputs > 0, "PTB dimensions must be positive")
  require(programmableOr || nTerms >= nOutputs,
    "a fixed OR plane needs at least one product term per output")

  val termConfigBits: Int = 2 * nInputs + 1
  val andPlaneBits:   Int = nTerms * termConfigBits
  val orPlaneBits:    Int = if (programmableOr) nOutputs * nTerms else 0
  val configBits:     Int = andPlaneBits + orPlaneBits

  val io = IO(new Bundle {
    val inputs  = Input(Vec(nInputs, Bool()))
    val config  = Input(Vec(configBits, Bool()))
    val outputs = Output(Vec(nOutputs, Bool()))
  })

  private val terms = Seq.tabulate(nTerms) { t =>
    val pt = Module(new ProductTerm(nInputs))
    pt.io.inputs := io.inputs
    for (b <- 0 until termConfigBits) {
      pt.io.config(b) := io.config(t * termConfigBits + b)
    }
    pt.io.y
  }

  if (programmableOr) {
    for (o <- 0 until nOutputs) {
      val masked = Seq.tabulate(nTerms) { t =>
        terms(t) && io.config(andPlaneBits + o * nTerms + t)
      }
      io.outputs(o) := masked.reduce(_ || _)
    }
  } else {

    val base = nTerms / nOutputs
    val rest = nTerms % nOutputs
    var cursor = 0
    for (o <- 0 until nOutputs) {
      val take = base + (if (o < rest) 1 else 0)
      io.outputs(o) := terms.slice(cursor, cursor + take).reduce(_ || _)
      cursor += take
    }
  }
}
