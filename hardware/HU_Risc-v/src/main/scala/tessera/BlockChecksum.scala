package tessera

import chisel3._
import chisel3.util._

class Tag(p: TesseraParams) extends Bundle {
  val valid  = Bool()
  val isLimb = Bool()
  val limb   = UInt(p.limbIdxBits.W)
  val last   = Bool()
}

class BlockChecksum(p: TesseraParams) extends Module {
  require(p.block)
  val io = IO(new Bundle {

    val xIn      = Input(Vec(p.rows, SInt(p.dataWidth.W)))
    val psIn     = Input(Vec(p.cols, SInt(p.accWidth.W)))
    val xFire    = Input(Bool())
    val swapReq  = Input(Bool())
    val endBlock = Input(Bool())
    val ready    = Output(Bool())
    val inject   = Output(Valid(Vec(p.rows, SInt(p.dataWidth.W))))
    val injectIdx  = Output(UInt(p.limbIdxBits.W))
    val injectLast = Output(Bool())

    val yA   = Input(Vec(p.cols, SInt(p.accWidth.W)))
    val tagA = Input(new Tag(p))

    val blockValid  = Output(Bool())
    val colMismatch = Output(Vec(p.cols, Bool()))
  })

  val sIdle :: sInject :: sDrain :: sFinal :: Nil = Enum(4)
  val state = RegInit(sIdle)

  val xacc  = RegInit(VecInit(Seq.fill(p.rows)(0.S(p.xaccWidth.W))))
  val psacc = RegInit(VecInit(Seq.fill(p.cols)(0.S(p.accWidth.W))))
  val yacc  = RegInit(VecInit(Seq.fill(p.cols)(0.S(p.accWidth.W))))
  val ycacc = RegInit(VecInit(Seq.fill(p.cols)(0.S(p.accWidth.W))))
  val nRows = RegInit(0.U(log2Ceil(p.maxBlockRows + 1).W))
  val limb  = RegInit(0.U(p.limbIdxBits.W))

  val closeBefore = state === sIdle && io.swapReq && nRows =/= 0.U
  io.ready := state === sIdle && !closeBefore

  when(io.xFire) {
    for (i <- 0 until p.rows) xacc(i)  := xacc(i)  + io.xIn(i)
    for (j <- 0 until p.cols) psacc(j) := psacc(j) + io.psIn(j)
    nRows := nRows + 1.U
  }
  val full   = (nRows +& io.xFire.asUInt) === p.maxBlockRows.U
  val endReq = state === sIdle &&
    (closeBefore || ((io.endBlock || full) && (nRows =/= 0.U || io.xFire)))
  when(endReq) { state := sInject; limb := 0.U }

  val digits = Wire(Vec(p.limbs, Vec(p.rows, SInt(p.dataWidth.W))))
  for (k <- 0 until p.limbs; i <- 0 until p.rows) {
    val bits = xacc(i).asUInt
    val lo   = k * p.limbBits
    if (k < p.limbs - 1) digits(k)(i) := Cat(0.U(1.W), bits(lo + p.limbBits - 1, lo)).asSInt
    else                 digits(k)(i) := bits(p.xaccWidth - 1, lo).asSInt.pad(p.dataWidth)
  }
  io.inject.valid := state === sInject
  io.inject.bits  := digits(limb)
  io.injectIdx    := limb
  io.injectLast   := limb === (p.limbs - 1).U
  when(state === sInject) {
    limb := limb + 1.U
    when(io.injectLast) { state := sDrain }
  }

  val shifted = Wire(Vec(p.cols, SInt(p.accWidth.W)))
  for (j <- 0 until p.cols)
    shifted(j) := MuxLookup(io.tagA.limb, 0.S)(
      (0 until p.limbs).map(k => k.U -> (io.yA(j) << (k * p.limbBits))(p.accWidth - 1, 0).asSInt))

  when(io.tagA.valid && !io.tagA.isLimb) {
    for (j <- 0 until p.cols) yacc(j) := yacc(j) + io.yA(j)
  }
  when(io.tagA.valid && io.tagA.isLimb) {
    for (j <- 0 until p.cols) ycacc(j) := ycacc(j) + shifted(j)
    when(io.tagA.last) { state := sFinal }
  }

  io.blockValid := state === sFinal
  for (j <- 0 until p.cols) io.colMismatch(j) := yacc(j) =/= (ycacc(j) + psacc(j))
  when(state === sFinal) {
    xacc.foreach(_ := 0.S); psacc.foreach(_ := 0.S); yacc.foreach(_ := 0.S); ycacc.foreach(_ := 0.S)
    nRows := 0.U
    state := sIdle
  }
}
