package tessera

import chisel3._
import chisel3.util._

case class AccelParams(
  mTile:      Int = 64,
  wFifoDepth: Int = 16,
  xFifoDepth: Int = 16,
  yFifoDepth: Int = 16,
  post:       PostParams = PostParams(),
) {
  require(mTile >= 2 && wFifoDepth >= 2 && xFifoDepth >= 2 && yFifoDepth >= 2)
  require((mTile & (mTile - 1)) == 0, "mTile must be a power of two (INFO reports log2)")
}

object AccelRegs {
  val CTRL     = 0x00
  val STATUS   = 0x04
  val M        = 0x08
  val MODE     = 0x0C
  val WDATA    = 0x10
  val XDATA    = 0x14
  val YDATA    = 0x18
  val ERRROW   = 0x1C
  val SYNDROME = 0x20
  val COLMASK  = 0x24
  val ERRCOUNT = 0x28
  val INFO     = 0x2C
  val IE       = 0x30
  val IP       = 0x34
  val FAULTMASK = 0x38
  val FAULT    = 0x3C
  val MULT     = 0x40
  val SHIFT    = 0x80
  val BIAS     = 0xC0

  val START = 1; val LOADW = 2; val FLUSH = 4; val CLEAR = 8; val CORRECT = 16
  val ACCUMULATE = 1; val RELU = 2; val BYPASS = 4; val SWAP = 8
}

class TesseraAccel(val p: TesseraParams, val ap: AccelParams) extends Module {
  require(p.psumIn, "the accelerator needs the partial-sum input (psumIn = true)")
  require(p.cols <= 16, "register map holds at most 16 columns")
  import AccelRegs._

  val io = IO(new Bundle {
    val regAddr  = Input(UInt(8.W))
    val regWdata = Input(UInt(32.W))
    val regWen   = Input(Bool())
    val regRen   = Input(Bool())
    val regRdata = Output(UInt(32.W))
    val dreqW    = Output(Bool())
    val dreqX    = Output(Bool())
    val dreqY    = Output(Bool())
    val irq      = Output(Bool())
  })

  val array = Module(new SystolicArray(p))
  val post  = Module(new PostProcess(p, ap.post))

  val faultCmd = if (p.faultInject) Some(Wire(Valid(new FaultCmd(p)))) else None
  (array.io.fault zip faultCmd).foreach { case (d, s) => d := s }

  val xRowBits  = p.rows * p.dataWidth
  val wRowBits  = p.cols * p.dataWidth
  val qRowBits  = p.cols * ap.post.outWidth
  val rawRowBits = p.cols * p.accWidth
  val yMaxBits  = math.max(qRowBits, rawRowBits)
  val qWords    = (qRowBits + 31) / 32
  val rawWords  = (rawRowBits + 31) / 32

  val wr = io.regWen
  def isW(a: Int): Bool = wr && io.regAddr === a.U
  val mReg    = RegInit(1.U(log2Ceil(ap.mTile + 1).W))
  val modeReg = RegInit(0.U(4.W))
  val mult    = RegInit(VecInit(Seq.fill(p.cols)(1.U(ap.post.multWidth.W))))
  val shift   = RegInit(VecInit(Seq.fill(p.cols)(0.U(ap.post.shiftBits.W))))
  val bias    = RegInit(VecInit(Seq.fill(p.cols)(0.S(p.accWidth.W))))
  when(isW(M))    { mReg := io.regWdata(mReg.getWidth - 1, 0) }
  when(isW(MODE)) { modeReg := io.regWdata(3, 0) }
  for (j <- 0 until p.cols) {
    when(isW(MULT + 4 * j))  { mult(j)  := io.regWdata(ap.post.multWidth - 1, 0) }
    when(isW(SHIFT + 4 * j)) { shift(j) := io.regWdata(ap.post.shiftBits - 1, 0) }
    when(isW(BIAS + 4 * j))  { bias(j)  := io.regWdata.asSInt.pad(p.accWidth)(p.accWidth - 1, 0).asSInt }
  }
  val accumulate = modeReg(0); val relu = modeReg(1); val bypass = modeReg(2); val swapOnStart = modeReg(3)
  val cmdStart = isW(CTRL) && io.regWdata(0)
  val cmdLoadW = isW(CTRL) && io.regWdata(1)
  val cmdFlush = isW(CTRL) && io.regWdata(2)
  val cmdClear = isW(CTRL) && io.regWdata(3)
  val cmdCorrect = isW(CTRL) && io.regWdata(4)

