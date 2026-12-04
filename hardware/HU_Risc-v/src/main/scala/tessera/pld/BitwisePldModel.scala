package tessera.pld

object BitwisePldModel {

  def apply(p: BitwisePldParams, config: Seq[Boolean]): BitwisePldModel =
    new BitwisePldModel(p, config.toIndexedSeq)

  def apply(bs: BitwisePldBitstream): BitwisePldModel =
    new BitwisePldModel(bs.p, bs.toSeq.toIndexedSeq)

  def fromWords(p: BitwisePldParams, words: Seq[BigInt]): BitwisePldModel = {
    require(words.length == p.configWords,
      s"${words.length} configuration words, the fabric takes ${p.configWords}")
    require(words.forall(w => w >= 0 && w < (BigInt(1) << p.width)),
      s"configuration word does not fit the ${p.width}-bit port")
    val bits = IndexedSeq.tabulate(p.configBits)(c => words(c / p.width).testBit(c % p.width))
    new BitwisePldModel(p, bits)
  }
}

final class BitwisePldModel(val p: BitwisePldParams, config: IndexedSeq[Boolean]) {
  require(config.length == p.configBits,
    s"${config.length} configuration bits, the fabric has ${p.configBits}")

  private val wordMax = BigInt(1) << p.width

  private var accState: BigInt = 0
  def acc: BigInt = accState
  def acc_=(v: BigInt): Unit = {
    require(p.hasAccumulator, "accumulator state on a fabric without accumulator")
    require(v >= 0 && v < wordMax, s"accumulator value does not fit ${p.width} bits")
    accState = v
  }

  private def termEval(t: Int, inputs: Array[Boolean]): Boolean = {
    val base = t * p.termConfigBits
    config(base) && (0 until p.sliceInputs).forall { j =>
      val includeTrue = config(base + 1 + 2 * j)
      val includeComp = config(base + 2 + 2 * j)
      (!includeTrue || inputs(j)) && (!includeComp || !inputs(j))
    }
  }

  def eval(ops: Seq[BigInt], ctrl: BigInt = 0, accSel: Boolean = false): BigInt = {
    require(ops.length == p.nOperands, s"${ops.length} operands, the fabric has ${p.nOperands}")
    require(ops.forall(v => v >= 0 && v < wordMax), s"operand does not fit ${p.width} bits")
    require(ctrl >= 0 && ctrl < (BigInt(1) << math.max(p.ctrlWidth, 1)),
      s"ctrl value $ctrl does not fit ${p.ctrlWidth} bits")
    require(!accSel || p.hasAccumulator, "accSel on a fabric without accumulator")

    val effOps = (0 until p.nOperands).map { op =>
      if (p.hasAccumulator && accSel && op == p.nOperands - 1) acc else ops(op)
    }
    def tapBit(t: PldTap, i: Int): Boolean = {
      val pos = i + t.offset
      if (t.wrap) effOps(t.op).testBit(((pos % p.width) + p.width) % p.width)
      else if (pos >= 0 && pos < p.width) effOps(t.op).testBit(pos)
      else false
    }
    var result = BigInt(0)
    for (i <- 0 until p.width) {
      val inputs = new Array[Boolean](p.sliceInputs)
      for ((t, j) <- p.allTaps.zipWithIndex) inputs(j) = tapBit(t, i)
      for (j <- 0 until p.ctrlWidth) inputs(p.ctrlInput(j)) = ctrl.testBit(j)
      if ((0 until p.terms).exists(t => termEval(t, inputs))) result = result.setBit(i)
    }
    result
  }

  def step(ops: Seq[BigInt], ctrl: BigInt = 0, accSel: Boolean = false,
           accLoad: Boolean = false, accWrite: Option[BigInt] = None): BigInt = {
    require(p.hasAccumulator || (!accSel && !accLoad && accWrite.isEmpty),
      "accumulator controls on a fabric without accumulator")
    accWrite.foreach(v => require(v >= 0 && v < wordMax, s"accumulator value does not fit ${p.width} bits"))
    val result = eval(ops, ctrl, accSel)
    if (accLoad) acc = result
    accWrite.foreach(v => acc = v)
    result
  }

  def describe: String = {
    def inputName(j: Int): String = {
      if (j < p.allTaps.length) {
        val t = p.allTaps(j)
        val off = if (t.offset == 0) "" else f"${t.offset}%+d"
        s"op${t.op}(i$off${if (t.wrap) ",wrap" else ""})"
      } else s"ctrl${j - p.allTaps.length}"
    }
    val terms = (0 until p.terms).flatMap { t =>
      val base = t * p.termConfigBits
      if (!config(base)) None
      else {
        val lits = (0 until p.sliceInputs).flatMap { j =>
          (config(base + 1 + 2 * j), config(base + 2 + 2 * j)) match {
            case (false, false) => None
            case (true,  false) => Some(inputName(j))
            case (false, true)  => Some("!" + inputName(j))
            case (true,  true)  => Some("0")
          }
        }
        Some(s"  term $t: " + (if (lits.isEmpty) "1" else lits.mkString(" & ")))
      }
    }
    if (terms.isEmpty) "  constant 0 (no valid term)" else terms.mkString("\n")
  }
}
