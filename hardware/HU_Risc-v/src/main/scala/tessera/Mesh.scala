package tessera

import chisel3._
import chisel3.util._

class FaultCmd(p: TesseraParams) extends Bundle {
  val row  = UInt(math.max(1, log2Ceil(p.rows)).W)
  val col  = UInt(math.max(1, log2Ceil(p.physCols)).W)
  val mask = UInt(p.accWidth.W)
}

class Mesh(p: TesseraParams) extends Module {
  val io = IO(new Bundle {
    val aIn   = Input(Vec(p.rows, SInt(p.dataWidth.W)))
    val aOut  = Output(Vec(p.rows, SInt(p.dataWidth.W)))
    val swapIn = Input(Vec(p.rows, Bool()))
    val wIn   = Input(MixedVec(p.colWWidths.map(w => SInt(w.W))))
    val wOut  = Output(MixedVec(p.colWWidths.map(w => SInt(w.W))))
    val loadW = Input(Bool())
    val psIn  = Input(MixedVec(p.colAccWidths.map(w => SInt(w.W))))
    val psOut = Output(MixedVec(p.colAccWidths.map(w => SInt(w.W))))
    val cfg   = if (p.configBits > 0) Some(Input(Vec(p.configBits, Bool()))) else None
    val ctrl  = if (p.ctrlBits > 0) Some(Input(UInt(p.ctrlBits.W))) else None
    val fault = if (p.faultInject) Some(Input(Valid(new FaultCmd(p)))) else None
  })

  val pes = Seq.tabulate(p.rows, p.physCols) { (i, j) =>
    val pe = Module(new PE(p, p.colWWidths(j), p.colAccWidths(j)))
    pe.suggestName(s"pe_${i}_$j")
    pe
  }

  for (i <- 0 until p.rows; j <- 0 until p.physCols) {
    val pe = pes(i)(j)
    pe.io.loadW := io.loadW
    (pe.io.cfg  zip io.cfg).foreach  { case (d, s) => d := s }
    (pe.io.ctrl zip io.ctrl).foreach { case (d, s) => d := s }
    (pe.io.fault zip io.fault).foreach { case (d, f) =>
      val hit = f.valid && f.bits.row === i.U && f.bits.col === j.U
      d := Mux(hit, f.bits.mask, 0.U)
    }

    pe.io.aIn    := (if (j == 0) io.aIn(i)    else pes(i)(j - 1).io.aOut)
    pe.io.swapIn := (if (j == 0) io.swapIn(i) else pes(i)(j - 1).io.swapOut)

    pe.io.wIn  := (if (i == 0) io.wIn(j)  else pes(i - 1)(j).io.wOut)
    pe.io.psIn := (if (i == 0) io.psIn(j) else pes(i - 1)(j).io.psOut)
  }

  for (i <- 0 until p.rows)     io.aOut(i)  := pes(i)(p.physCols - 1).io.aOut
  for (j <- 0 until p.physCols) io.wOut(j)  := pes(p.rows - 1)(j).io.wOut
  for (j <- 0 until p.physCols) io.psOut(j) := pes(p.rows - 1)(j).io.psOut
}
