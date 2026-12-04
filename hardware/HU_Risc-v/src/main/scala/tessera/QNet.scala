package tessera

import scala.io.Source

case class QLayer(w: Seq[Seq[BigInt]], bias: Seq[BigInt], mult: Seq[BigInt], shift: Seq[Int], relu: Boolean) {
  val k: Int = w.length
  val n: Int = w.head.length
  require(w.forall(_.length == n), "ragged weight matrix")
  require(bias.length == n && mult.length == n && shift.length == n, "per-channel parameters must have n entries")
}

case class QNet(layers: Seq[QLayer]) {
  require(layers.nonEmpty)
  layers.sliding(2).foreach { case Seq(a, b) => require(a.n == b.k, s"layer shapes do not chain: ${a.n} -> ${b.k}"); case _ => }
  val inputs:  Int = layers.head.k
  val outputs: Int = layers.last.n
}

object QNet {

  def parse(lines: Iterator[String]): QNet = {
    val it = lines.map(_.trim).filter(l => l.nonEmpty && !l.startsWith("#"))
    def ints(l: String): Seq[BigInt] = l.split("\\s+").drop(1).map(BigInt(_)).toSeq
    val nLayers = it.next().split("\\s+")(1).toInt
    val layers = (0 until nLayers).map { _ =>
      val Array(_, k, n, relu) = it.next().split("\\s+")
      val bias  = ints(it.next()); val mult = ints(it.next()); val shift = ints(it.next()).map(_.toInt)
      val w = (0 until k.toInt).map(_ => it.next().split("\\s+").map(BigInt(_)).toSeq)
      require(w.forall(_.length == n.toInt))
      QLayer(w, bias, mult, shift, relu == "1")
    }
    QNet(layers)
  }
  def load(path: String): QNet = { val s = Source.fromFile(path); try parse(s.getLines()) finally s.close() }
  def loadResource(name: String): QNet = {
    val in = getClass.getResourceAsStream(name)
    require(in != null, s"resource $name not found")
    val s = Source.fromInputStream(in); try parse(s.getLines()) finally s.close()
  }
}

case class Tiling(rows: Int, cols: Int, mTile: Int, m: Int, k: Int, n: Int) {
  val kTiles: Int = (k + rows - 1) / rows
  val nTiles: Int = (n + cols - 1) / cols
  val mTiles: Int = (m + mTile - 1) / mTile
  def mRows(mt: Int): Int = math.min(mTile, m - mt * mTile)
  def nCols(nt: Int): Int = math.min(cols, n - nt * cols)

  def wTile(w: Seq[Seq[BigInt]], kt: Int, nt: Int): Seq[Seq[BigInt]] =
    (0 until rows).map { i => (0 until cols).map { j =>
      val (ki, nj) = (kt * rows + i, nt * cols + j)
      if (ki < k && nj < n) w(ki)(nj) else BigInt(0)
    }}

  def xTile(x: Seq[Seq[BigInt]], mt: Int, kt: Int): Seq[Seq[BigInt]] =
    (0 until mRows(mt)).map { r => (0 until rows).map { i =>
      val ki = kt * rows + i
      if (ki < k) x(mt * mTile + r)(ki) else BigInt(0)
    }}

  def colParam[T](v: Seq[T], nt: Int, pad: T): Seq[T] = (0 until cols).map(j => if (nt * cols + j < n) v(nt * cols + j) else pad)

  def passes: Int = mTiles * nTiles * kTiles
  def summary: String = s"M $m x K $k x N $n on ${rows}x$cols, mTile $mTile: $mTiles x $nTiles x $kTiles = $passes passes"
}
