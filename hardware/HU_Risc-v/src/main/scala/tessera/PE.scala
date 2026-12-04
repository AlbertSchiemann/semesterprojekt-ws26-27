package tessera

import chisel3._

class PE(p: TesseraParams, wWidth: Int = -1, psWidth: Int = -1) extends Module {
  val wW  = if (wWidth  > 0) wWidth  else p.dataWidth
  val psW = if (psWidth > 0) psWidth else p.accWidth

  val io = IO(new Bundle {
    val aIn     = Input(SInt(p.dataWidth.W))
    val aOut    = Output(SInt(p.dataWidth.W))
    val swapIn  = Input(Bool())
    val swapOut = Output(Bool())
    val wIn     = Input(SInt(wW.W))
    val wOut    = Output(SInt(wW.W))
    val loadW   = Input(Bool())
    val psIn    = Input(SInt(psW.W))
    val psOut   = Output(SInt(psW.W))
    val cfg     = if (p.configBits > 0) Some(Input(Vec(p.configBits, Bool()))) else None
    val ctrl    = if (p.ctrlBits > 0) Some(Input(UInt(p.ctrlBits.W))) else None

    val fault   = if (p.faultInject) Some(Input(UInt(psW.W))) else None
  })

  val wShadow = RegInit(0.S(wW.W))
  val w       = RegInit(0.S(wW.W))
  when(io.loadW) { wShadow := io.wIn }
  io.wOut := wShadow

  val wUse = Mux(io.swapIn, wShadow, w)
  when(io.swapIn) { w := wShadow }

  io.aOut    := RegNext(io.aIn, 0.S)
  io.swapOut := RegNext(io.swapIn, false.B)

  val next    = p.cell.combine(p, io.aIn, wUse, io.psIn, io.cfg, io.ctrl)
  val faulted = io.fault.map(f => (next.pad(psW).asUInt ^ f).asSInt).getOrElse(next)
  io.psOut := RegNext(faulted, 0.S)
}
