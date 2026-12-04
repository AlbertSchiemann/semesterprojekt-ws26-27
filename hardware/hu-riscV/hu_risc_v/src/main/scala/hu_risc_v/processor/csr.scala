package hu_risc_v.processor

import chisel3._
import chisel3.util._



class CsrRegs extends Bundle {
  val mtvec = UInt(32.W)
  val mcause = UInt(32.W)
  val testReg = UInt(32.W)
  val mstatus = UInt(32.W)
  val mepc = UInt(32.W)
}

/*class CsrRegs extends Module {
  val o: CsrRegIO = IO(Output(new CsrRegIO))
  val i: CsrRegIO = IO(Input(new CsrRegIO))

  //private val testReg = RegInit(0.asUInt(32.W))
  //private val mtvec = RegInit(0.asUInt(32.W))

  o.testReg := testReg
  o.mtvec := mtvec

  testReg := i.testReg
  mtvec := i.mtvec
}
*/

class CsrIO extends Bundle {
  val sysCnt0 = Input(UInt(64.W))
  val rs1 = Input(UInt(32.W))
  val instruction = Input(UInt(32.W))
  val timerInterrupt = Input(Bool())
  val faultInterrupt = Input(Bool())
  val if_pc_reg = Input(UInt(32.W))
  //val funct3: UInt = Input(UInt(3.W))
  //val alu_func: UInt = Input(UInt(32.W))
  val out = Output(UInt(32.W))
  val o = Output(new CsrRegs)
}

class CSR extends Module {
  val io: CsrIO = IO(new CsrIO())
  val csrRegs = RegInit(0.U.asTypeOf(new CsrRegs))

  val rd: UInt = io.instruction(11,7)
  private val rs = io.instruction(19,15)

  when(io.instruction(6,0) === ("b1110011").asUInt) {
    when(rs =/= 0.U) {
      when((io.instruction(31,20) === 0xf12.U)) {
        csrRegs.testReg := io.rs1
      }
      when((io.instruction(31,20) === 0x305.U)) {
        csrRegs.mtvec := io.rs1(30,0)
      }
      when((io.instruction(31,20) === 0x300.U)) {
        csrRegs.mstatus := io.rs1
      }
      //when((io.instruction(31,20) === 0x341.U) && !io.interrupt) {
      //  csrRegs.mepc := io.rs1
      //}
    }
  }
  when(io.timerInterrupt | io.faultInterrupt) {
    csrRegs.mepc := io.if_pc_reg
  }
  csrRegs.mcause := MuxCase(csrRegs.mcause, Array(
    io.timerInterrupt -> 7.U,
    io.faultInterrupt -> 2.U
  ).toIndexedSeq)

  //cnt0 := cnt0 + 1.U
  private val csrReg = io.instruction(31,20) //   def CSR                = BitPat("b?????????????????????????1110011")
  io.out := MuxCase(0.U, Array(
    (csrReg === 0xf12.U) -> csrRegs.testReg,
    (csrReg === 0x45.U) -> io.sysCnt0,
    (csrReg === 0x305.U) -> csrRegs.mtvec,
    (csrReg ===  0x342.U) -> csrRegs.mcause,
    (csrReg === 0x341.U) -> csrRegs.mepc,
    (csrReg === 0x300.U) -> csrRegs.mstatus
  ).toIndexedSeq)

  io.o <> csrRegs


}