package hu_risc_v.periphery

import chisel3._
import chisel3.util.log2Ceil

class ClintIO extends Bundle {
  val sysCnt0 = Input(UInt(32.W))
  val mTimerCMP =  Input(UInt(32.W))
  val mTimeVal =  Output(UInt(64.W)) // MMIO Reg
  val mTimerEn = Input(Bool())
  val mTimerRst = Input(Bool())
  val timerInterrupt = Output(Bool())
}

class Clint(systemClk: Int ) extends Module {
  val io = IO(new ClintIO)
  private val mTime = RegInit(0.asUInt(64.W))

  when(io.sysCnt0(log2Ceil(systemClk * 10),0) === (systemClk * 10).U) {
    when(io.mTimerEn) {
      mTime := mTime + 1.U
    }

  }.elsewhen(io.mTimerRst) {
    mTime := 0.U
  }
  io.timerInterrupt := mTime === io.mTimerCMP
  io.mTimeVal := mTime
}