package myCpld.pld

import chisel3._
import chisel3.util.Valid

class BitwisePldCfgWrite(val p: BitwisePldParams) extends Bundle {
  val addr = UInt(p.cfgAddrBits.W)
  val data = UInt(p.width.W)
}

class BitwisePld(val p: BitwisePldParams) extends Module {
  val io = IO(new Bundle {
    val ops    = Input(Vec(p.nOperands, UInt(p.width.W)))
    val ctrl   = Input(UInt(math.max(p.ctrlWidth, 1).W))
    val result = Output(UInt(p.width.W))

    val cfgWrite = if (p.cfgWordPort) Some(Input(Valid(new BitwisePldCfgWrite(p)))) else None

    val cfgShift = if (p.cfgScanPort) Some(Input(Bool())) else None
    val cfgIn    = if (p.cfgScanPort) Some(Input(Bool())) else None
    val cfgOut   = if (p.cfgScanPort) Some(Output(Bool())) else None

    val accSel   = if (p.hasAccumulator) Some(Input(Bool())) else None
    val accLoad  = if (p.hasAccumulator) Some(Input(Bool())) else None
    val accWrite = if (p.hasAccumulator) Some(Input(Valid(UInt(p.width.W)))) else None
    val acc      = if (p.hasAccumulator) Some(Output(UInt(p.width.W))) else None
  })

  private val config = RegInit(VecInit(Seq.fill(p.configBits)(false.B)))

  if (p.cfgScanPort) {
    when(io.cfgShift.get) {
      config(0) := io.cfgIn.get
      for (i <- 1 until p.configBits) {
        config(i) := config(i - 1)
      }
    }
    io.cfgOut.get := config(p.configBits - 1)
  }

  io.cfgWrite.foreach { w =>
    when(w.valid) {
      for (c <- 0 until p.configBits) {
        when(w.bits.addr === (c / p.width).U) {
          config(c) := w.bits.data(c % p.width)
        }
      }
    }
  }

  private val accReg = if (p.hasAccumulator) Some(RegInit(0.U(p.width.W))) else None

  private val effOps: Seq[UInt] = (0 until p.nOperands).map { op =>
    accReg match {
      case Some(a) if op == p.nOperands - 1 => Mux(io.accSel.get, a, io.ops(op))
      case _                                => io.ops(op)
    }
  }

  private val ctrlBits: Seq[Bool] =
    if (p.ctrlWidth > 0) io.ctrl.asBools.take(p.ctrlWidth) else Seq.empty

  private def tapBit(t: PldTap, i: Int): Bool = {
    val pos = i + t.offset
    if (t.wrap) effOps(t.op)(((pos % p.width) + p.width) % p.width)
    else if (pos >= 0 && pos < p.width) effOps(t.op)(pos)
    else false.B
  }

  private val resultBits = (0 until p.width).map { i =>
    val slice = Module(new ProductTermBlock(p.sliceInputs, p.terms, 1, programmableOr = false))
    for ((t, j) <- p.allTaps.zipWithIndex) {
      slice.io.inputs(j) := tapBit(t, i)
    }
    for ((c, j) <- ctrlBits.zipWithIndex) {
      slice.io.inputs(p.ctrlInput(j)) := c
    }
    require(slice.configBits == p.configBits, "slice configuration accounting mismatch")
    slice.io.config := config
    slice.io.outputs(0)
  }
  private val resultWire = VecInit(resultBits).asUInt
  io.result := resultWire

  accReg.foreach { a =>
    when(io.accLoad.get) { a := resultWire }

    when(io.accWrite.get.valid) { a := io.accWrite.get.bits }
    io.acc.get := a
  }
}

object BitwisePldMain extends App {
  val params = BitwisePldParams()
  println(params.summary)
  Emit.verilog(new BitwisePld(params), "generated")
}
