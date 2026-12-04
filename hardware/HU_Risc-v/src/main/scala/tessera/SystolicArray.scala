package tessera

import chisel3._
import chisel3.util._

class CfgWrite(p: TesseraParams) extends Bundle {
  val addr = UInt(p.cfgAddrBits.W)
  val data = UInt(p.dataWidth.W)
}

class ArrayIn(p: TesseraParams) extends Bundle {
  val a     = Vec(p.rows, SInt(p.dataWidth.W))
  val ps    = if (p.psumIn) Some(Vec(p.cols, SInt(p.accWidth.W))) else None
  val swapW = Bool()
}

class AbftIO(p: TesseraParams) extends Bundle {

  val rowMismatch = Output(Bool())

  val syndrome    = Output(SInt(p.accWidth.W))

  val endBlock    = if (p.block) Some(Input(Bool())) else None

  val blockValid  = if (p.block) Some(Output(Bool())) else None
  val colMismatch = if (p.block) Some(Output(Vec(p.cols, Bool()))) else None
}

class SystolicArray(val p: TesseraParams) extends Module {
  val io = IO(new Bundle {
    val loadW    = Input(Bool())
    val wIn      = Input(Vec(p.cols, SInt(p.dataWidth.W)))
    val loadSafe = Output(Bool())
    val aIn      = Flipped(Decoupled(new ArrayIn(p)))
    val out      = Valid(Vec(p.cols, SInt(p.accWidth.W)))
    val cfgWrite = if (p.configBits > 0) Some(Input(Valid(new CfgWrite(p)))) else None
    val ctrl     = if (p.ctrlBits > 0) Some(Input(UInt(p.ctrlBits.W))) else None
    val abft     = if (p.hasAbft) Some(new AbftIO(p)) else None
    val fault    = if (p.faultInject) Some(Input(Valid(new FaultCmd(p)))) else None
  })

  val mesh = Module(new Mesh(p))
  mesh.io.loadW := io.loadW
  for (j <- 0 until p.cols) mesh.io.wIn(j) := io.wIn(j)
  if (p.hasAbft) {

    mesh.io.wIn(p.cols) := io.wIn.map(_.pad(p.wcWidth)).reduce(_ + _)
  }
  (mesh.io.ctrl  zip io.ctrl).foreach  { case (d, s) => d := s }
  (mesh.io.fault zip io.fault).foreach { case (d, s) => d := s }

  (mesh.io.cfg zip io.cfgWrite).foreach { case (cfgPort, wr) =>
    val config = RegInit(VecInit(Seq.fill(p.configBits)(false.B)))
    when(wr.valid) {
      for (c <- 0 until p.configBits) {
        when(wr.bits.addr === (c / p.dataWidth).U) {
          config(c) := wr.bits.data(c % p.dataWidth)
        }
      }
    }
    cfgPort := config
  }

  val blockChk = if (p.block) Some(Module(new BlockChecksum(p))) else None
  io.aIn.ready := blockChk.map(_.io.ready).getOrElse(true.B)

  val inject    = blockChk.map(_.io.inject)
  val injecting = inject.map(_.valid).getOrElse(false.B)
  val psInRow   = io.aIn.bits.ps.getOrElse(VecInit(Seq.fill(p.cols)(p.cell.zero(p))))

  val aSel  = Wire(Vec(p.rows, SInt(p.dataWidth.W)))
  val psSel = Wire(Vec(p.cols, SInt(p.accWidth.W)))
  for (i <- 0 until p.rows)
    aSel(i) := inject.map(inj => Mux(inj.valid, inj.bits(i), io.aIn.bits.a(i))).getOrElse(io.aIn.bits.a(i))
  for (j <- 0 until p.cols)
    psSel(j) := Mux(injecting, p.cell.zero(p), psInRow(j))
  val swapSel = io.aIn.fire && io.aIn.bits.swapW

  val tagIn = Wire(new Tag(p))
  tagIn.valid  := io.aIn.fire || injecting
  tagIn.isLimb := injecting
  tagIn.limb   := blockChk.map(_.io.injectIdx).getOrElse(0.U)
  tagIn.last   := blockChk.map(_.io.injectLast).getOrElse(false.B)

  for (i <- 0 until p.rows) {
    mesh.io.aIn(i)    := ShiftRegister(aSel(i), i, 0.S, true.B)
    mesh.io.swapIn(i) := ShiftRegister(swapSel, i, false.B, true.B)
  }

  for (j <- 0 until p.cols)
    mesh.io.psIn(j) := ShiftRegister(psSel(j), j, 0.S, true.B)
  if (p.hasAbft)
    mesh.io.psIn(p.cols) := ShiftRegister(psSel.reduce(_ + _), p.cols, 0.S, true.B)

  val sinceSwap = RegInit(p.meshLatency.U(log2Ceil(p.meshLatency + 1).W))
  when(swapSel) { sinceSwap := 1.U }
    .elsewhen(sinceSwap =/= p.meshLatency.U) { sinceSwap := sinceSwap + 1.U }
  io.loadSafe := sinceSwap === p.meshLatency.U && !swapSel

  val outA = Wire(Vec(p.cols, SInt(p.accWidth.W)))
  for (j <- 0 until p.cols)
    outA(j) := ShiftRegister(mesh.io.psOut(j), p.physCols - 1 - j, 0.S, true.B)
  val tagA = ShiftRegister(tagIn, p.meshLatency, 0.U.asTypeOf(new Tag(p)), true.B)

  blockChk.foreach { b =>
    b.io.xIn      := io.aIn.bits.a
    b.io.psIn     := psInRow
    b.io.xFire    := io.aIn.fire
    b.io.swapReq  := io.aIn.valid && io.aIn.bits.swapW
    b.io.endBlock := io.abft.get.endBlock.get
    b.io.yA       := outA
    b.io.tagA     := tagA
    io.abft.get.blockValid.get  := b.io.blockValid
    io.abft.get.colMismatch.get := b.io.colMismatch
  }

  io.abft match {
    case None =>
      io.out.bits  := outA
      io.out.valid := tagA.valid
    case Some(abft) =>
      val checksumA = mesh.io.psOut(p.cols)
      val sumA      = outA.reduce(_ + _)
      val syndromeA = sumA - checksumA
      io.out.bits      := RegNext(outA)
      io.out.valid     := RegNext(tagA.valid && !tagA.isLimb, false.B)
      abft.rowMismatch := RegNext(syndromeA =/= 0.S, false.B)
      abft.syndrome    := RegNext(syndromeA, 0.S)
  }
}
