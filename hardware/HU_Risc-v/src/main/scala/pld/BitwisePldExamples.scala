package myCpld.pld

object BitwisePldExamples {

  val rv32Candidate = BitwisePldParams(
    width = 32, nOperands = 3, offsets = Seq(-1, 0, 1), ctrlWidth = 3, terms = 8)

  val rv32CandidateAcc: BitwisePldParams = rv32Candidate.copy(hasAccumulator = true)

  val sha2SigmaTaps: Seq[PldTap] = Seq(
    PldTap(0, 2, wrap = true), PldTap(0, 6, wrap = true), PldTap(0, 7, wrap = true),
    PldTap(0, 11, wrap = true), PldTap(0, 13, wrap = true), PldTap(0, 17, wrap = true),
    PldTap(0, 18, wrap = true), PldTap(0, 19, wrap = true), PldTap(0, 22, wrap = true),
    PldTap(0, 25, wrap = true),
    PldTap(0, 3, wrap = false), PldTap(0, 10, wrap = false))

  val sha2SigmaCandidate = BitwisePldParams(
    width = 32, nOperands = 1, offsets = Seq.empty, ctrlWidth = 2, terms = 16,
    extraTaps = sha2SigmaTaps)

  val RS1 = 0
  val RS2 = 1
  val RD  = 2

  case class Example(
    name:      String,
    semantics: String,
    baseline:  Seq[String],
    usesCtrl:  Boolean,
    program:   BitwisePldParams => BitwisePldBitstream
  ) {
    def baselineCount: Int = baseline.length
  }

  val all: Seq[Example] = Seq(

    Example("sha256_ch",
      "o = (a & b) ^ (~a & c)   -- SHA-2 Ch(e,f,g): rd = Ch(rs1, rs2, rd)",
      Seq("and  t0, rs1, rs2", "andn t1, rd, rs1", "xor  rd, t0, t1"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)

        .setTerm(0, Map(p.operandInput(RS1, 0) -> true,  p.operandInput(RS2, 0) -> true))
        .setTerm(1, Map(p.operandInput(RS1, 0) -> false, p.operandInput(RD, 0)  -> true))),

    Example("sha256_maj",
      "o = (a & b) | (a & c) | (b & c)   -- SHA-2 Maj: rd = Maj(rs1, rs2, rd)",
      Seq("and t0, rs1, rs2", "or  t1, rs1, rs2", "and t1, t1, rd", "or  rd, t0, t1"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.operandInput(RS1, 0) -> true, p.operandInput(RS2, 0) -> true))
        .setTerm(1, Map(p.operandInput(RS1, 0) -> true, p.operandInput(RD, 0)  -> true))
        .setTerm(2, Map(p.operandInput(RS2, 0) -> true, p.operandInput(RD, 0)  -> true))),

    Example("keccak_chi",
      "o = c ^ (~a & b)   -- Keccak/SHA-3 chi step, also Ascon's S-box core: rd ^= ~rs1 & rs2",
      Seq("andn t0, rs2, rs1", "xor  rd, rd, t0"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)

        .setTerm(0, Map(p.operandInput(RD, 0) -> true,  p.operandInput(RS1, 0) -> true))
        .setTerm(1, Map(p.operandInput(RD, 0) -> true,  p.operandInput(RS2, 0) -> false))
        .setTerm(2, Map(p.operandInput(RD, 0) -> false, p.operandInput(RS1, 0) -> false,
                        p.operandInput(RS2, 0) -> true))),

