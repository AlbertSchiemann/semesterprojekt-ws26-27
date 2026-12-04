package tessera.pld

class BitwisePldBitstream(val p: BitwisePldParams) {
  private val bits = Array.fill(p.configBits)(false)

  def setTerm(term: Int, literals: Map[Int, Boolean], valid: Boolean = true): BitwisePldBitstream = {
    require(term >= 0 && term < p.terms, s"product term $term out of range (${p.terms} terms)")
    val base = term * p.termConfigBits
    bits(base) = valid
    for ((input, polarity) <- literals) {
      require(input >= 0 && input < p.sliceInputs, s"literal input $input out of range")
      bits(base + 1 + 2 * input) = polarity
      bits(base + 2 + 2 * input) = !polarity
    }
    this
  }

  def toSeq: Seq[Boolean] = bits.toSeq

  def toWords: Seq[BigInt] = (0 until p.configWords).map { w =>
    (0 until p.width).foldLeft(BigInt(0)) { (acc, b) =>
      val c = w * p.width + b
      if (c < p.configBits && bits(c)) acc.setBit(b) else acc
    }
  }

  def shiftOrder: Seq[Boolean] = bits.reverse.toSeq

  def toBinaryString: String = bits.reverse.map(b => if (b) '1' else '0').mkString
}
