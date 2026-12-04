package tessera.pld

import chisel3._

class BitwiseSop(val p: BitwisePldParams) extends RawModule {
  val io = IO(new Bundle {
    val ops    = Input(Vec(p.nOperands, UInt(p.width.W)))
    val ctrl   = Input(UInt(math.max(p.ctrlWidth, 1).W))
    val config = Input(Vec(p.configBits, Bool()))
    val result = Output(UInt(p.width.W))
  })

  private val ctrlBits: Seq[Bool] =
    if (p.ctrlWidth > 0) io.ctrl.asBools.take(p.ctrlWidth) else Seq.empty

  private def tapBit(t: PldTap, i: Int): Bool = {
    val pos = i + t.offset
    if (t.wrap) io.ops(t.op)(((pos % p.width) + p.width) % p.width)
    else if (pos >= 0 && pos < p.width) io.ops(t.op)(pos)
    else false.B
  }

  private val resultBits = (0 until p.width).map { i =>
    val slice = Module(new ProductTermBlock(p.sliceInputs, p.terms, 1, programmableOr = false))
    for ((t, j) <- p.allTaps.zipWithIndex) slice.io.inputs(j) := tapBit(t, i)
    for ((c, j) <- ctrlBits.zipWithIndex) slice.io.inputs(p.ctrlInput(j)) := c
    require(slice.configBits == p.configBits, "slice configuration accounting mismatch")
    slice.io.config := io.config
    slice.io.outputs(0)
  }
  io.result := VecInit(resultBits).asUInt
}
