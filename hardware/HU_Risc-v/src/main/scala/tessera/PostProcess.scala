package tessera

import chisel3._
import chisel3.util._

case class PostParams(outWidth: Int = 8, multWidth: Int = 16, shiftBits: Int = 6) {
  require(outWidth >= 2 && multWidth >= 1 && shiftBits >= 1)
}

class PostConfig(p: TesseraParams, pp: PostParams) extends Bundle {
  val bias   = Vec(p.cols, SInt(p.accWidth.W))
  val mult   = Vec(p.cols, UInt(pp.multWidth.W))
  val shift  = Vec(p.cols, UInt(pp.shiftBits.W))
  val relu   = Bool()
}

class PostProcess(p: TesseraParams, pp: PostParams) extends Module {
  val io = IO(new Bundle {
    val cfg = Input(new PostConfig(p, pp))
    val in  = Flipped(Valid(Vec(p.cols, SInt(p.accWidth.W))))
    val q   = Valid(Vec(p.cols, SInt(pp.outWidth.W)))
    val raw = Valid(Vec(p.cols, SInt(p.accWidth.W)))
  })
  val latency = 3

  val sum1   = Reg(Vec(p.cols, SInt(p.accWidth.W)))
  val valid1 = RegNext(io.in.valid, false.B)
  val raw1   = RegNext(io.in.bits)
  for (j <- 0 until p.cols) sum1(j) := io.in.bits(j) + io.cfg.bias(j)

  val prodW  = p.accWidth + pp.multWidth + 1
  val prod2  = Reg(Vec(p.cols, SInt(prodW.W)))
  val valid2 = RegNext(valid1, false.B)
  val raw2   = RegNext(raw1)
  for (j <- 0 until p.cols) prod2(j) := sum1(j) * io.cfg.mult(j).zext

  val qMax = ((BigInt(1) << (pp.outWidth - 1)) - 1).S(pp.outWidth.W)
  val qMin = (-(BigInt(1) << (pp.outWidth - 1))).S(pp.outWidth.W)
  val q3 = Reg(Vec(p.cols, SInt(pp.outWidth.W)))
  for (j <- 0 until p.cols) {
    val sh    = io.cfg.shift(j)
    val round = Mux(sh === 0.U, 0.U, 1.U << (sh - 1.U)).zext
    val v     = (prod2(j) +& round) >> sh
    val r     = Mux(io.cfg.relu && v < 0.S, 0.S, v)
    q3(j) := Mux(r > qMax, qMax, Mux(r < qMin, qMin, r(pp.outWidth - 1, 0).asSInt))
  }
  io.q.valid   := RegNext(valid2, false.B)
  io.q.bits    := q3
  io.raw.valid := io.q.valid
  io.raw.bits  := RegNext(raw2)
}
