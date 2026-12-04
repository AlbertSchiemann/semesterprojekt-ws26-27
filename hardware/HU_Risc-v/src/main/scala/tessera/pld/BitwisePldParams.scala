// Vendored unchanged (except the package line) from HU_Risc-v src/main/scala/pld/BitwisePldParams.scala on 2026-09-23.
/*
 * Parameters and configuration-bit layout for the bitwise-replicated
 * product-term fabric.
 *
 * The flat fabric (PldFabric) over two 32-bit operands measures 15.6 ns and
 * 0.31 mm^2 on sky130 -- unusable as a single-cycle functional unit. This
 * variant instead replicates ONE small sum-of-products function over every
 * bit position of the operands, the way AVX-512 vpternlog applies one
 * three-input function to all lanes. A slice sees a handful of inputs (the
 * operand bits at its own position, optionally at neighbouring positions,
 * plus broadcast control bits) instead of all of them, and all slices share
 * a single configuration, so the configuration cost is independent of the
 * operand width.
 *
 * A slice input is a "tap": operand `op` at relative bit `offset`, with an
 * edge semantic per tap -- zero-fill (shift-like) or wrap-around
 * (rotate-like). `offsets`/`wrapEdges` describe the regular case, the same
 * taps on every operand; `extraTaps` adds irregular taps to individual
 * operands, which is what makes rotation-rich single-operand functions such
 * as the SHA-256 sigma family affordable (12 taps on operand 0 instead of
 * 12 taps on all three operands).
 *
 * With `hasAccumulator` the fabric carries one width-bit accumulator
 * register: per operation the host may substitute it for the last operand
 * (accSel) and/or capture the result into it (accLoad), which chains
 * reductions such as Keccak theta's five-way XOR at one op per cycle. The
 * accumulator is host-visible state (read/write port) so a core can expose
 * it as a CSR and context-switch it.
 *
 * As with PldParams, this class is the single source of truth for the
 * configuration layout and the slice-input ordering: the hardware, the
 * bitstream builder and any host software must derive indices from here
 * rather than recomputing them.
 *
 * Author: Thorben Wuebbenhorst (wuebbent@informatik.hu-berlin.de)
 */

package tessera.pld

import chisel3.util.log2Ceil

/**
 * One irregular slice input: operand `op` at relative bit `offset`. A slice
 * at position i reads operand bit i+offset; `wrap` selects the edge
 * semantic (true = wrap around modulo width, i.e. a rotate; false =
 * out-of-range reads 0, i.e. a shift).
 */
case class PldTap(op: Int, offset: Int, wrap: Boolean = false)

