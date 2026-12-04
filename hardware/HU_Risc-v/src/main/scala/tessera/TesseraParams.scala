package tessera

import chisel3.util.log2Ceil

/** Algorithm-based fault tolerance (Huang & Abraham checksums) for MacCell arrays.
  *
  * Column checksum (always on with ABFT): one extra PE column holds the row
  * sums of W. Every output row is checked at once: sum of the data outputs
  * must equal the checksum column. Detects any single error per output row
  * and reports its value (syndrome).
  *
  * Block (row) checksum (`block = true`): the input rows of a block are
  * accumulated; at the end of the block the accumulated vector is pushed
  * through the array itself, split into digits of dataWidth-1 bits so that
  * the computation stays exact. Its result must equal the accumulated
  * outputs, column by column, which locates the faulty column. Together with
  * the per-row syndrome this identifies (row, column) and the error value.
  *
  * @param block        enable the block checksum
  * @param maxBlockRows a block closes automatically after this many rows
  */
case class AbftParams(block: Boolean = false, maxBlockRows: Int = 256) {
  require(maxBlockRows >= 1, "maxBlockRows must be >= 1")
}

/** Configuration of a Tessera systolic array.
  *
  * The array computes Y = X (*) W over the algebra of `cell` with
  *   X : M x rows   (streamed in, one row of X per cycle)
  *   W : rows x cols (stationary, loaded once)
  *   Y : M x cols   (streamed out, one row of Y per cycle)
  *
  * @param rows        number of PE rows    (= inner dimension K of the matrix product)
  * @param cols        number of PE columns (= output width N)
  * @param dataWidth   bit width of activations and weights (signed)
  * @param accWidth    bit width of partial sums / results (signed)
  * @param cell        what one PE computes: MacCell, MinPlusCell, PldCell(...)
  * @param abft        checksum-based error detection (MacCell only)
  * @param psumIn      accept a partial-sum row with every X row (K tiling, bias)
  * @param faultInject add a port that XORs a mask into one PE's partial sum (for experiments)
  */
case class TesseraParams(
  rows:        Int  = 4,
  cols:        Int  = 4,
  dataWidth:   Int  = 8,
  accWidth:    Int  = 32,
  cell:        Cell = MacCell,
  abft:        Option[AbftParams] = None,
  psumIn:      Boolean = false,
  faultInject: Boolean = false,
) {
  require(rows >= 1 && cols >= 1, "rows and cols must be >= 1")
  require(dataWidth >= 2, "dataWidth must be >= 2")
  require(accWidth >= dataWidth, "accWidth must be >= dataWidth")

  /** Minimum accumulator width at which a MAC over `rows` products can never overflow. */
  val safeAccWidth: Int = 2 * dataWidth + log2Ceil(rows + 1)

  cell.check(this)

  // ---- ABFT geometry -------------------------------------------------------
  val hasAbft: Boolean = abft.isDefined
  val block:   Boolean = abft.exists(_.block)
  require(!hasAbft || cell == MacCell, "ABFT checksums need the linear MacCell")

  /** Physical columns: data columns plus the checksum column. */
  val physCols:  Int = cols + (if (hasAbft) 1 else 0)
  /** Width of a row sum of W (exact). All partial sums, including the
    * checksum column's, live in accWidth bits: the checksum identity holds
    * modulo 2^accWidth, so wrap-around over K tiles causes no false alarm.
    */
  val wcWidth: Int = dataWidth + log2Ceil(cols)
  /** Per physical column: weight width and partial-sum width. */
  val colWWidths:   Seq[Int] = Seq.fill(cols)(dataWidth) ++ (if (hasAbft) Seq(wcWidth) else Nil)
  val colAccWidths: Seq[Int] = Seq.fill(physCols)(accWidth)

  /** Cycles from the array input to the deskewed mesh output. */
  val meshLatency: Int = rows + physCols - 1
  /** Cycles from an X row entering io.aIn until the matching Y row appears on io.out
    * (ABFT adds one output register for the comparator).
    */
  val latency: Int = meshLatency + (if (hasAbft) 1 else 0)

  // ---- block checksum sizing ----------------------------------------------
  val maxBlockRows: Int = abft.map(_.maxBlockRows).getOrElse(1)
  /** Accumulated input row over a block (exact); output accumulators are modulo 2^accWidth. */
  val xaccWidth: Int = dataWidth + log2Ceil(maxBlockRows)
  /** The accumulated input is pushed through the array in digits of this many bits. */
  val limbBits:  Int = dataWidth - 1
  val limbs:     Int = if (block) (xaccWidth + limbBits - 1) / limbBits else 1
  val limbIdxBits: Int = math.max(1, log2Ceil(limbs))

  // ---- shared PE configuration (configurable cells) -----------------------
  /** word w bit b is configuration bit w*dataWidth + b, as in BitwisePld. */
  val configBits:  Int = cell.configBits(this)
  val configWords: Int = (configBits + dataWidth - 1) / dataWidth
  val cfgAddrBits: Int = math.max(log2Ceil(math.max(configWords, 1)), 1)
  val ctrlBits:    Int = cell.ctrlBits(this)

  def summary: String =
    s"Tessera ${rows}x$cols, cell=${cell.name}, data $dataWidth bit, acc $accWidth bit, " +
    s"latency $latency" +
    (if (hasAbft) s", ABFT column checksum (+1 column, $wcWidth-bit weights)" else "") +
    (if (psumIn) ", psum input" else "") +
    (if (block) s", block checksum (<= $maxBlockRows rows, $limbs limbs)" else "") +
    (if (faultInject) ", fault injection" else "") +
    (if (configBits > 0) s", config $configBits bits = $configWords words" else "") +
    (if (ctrlBits > 0) s", ctrl $ctrlBits bits" else "")
}