  val wFifo = Module(new Queue(UInt(32.W), ap.wFifoDepth))
  val xFifo = Module(new Queue(UInt(32.W), ap.xFifoDepth))
  val yFifo = Module(new Queue(UInt(32.W), ap.yFifoDepth))
  val wAsm  = Module(new WordAssembler(wRowBits))
  val xAsm  = Module(new WordAssembler(xRowBits))
  val ySplit = Module(new WordSplitter(yMaxBits))

  val overflow = RegInit(false.B)
  wFifo.io.enq.valid := isW(WDATA); wFifo.io.enq.bits := io.regWdata
  xFifo.io.enq.valid := isW(XDATA); xFifo.io.enq.bits := io.regWdata
  when((wFifo.io.enq.valid && !wFifo.io.enq.ready) || (xFifo.io.enq.valid && !xFifo.io.enq.ready)) { overflow := true.B }
  wAsm.io.enq <> wFifo.io.deq
  xAsm.io.enq <> xFifo.io.deq
  io.dreqW := wFifo.io.enq.ready
  io.dreqX := xFifo.io.enq.ready
  io.dreqY := yFifo.io.deq.valid

  val loading  = RegInit(false.B)
  val loadRows = RegInit(0.U(log2Ceil(p.rows + 1).W))
  when(cmdLoadW && !loading) { loading := true.B; loadRows := 0.U }
  val loadFire = loading && array.io.loadSafe && wAsm.io.deq.valid
  wAsm.io.deq.ready := loadFire
  array.io.loadW := loadFire
  for (j <- 0 until p.cols)
    array.io.wIn(j) := wAsm.io.deq.bits(j * p.dataWidth + p.dataWidth - 1, j * p.dataWidth).asSInt
  when(loadFire) {
    loadRows := loadRows + 1.U
    when(loadRows === (p.rows - 1).U) { loading := false.B }
  }

  val accMem = Mem(ap.mTile, Vec(p.cols, SInt(p.accWidth.W)))

  val sIdle :: sStream :: sDrain :: Nil = Enum(3)
  val state  = RegInit(sIdle)
  val inRow  = RegInit(0.U(log2Ceil(ap.mTile + 1).W))
  val outRow = RegInit(0.U(log2Ceil(ap.mTile + 1).W))
  val done   = RegInit(false.B)
  val busy   = state =/= sIdle

  val xRow = xAsm.io.deq
  val feeding = state === sStream
  array.io.aIn.valid := feeding && xRow.valid
  for (i <- 0 until p.rows)
    array.io.aIn.bits.a(i) := xRow.bits(i * p.dataWidth + p.dataWidth - 1, i * p.dataWidth).asSInt
  val accRead = accMem.read(inRow(log2Ceil(ap.mTile) - 1, 0))
  for (j <- 0 until p.cols)
    array.io.aIn.bits.ps.get(j) := Mux(accumulate, accRead(j), 0.S)
  array.io.aIn.bits.swapW := swapOnStart && inRow === 0.U
  val inFire = array.io.aIn.fire
  xRow.ready := feeding && array.io.aIn.ready
  array.io.abft.flatMap(_.endBlock).foreach(_ := inFire && inRow === mReg - 1.U)

  val ipDone = RegInit(false.B)
  val ipErr  = RegInit(false.B)
  when(cmdStart && !busy) { state := sStream; inRow := 0.U; outRow := 0.U; done := false.B }
  when(inFire) {
    inRow := inRow + 1.U
    when(inRow === mReg - 1.U) { state := sDrain }
  }
  when(array.io.out.valid) { outRow := outRow + 1.U }

