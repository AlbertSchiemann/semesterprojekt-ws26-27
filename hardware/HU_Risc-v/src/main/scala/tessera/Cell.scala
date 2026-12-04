package tessera

import chisel3._
import chisel3.util._
import tessera.pld._

object Twos {
  def toU(v: BigInt, width: Int): BigInt = if (v < 0) v + (BigInt(1) << width) else v
  def toS(u: BigInt, width: Int): BigInt = if (u.testBit(width - 1)) u - (BigInt(1) << width) else u
}

trait Cell {
  def name: String

  def check(p: TesseraParams): Unit = {}

  def configBits(p: TesseraParams): Int = 0

  def ctrlBits(p: TesseraParams): Int = 0

  def zero(p: TesseraParams): SInt

  def combine(p: TesseraParams, a: SInt, w: SInt, psIn: SInt,
              cfg: Option[Vec[Bool]], ctrl: Option[UInt]): SInt

  def goldenZero(p: TesseraParams): BigInt
  def goldenCombine(p: TesseraParams, a: BigInt, w: BigInt, psIn: BigInt,
                    cfg: Seq[Boolean], ctrl: BigInt): BigInt
}

case object MacCell extends Cell {
  val name = "mac"
  override def check(p: TesseraParams): Unit =
    require(p.accWidth >= p.safeAccWidth,
      s"accWidth=${p.accWidth} too small for MAC: ${p.rows} products of ${p.dataWidth}-bit values need >= ${p.safeAccWidth} bits")
  def zero(p: TesseraParams): SInt = 0.S(p.accWidth.W)
  def combine(p: TesseraParams, a: SInt, w: SInt, psIn: SInt,
              cfg: Option[Vec[Bool]], ctrl: Option[UInt]): SInt = {
    val sum = psIn +& (a * w)
    sum(psIn.getWidth - 1, 0).asSInt
  }
  def goldenZero(p: TesseraParams): BigInt = 0
  def goldenCombine(p: TesseraParams, a: BigInt, w: BigInt, psIn: BigInt,
                    cfg: Seq[Boolean], ctrl: BigInt): BigInt = psIn + a * w
}

case object MinPlusCell extends Cell {
  val name = "minplus"
  override def check(p: TesseraParams): Unit =
    require(p.accWidth >= p.dataWidth + 2,
      s"accWidth=${p.accWidth} too small for min-plus: need >= dataWidth+2 = ${p.dataWidth + 2}")
  def inf(p: TesseraParams): BigInt = (BigInt(1) << (p.accWidth - 1)) - 1
  def zero(p: TesseraParams): SInt = inf(p).S(p.accWidth.W)
  def combine(p: TesseraParams, a: SInt, w: SInt, psIn: SInt,
              cfg: Option[Vec[Bool]], ctrl: Option[UInt]): SInt = {
    val s = Wire(SInt(psIn.getWidth.W))
    s := a +& w
    Mux(psIn < s, psIn, s)
  }
  def goldenZero(p: TesseraParams): BigInt = inf(p)
  def goldenCombine(p: TesseraParams, a: BigInt, w: BigInt, psIn: BigInt,
                    cfg: Seq[Boolean], ctrl: BigInt): BigInt = (a + w) min psIn
}

case class PldCell(terms: Int = 4, offsets: Seq[Int] = Seq(0), wrapEdges: Boolean = false,
                   ctrlWidth: Int = 0, psTop: BigInt = 0) extends Cell {
  val name = "pld"
  def pldParams(p: TesseraParams): BitwisePldParams = BitwisePldParams(
    width = p.dataWidth, nOperands = 3, offsets = offsets, ctrlWidth = ctrlWidth,
    terms = terms, wrapEdges = wrapEdges)
  override def check(p: TesseraParams): Unit =
    require(p.accWidth == p.dataWidth, "PldCell is bitwise: accWidth must equal dataWidth")
  override def configBits(p: TesseraParams): Int = pldParams(p).configBits
  override def ctrlBits(p: TesseraParams): Int = ctrlWidth

  def zero(p: TesseraParams): SInt = psTop.S(p.accWidth.W)
  def combine(p: TesseraParams, a: SInt, w: SInt, psIn: SInt,
              cfg: Option[Vec[Bool]], ctrl: Option[UInt]): SInt = {
    val sop = Module(new BitwiseSop(pldParams(p)))
    sop.io.ops(PldCell.A)  := a.asUInt
    sop.io.ops(PldCell.W)  := w.asUInt
    sop.io.ops(PldCell.PS) := psIn.asUInt
    sop.io.config := cfg.get
    sop.io.ctrl   := ctrl.getOrElse(0.U)
    sop.io.result.asSInt
  }
  def goldenZero(p: TesseraParams): BigInt = psTop
  def goldenCombine(p: TesseraParams, a: BigInt, w: BigInt, psIn: BigInt,
                    cfg: Seq[Boolean], ctrl: BigInt): BigInt = {
    val n = p.dataWidth
    val r = BitwisePldModel(pldParams(p), cfg)
      .eval(Seq(Twos.toU(a, n), Twos.toU(w, n), Twos.toU(psIn, n)), ctrl)
    Twos.toS(r, n)
  }
}

object PldCell {

  val A  = 0
  val W  = 1
  val PS = 2
}