    Example("ct_select",
      "o = (c & a) | (~c & b)   -- constant-time bitwise select: rd = rd ? rs1 : rs2 per bit (rd = mask)",
      Seq("xor t0, rs1, rs2", "and t0, t0, rd", "xor rd, t0, rs2"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.operandInput(RD, 0) -> true,  p.operandInput(RS1, 0) -> true))
        .setTerm(1, Map(p.operandInput(RD, 0) -> false, p.operandInput(RS2, 0) -> true))),

    Example("xor3",
      "o = a ^ b ^ c   -- three-way XOR (Keccak theta uses chains of these): rd = rs1 ^ rs2 ^ rd",
      Seq("xor t0, rs1, rs2", "xor rd, t0, rd"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.operandInput(RS1, 0) -> true,  p.operandInput(RS2, 0) -> false, p.operandInput(RD, 0) -> false))
        .setTerm(1, Map(p.operandInput(RS1, 0) -> false, p.operandInput(RS2, 0) -> true,  p.operandInput(RD, 0) -> false))
        .setTerm(2, Map(p.operandInput(RS1, 0) -> false, p.operandInput(RS2, 0) -> false, p.operandInput(RD, 0) -> true))
        .setTerm(3, Map(p.operandInput(RS1, 0) -> true,  p.operandInput(RS2, 0) -> true,  p.operandInput(RD, 0) -> true))),

    Example("gray_encode",
      "o = a ^ (a >> 1), i.e. bit i: a_i ^ a_{i+1}   -- Gray code step",
      Seq("srli t0, rs1, 1", "xor  rd, rs1, t0"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.operandInput(RS1, 0) -> true,  p.operandInput(RS1, 1) -> false))
        .setTerm(1, Map(p.operandInput(RS1, 0) -> false, p.operandInput(RS1, 1) -> true))),

    Example("run_starts",
      "o = a & ~(a << 1), i.e. bit i: a_i & ~a_{i-1}   -- first bit of every run of ones",
      Seq("slli t0, rs1, 1", "andn rd, rs1, t0"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.operandInput(RS1, 0) -> true, p.operandInput(RS1, -1) -> false))),

    Example("rule30",
      "o_i = a_{i-1} ^ (a_i | a_{i+1})   -- Wolfram rule 30 CA step (PRNG-grade chaos), zero boundary",
      Seq("slli t0, rs1, 1", "srli t1, rs1, 1", "or   t1, rs1, t1", "xor  rd, t0, t1"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.operandInput(RS1, -1) -> true,  p.operandInput(RS1, 0) -> false, p.operandInput(RS1, 1) -> false))
        .setTerm(1, Map(p.operandInput(RS1, -1) -> false, p.operandInput(RS1, 0) -> true))
        .setTerm(2, Map(p.operandInput(RS1, -1) -> false, p.operandInput(RS1, 1) -> true))),

    Example("smear1",
      "o = a | (a << 1) | (a >> 1)   -- 1-neighbourhood dilation (bitboards, sieves)",
      Seq("slli t0, rs1, 1", "srli t1, rs1, 1", "or   t0, t0, t1", "or   rd, rs1, t0"),
      usesCtrl = false,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.operandInput(RS1, -1) -> true))
        .setTerm(1, Map(p.operandInput(RS1, 0)  -> true))
        .setTerm(2, Map(p.operandInput(RS1, 1)  -> true))),

    Example("sha256_ch_maj_packed",
      "ctrl bit 0 = 0: o = Ch(a,b,c); ctrl bit 0 = 1: o = Maj(a,b,c)   -- both SHA-256 round functions in ONE bitstream, selected by funct. " +
        "Per application the software cost is that of the selected function (3 for Ch, 4 for Maj; listed: Maj); " +
        "the packed win is that BOTH stay resident in one 200-bit configuration, switched per instruction with zero reconfiguration",
      Seq("and t0, rs1, rs2", "or  t1, rs1, rs2", "and t1, t1, rd", "or  rd, t0, t1"),
      usesCtrl = true,
      p => new BitwisePldBitstream(p)
        .setTerm(0, Map(p.ctrlInput(0) -> false, p.operandInput(RS1, 0) -> true,  p.operandInput(RS2, 0) -> true))
        .setTerm(1, Map(p.ctrlInput(0) -> false, p.operandInput(RS1, 0) -> false, p.operandInput(RD, 0)  -> true))
        .setTerm(2, Map(p.ctrlInput(0) -> true,  p.operandInput(RS1, 0) -> true,  p.operandInput(RS2, 0) -> true))
        .setTerm(3, Map(p.ctrlInput(0) -> true,  p.operandInput(RS1, 0) -> true,  p.operandInput(RD, 0)  -> true))
        .setTerm(4, Map(p.ctrlInput(0) -> true,  p.operandInput(RS2, 0) -> true,  p.operandInput(RD, 0)  -> true)))
  )

  val keccakXor3ChiPacked: Example = Example("keccak_xor3_chi_packed",
    "ctrl bit 0 = 0: o = a ^ b ^ c (xor3); ctrl bit 0 = 1: o = c ^ (~a & b) (chi) -- Keccak theta+chi / Ascon S-box resident in one bitstream",
    Seq("xor rd, rd, rs1", "xor rd, rd, rs2"),
    usesCtrl = true,
    p => new BitwisePldBitstream(p)

      .setTerm(0, Map(p.ctrlInput(0) -> false, p.operandInput(RS1, 0) -> true,  p.operandInput(RS2, 0) -> false, p.operandInput(RD, 0) -> false))
      .setTerm(1, Map(p.ctrlInput(0) -> false, p.operandInput(RS1, 0) -> false, p.operandInput(RS2, 0) -> true,  p.operandInput(RD, 0) -> false))
      .setTerm(2, Map(p.ctrlInput(0) -> false, p.operandInput(RS1, 0) -> false, p.operandInput(RS2, 0) -> false, p.operandInput(RD, 0) -> true))
      .setTerm(3, Map(p.ctrlInput(0) -> false, p.operandInput(RS1, 0) -> true,  p.operandInput(RS2, 0) -> true,  p.operandInput(RD, 0) -> true))

      .setTerm(4, Map(p.ctrlInput(0) -> true, p.operandInput(RD, 0) -> true,  p.operandInput(RS1, 0) -> true))
      .setTerm(5, Map(p.ctrlInput(0) -> true, p.operandInput(RD, 0) -> true,  p.operandInput(RS2, 0) -> false))
      .setTerm(6, Map(p.ctrlInput(0) -> true, p.operandInput(RD, 0) -> false, p.operandInput(RS1, 0) -> false, p.operandInput(RS2, 0) -> true)))

  val sha2SigmaPacked: Example = Example("sha2_sigma_packed",
    "ctrl 0..3 select sigma0 / sigma1 / Sigma0 / Sigma1 of rs1 (formulas above); one resident bitstream for the whole SHA-256 sigma family",
    Seq("rori t0, rs1, 2", "rori t1, rs1, 13", "rori t2, rs1, 22", "xor t0, t0, t1", "xor rd, t0, t2"),
    usesCtrl = true,
    p => {
      val bs = new BitwisePldBitstream(p)
      val funcs = Seq(Seq(7, 18, 3), Seq(17, 19, 10), Seq(2, 13, 22), Seq(6, 11, 25))
      val parities = Seq(Seq(true, false, false), Seq(false, true, false),
                         Seq(false, false, true), Seq(true, true, true))
      for ((taps, v) <- funcs.zipWithIndex; (pol, t) <- parities.zipWithIndex) {
        val literals = taps.zip(pol).map { case (d, s) => p.operandInput(0, d) -> s }.toMap ++
          Map(p.ctrlInput(0) -> ((v & 1) == 1), p.ctrlInput(1) -> ((v & 2) == 2))
        bs.setTerm(v * 4 + t, literals)
      }
      bs
    })

  def summary: String = {
    val header = f"${"example"}%-22s ${"PL"}%2s ${"SW"}%2s  baseline"
    val lines = all.map { e =>
      f"${e.name}%-22s  1 ${e.baselineCount}%2d  ${e.baseline.mkString("; ")}"
    }
    (Seq(rv32Candidate.summary, "", header) ++ lines ++
      Seq("", sha2SigmaCandidate.summary,
        f"${sha2SigmaPacked.name}%-22s  1  5  (per application; all four functions resident, ctrl-selected)")
    ).mkString("\n")
  }

  def main(args: Array[String]): Unit = println(summary)
}