  val passDone = state === sDrain && outRow === mReg && array.io.aIn.ready
  when(passDone) { state := sIdle; done := true.B; ipDone := true.B }

  val errValid = RegInit(false.B)
  val errRow   = RegInit(0.U(16.W))
  val errSynd  = RegInit(0.S(p.accWidth.W))
  val errCount = RegInit(0.U(32.W))
  val colMask  = RegInit(0.U(p.cols.W))
  val blockErr = RegInit(false.B)
  array.io.abft.foreach { a =>
    when(array.io.out.valid && a.rowMismatch) {
      errCount := errCount + 1.U
      when(!errValid) { errValid := true.B; errRow := outRow; errSynd := a.syndrome }
    }
    a.blockValid.foreach { bv =>
      when(bv && a.colMismatch.get.asUInt.orR) {
        colMask := colMask | a.colMismatch.get.asUInt
        blockErr := true.B
      }
    }
  }

  val correctable = errValid && errCount === 1.U && (if (p.block) PopCount(colMask) === 1.U else false.B)
  val flushing    = RegInit(false.B)
  val correctFire = cmdCorrect && correctable && !busy && !flushing
  when(correctFire || cmdClear) {
    errValid := false.B; errCount := 0.U; colMask := 0.U; blockErr := false.B
  }
  when(cmdClear) { done := false.B; overflow := false.B; ipDone := false.B; ipErr := false.B }

  val ie = RegInit(0.U(2.W))
  when(isW(IE)) { ie := io.regWdata(1, 0) }
  when(isW(IP)) {
    when(io.regWdata(0)) { ipDone := false.B }
    when(io.regWdata(1)) { ipErr := false.B }
  }
  array.io.abft.foreach { a =>
    when(array.io.out.valid && a.rowMismatch) { ipErr := true.B }
    a.blockValid.foreach { bv => when(bv && a.colMismatch.get.asUInt.orR) { ipErr := true.B } }
  }

  val faultLeft = RegInit(0.U(8.W))
  faultCmd.foreach { f =>
    val faultMask = RegInit(0.U(p.accWidth.W))
    val faultRow  = RegInit(0.U(8.W))
    val faultCol  = RegInit(0.U(8.W))
    when(isW(FAULTMASK)) { faultMask := io.regWdata(p.accWidth - 1, 0) }
    when(isW(FAULT)) { faultRow := io.regWdata(7, 0); faultCol := io.regWdata(15, 8); faultLeft := io.regWdata(23, 16) }

    val rc      = faultRow + faultCol
    val fireNow = faultLeft =/= 0.U && inFire
    val pipe    = RegInit(0.U(p.meshLatency.W))
    pipe := (pipe >> 1) | Mux(fireNow && rc =/= 0.U, UIntToOH(rc - 1.U, p.meshLatency), 0.U)
    when(fireNow) { faultLeft := faultLeft - 1.U }
    f.valid     := (fireNow && rc === 0.U) || pipe(0)
    f.bits.row  := faultRow(f.bits.row.getWidth - 1, 0)
    f.bits.col  := faultCol(f.bits.col.getWidth - 1, 0)
    f.bits.mask := faultMask
  }

  val flushRow = RegInit(0.U(log2Ceil(ap.mTile + 1).W))
  val rowQ = Module(new Queue(new Bundle {
    val q   = Vec(p.cols, SInt(ap.post.outWidth.W))
    val raw = Vec(p.cols, SInt(p.accWidth.W))
  }, post.latency + 2))
  when(cmdFlush && !flushing) { flushing := true.B; flushRow := 0.U }

  val flushFire = flushing && (rowQ.io.count <= 1.U)
  post.io.cfg.bias  := bias
  post.io.cfg.mult  := mult
  post.io.cfg.shift := shift
  post.io.cfg.relu  := relu

