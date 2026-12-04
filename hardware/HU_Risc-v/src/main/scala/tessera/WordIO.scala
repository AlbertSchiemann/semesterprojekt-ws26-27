package tessera

import chisel3._
import chisel3.util._

class WordAssembler(val rowBits: Int) extends Module {
  val nWords = (rowBits + 31) / 32
  val io = IO(new Bundle {
    val enq = Flipped(Decoupled(UInt(32.W)))
    val deq = Decoupled(UInt(rowBits.W))
  })
  val buf  = Reg(Vec(nWords, UInt(32.W)))
  val cnt  = RegInit(0.U(log2Ceil(nWords + 1).W))
  val full = cnt === nWords.U
  io.enq.ready := !full
  when(io.enq.fire) { buf(cnt) := io.enq.bits; cnt := cnt + 1.U }
  io.deq.valid := full
  io.deq.bits  := buf.asUInt(rowBits - 1, 0)
  when(io.deq.fire) { cnt := 0.U }
}

class WordSplitter(val maxBits: Int) extends Module {
  val maxWords = (maxBits + 31) / 32
  val io = IO(new Bundle {
    val enq = Flipped(Decoupled(new Bundle {
      val bits   = UInt(maxBits.W)
      val nWords = UInt(log2Ceil(maxWords + 1).W)
    }))
    val deq = Decoupled(UInt(32.W))
  })
  val buf       = Reg(UInt((maxWords * 32).W))
  val remaining = RegInit(0.U(log2Ceil(maxWords + 1).W))
  io.enq.ready := remaining === 0.U
  when(io.enq.fire) { buf := io.enq.bits.bits; remaining := io.enq.bits.nWords }
  io.deq.valid := remaining =/= 0.U
  io.deq.bits  := buf(31, 0)
  when(io.deq.fire) { buf := buf >> 32; remaining := remaining - 1.U }
}