case class BitwisePldParams(
  width:       Int      = 32,             // bit slices = operand width = result width
  nOperands:   Int      = 2,              // register operands (2 = R-type rs1/rs2)
  offsets:     Seq[Int] = Seq(-1, 0, 1),  // regular taps: EVERY operand gets these
  ctrlWidth:   Int      = 3,              // broadcast control bits (e.g. funct bits)
  terms:       Int      = 8,              // product terms per slice
  wrapEdges:   Boolean  = false,          // edge semantic of the regular taps
  cfgWordPort: Boolean  = true,           // parallel word-write port (what CSR-based loading uses)
  cfgScanPort: Boolean  = false,          // 1-bit scan chain as in PldFabric
  extraTaps:   Seq[PldTap] = Seq.empty,   // irregular per-operand taps with per-tap edge semantic
  hasAccumulator: Boolean = false         // accumulator register, substitutable for the last operand
) {
  // Note on hasAccumulator with nOperands = 1: the "last operand" rule then
  // substitutes the ONLY operand, so under accSel every tap reads the
  // accumulator -- a unary function of the accumulator itself. That is
  // intended (e.g. iterating a CA step or a sigma function on accumulated
  // state without touching the register file).
  require(width > 0, "width must be positive")
  require(nOperands > 0, "need at least one operand")
  require(offsets.nonEmpty || extraTaps.nonEmpty, "need at least one tap")
  require(offsets.distinct.length == offsets.length, "regular tap offsets must be distinct")
  require(offsets.forall(d => d.abs < width), "tap offsets must be smaller than the width")
  require(extraTaps.forall(t => t.offset.abs < width), "extra tap offsets must be smaller than the width")
  require(extraTaps.forall(t => t.op >= 0 && t.op < nOperands), "extra tap operand out of range")
  require(extraTaps.forall(t => !offsets.contains(t.offset)),
    "an extra tap must not duplicate a regular tap offset (the regular taps already cover every operand)")
  require(extraTaps.map(t => (t.op, t.offset)).distinct.length == extraTaps.length,
    "extra taps must be distinct in (operand, offset)")
  require(ctrlWidth >= 0, "ctrlWidth must not be negative")
  require(terms > 0, "need at least one product term")
  require(cfgWordPort || cfgScanPort, "need at least one way to load the configuration")

  /**
   * Every tap in slice-input order: the regular taps first (operand-major,
   * offsets in declaration order, edge semantic = wrapEdges), then the extra
   * taps in declaration order. The control bits follow after all taps.
   */
  val allTaps: Seq[PldTap] =
    (for (op <- 0 until nOperands; d <- offsets) yield PldTap(op, d, wrapEdges)) ++ extraTaps

  /** Inputs of one slice: all taps, then the broadcast control bits. */
  val sliceInputs: Int = allTaps.length + ctrlWidth

  /** Slice input index of regular tap `offsetIdx` (index into `offsets`) of operand `op`. */
  def tapIndex(op: Int, offsetIdx: Int): Int = {
    require(op >= 0 && op < nOperands, s"operand $op out of range")
    require(offsetIdx >= 0 && offsetIdx < offsets.length, s"offset index $offsetIdx out of range")
    op * offsets.length + offsetIdx
  }

  /** Slice input index of extra tap `i` (index into `extraTaps`). */
  def extraTapIndex(i: Int): Int = {
    require(i >= 0 && i < extraTaps.length, s"extra tap $i out of range")
    nOperands * offsets.length + i
  }

  /** Slice input index of the tap at relative bit `offset` of operand `op` (regular or extra). */
  def operandInput(op: Int, offset: Int = 0): Int = {
    require(op >= 0 && op < nOperands, s"operand $op out of range")
    val j = offsets.indexOf(offset)
    if (j >= 0) tapIndex(op, j)
    else {
      val k = extraTaps.indexWhere(t => t.op == op && t.offset == offset)
      require(k >= 0, s"(operand $op, offset $offset) is not a configured tap " +
        s"(regular: ${offsets.mkString(",")}; extra: ${extraTaps.mkString(",")})")
      extraTapIndex(k)
    }
  }

  /** Slice input index of broadcast control bit `j`. */
  def ctrlInput(j: Int): Int = {
    require(j >= 0 && j < ctrlWidth, s"control bit $j out of range")
    allTaps.length + j
  }

  /** Configuration bits per product term: two per slice input (true / complement) plus a valid bit. */
  val termConfigBits: Int = 2 * sliceInputs + 1

  /**
   * Total configuration bits. One slice is a ProductTermBlock with a single
   * output and a fixed OR plane -- the per-term valid bits already remove
   * terms from the sum, so a programmable OR mask over one output would be
   * redundant. All slices share this one configuration; that is the point.
   * The accumulator adds no configuration bits: it is controlled per
   * operation by the host, not by the bitstream.
   */
  val configBits: Int = terms * termConfigBits

  /**
   * Word layout of the parallel load port. The word width is the fabric width,
   * which for the intended use (a functional unit inside an XLEN-bit core) is
   * the host's register width. Word w bit b is configuration bit w*width + b;
   * unused high bits of the last word are ignored.
   */
  val configWords: Int = (configBits + width - 1) / width
  val cfgAddrBits: Int = math.max(log2Ceil(configWords), 1)

  /** Human-readable budget, so the cost of a parameter choice is visible before elaboration. */
  def summary: String = Seq(
    s"BitwisePldParams: $width slices, $nOperands operands, regular taps [${offsets.mkString(",")}] " +
      s"(${if (wrapEdges) "wrap" else "zero"}), ${extraTaps.length} extra taps, ctrl $ctrlWidth" +
      (if (hasAccumulator) ", accumulator" else ""),
    s"  slice       = ($sliceInputs inputs, $terms terms, 1 output), fixed OR plane",
    s"  config bits = $configBits ($terms terms x $termConfigBits bits), shared by all slices" +
      s" = $configWords words of $width" +
      s" [${Seq(if (cfgWordPort) Some("word port") else None, if (cfgScanPort) Some("scan chain") else None).flatten.mkString(", ")}]"
  ).mkString("\n")
}