  val accIdx    = log2Ceil(ap.mTile)
  val accRd     = accMem.read(Mux(correctFire, errRow(accIdx - 1, 0), flushRow(accIdx - 1, 0)))
  val corrected = VecInit(accRd.zipWithIndex.map { case (v, j) => Mux(colMask(j), v - errSynd, v) })
  when(array.io.out.valid || correctFire) {
    accMem.write(Mux(array.io.out.valid, outRow(accIdx - 1, 0), errRow(accIdx - 1, 0)),
                 Mux(array.io.out.valid, array.io.out.bits, corrected))
  }
  post.io.in.valid := flushFire
  post.io.in.bits  := accRd
  when(flushFire) {
    flushRow := flushRow + 1.U
    when(flushRow === mReg - 1.U) { flushing := false.B }
  }
  rowQ.io.enq.valid    := post.io.q.valid
  rowQ.io.enq.bits.q   := post.io.q.bits
  rowQ.io.enq.bits.raw := post.io.raw.bits
  ySplit.io.enq.valid := rowQ.io.deq.valid
  rowQ.io.deq.ready   := ySplit.io.enq.ready
  val qPacked   = VecInit(rowQ.io.deq.bits.q.map(_.asUInt)).asUInt
  val rawPacked = VecInit(rowQ.io.deq.bits.raw.map(_.asUInt)).asUInt
  ySplit.io.enq.bits.bits   := Mux(bypass, rawPacked.pad(yMaxBits), qPacked.pad(yMaxBits))
  ySplit.io.enq.bits.nWords := Mux(bypass, rawWords.U, qWords.U)
  yFifo.io.enq <> ySplit.io.deq

  val yPop = io.regRen && io.regAddr === YDATA.U
  yFifo.io.deq.ready := yPop
  val flushBusy = flushing || post.io.q.valid || rowQ.io.deq.valid || ySplit.io.deq.valid
  val status = Cat(
    xFifo.io.count.pad(8),
    yFifo.io.count.pad(8),
    0.U(3.W),
    correctable,
    !wFifo.io.enq.ready,
    yFifo.io.deq.valid,
    !yFifo.io.deq.valid,
    !xFifo.io.enq.ready,
    overflow,
    blockErr,
    errValid,
    done,
    array.io.loadSafe && !loading,
    flushBusy,
    loading,
    busy,
  )
  val info = Cat(log2Ceil(ap.mTile).U(5.W), p.faultInject.B, p.block.B, p.hasAbft.B,
                 p.dataWidth.U(8.W), p.cols.U(8.W), p.rows.U(8.W))

  val multRd  = MuxLookup(io.regAddr, 0.U)((0 until p.cols).map(j => (MULT + 4 * j).U -> mult(j).pad(32)))
  val shiftRd = MuxLookup(io.regAddr, 0.U)((0 until p.cols).map(j => (SHIFT + 4 * j).U -> shift(j).pad(32)))
  val biasRd  = MuxLookup(io.regAddr, 0.U)((0 until p.cols).map(j => (BIAS + 4 * j).U -> bias(j).asUInt.pad(32)(31, 0)))
  io.regRdata := MuxLookup(io.regAddr, multRd | shiftRd | biasRd)(Seq(
    CTRL.U     -> Cat(0.U(29.W), flushing, loading, busy),
    STATUS.U   -> status,
    M.U        -> mReg.pad(32),
    MODE.U     -> modeReg.pad(32),
    YDATA.U    -> Mux(yFifo.io.deq.valid, yFifo.io.deq.bits, 0.U),
    ERRROW.U   -> Cat(errValid, 0.U(15.W), errRow),
    SYNDROME.U -> errSynd.asUInt.pad(32)(31, 0),
    COLMASK.U  -> colMask.pad(32),
    ERRCOUNT.U -> errCount,
    INFO.U     -> info,
    IE.U       -> ie.pad(32),
    IP.U       -> Cat(ipErr, ipDone).pad(32),
    FAULT.U    -> faultLeft.pad(32),
  ))
  io.irq := (ipDone && ie(0)) || (ipErr && ie(1))
}
