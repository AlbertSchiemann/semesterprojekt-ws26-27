//**************************************************************************
// RISCV Processor 5-Stage Datapath
//--------------------------------------------------------------------------
//
// Christopher Celio
// 2012 Jan 13
//
// TODO refactor stall, kill, fencei, flush signals. They're more confusing than they need to be.

package hu_risc_v.processor

import chisel3._
import chisel3.util._
import hu_risc_v.common._
import hu_risc_v.periphery.Clint
import hu_risc_v.processor.Constants._

class DatToCtlIo extends Bundle()
{
   val dec_inst    = Output(UInt(32.W))
   val dec_valid   = Output(Bool())
   val exe_br_eq   = Output(Bool())
   val exe_br_lt   = Output(Bool())
   val exe_br_ltu  = Output(Bool())
   val exe_br_type = Output(UInt(4.W))
   val exe_inst_misaligned = Output(Bool())

   val mem_ctrl_dmem_val = Output(Bool())
   val mem_data_misaligned = Output(Bool())
   val mem_store = Output(Bool())

   val csr_eret = Output(Bool())
   val csr_interrupt = Output(Bool())
}

class DpathIo extends Bundle
{
   //val ddpath = Flipped(new DebugDPath())
   val imem = new IMemPortIO
   val dmem = new MemPortIO(32)
   val ctl  = Flipped(new CtlToDatIo())
   val dat  = new DatToCtlIo()
   val hartid = Input(UInt())
   val sysCNT = Output(UInt(64.W))
   val reset_vector = Input(UInt())
   val timerInterrupt = Input(Bool())
   val faultDetectInterrupt = Input(Bool())
}

class DatPath extends Module
{
   val io = IO(new DpathIo())
   io := DontCare

   //**********************************
   // Exception handling values (all read during mem_stage)
   val mem_tval_data_ma = Wire(UInt(32.W))
   val mem_tval_inst_ma = Wire(UInt(32.W))
   val timerInterruptReg = RegInit(false.B)
   val timerInterruptOneCycle = Wire(Bool())
   timerInterruptReg := io.timerInterrupt
   timerInterruptOneCycle := io.timerInterrupt && !timerInterruptReg


   val faultDetectInterruptReg = RegInit(false.B)
   val faultDetectInterruptOneCycle = Wire(Bool())
   faultDetectInterruptReg := io.faultDetectInterrupt
   faultDetectInterruptOneCycle := io.faultDetectInterrupt && !faultDetectInterruptReg

   private val csr = Module(new CSR)

   val interrupt = (faultDetectInterruptOneCycle | timerInterruptOneCycle) & csr.io.o.mstatus(3).asBool

   io.dat.csr_interrupt := interrupt

   //**********************************

   //**********************************
   // Pipeline State Registers

   // Instruction Fetch State
   val if_reg_pc             = RegInit(io.reset_vector)

   // Instruction Decode State
   val dec_reg_valid         = RegInit(false.B)
   val dec_inst              = WireDefault(BUBBLE) // Wire because Mem reads synchronously
   val dec_reg_pc            = RegInit(0.asUInt(32.W))

   // Execute State
   val exe_reg_valid         = RegInit(false.B)
   val exe_reg_inst          = RegInit(BUBBLE)
   val exe_reg_pc            = RegInit(0.asUInt(32.W))
   val exe_reg_wbaddr        = Reg(UInt(5.W))
   val exe_reg_rs1_addr      = Reg(UInt(5.W))
   val exe_reg_rs2_addr      = Reg(UInt(5.W))
   val exe_reg_op1_data      = Reg(UInt(32.W))
   val exe_reg_op2_data      = Reg(UInt(32.W))
   val exe_reg_rs2_data      = Reg(UInt(32.W))
   val exe_reg_ctrl_br_type  = RegInit(BR_N)
   //val exe_reg_ctrl_op2_sel  = Reg(UInt())
   val exe_reg_ctrl_alu_fun  = Reg(UInt())
   val exe_reg_ctrl_wb_sel   = Reg(UInt())
   val exe_reg_ctrl_rf_wen   = RegInit(false.B)
   val exe_reg_ctrl_mem_val  = RegInit(false.B)
   val exe_reg_ctrl_mem_fcn  = RegInit(M_X)
   val exe_reg_ctrl_mem_typ  = RegInit(MT_X)


   // Memory State
   val mem_reg_valid         = RegInit(false.B)
   val mem_reg_pc            = Reg(UInt(32.W))
   val mem_reg_inst          = Reg(UInt(32.W))
   val mem_reg_alu_out       = Reg(Bits())
   val mem_reg_wbaddr        = Reg(UInt())
   val mem_reg_rs1_addr      = Reg(UInt())
   val mem_reg_rs2_addr      = Reg(UInt())
   val mem_reg_op1_data      = Reg(UInt(32.W))
   val mem_reg_op2_data      = Reg(UInt(32.W))
   //val mem_reg_rs2_data      = Reg(UInt(32.W))
   val mem_reg_ctrl_rf_wen   = RegInit(false.B)
   val mem_reg_ctrl_mem_val  = RegInit(false.B)
   val mem_reg_ctrl_mem_fcn  = RegInit(M_X)
   val mem_reg_ctrl_mem_typ  = RegInit(MT_X)
   val mem_reg_ctrl_wb_sel   = Reg(UInt())


   // Writeback State
   val wb_reg_valid          = RegInit(false.B)
   val wb_reg_wbaddr         = Reg(UInt())
   val wb_reg_wbdata         = Reg(UInt(32.W))
   val wb_reg_ctrl_rf_wen    = RegInit(false.B)
   val dmem_data_signExtended = Wire(UInt(32.W))


   //**********************************
   // Instruction Fetch Stage
   val if_pc_next          = Wire(UInt(32.W))
   val exe_brjmp_target    = Wire(UInt(32.W))
   val exe_jump_reg_target = Wire(UInt(32.W))
   val exception_target    = Wire(UInt(32.W))

   //----------------------NEW-----------------------------

   val if_reg_killed = RegInit(false.B)

      //if_reg_killed := false.B

   val dec_reg_stall = RegInit(false.B)
   dec_reg_stall := io.ctl.dec_stall


   when(!dec_reg_stall) {
      if_reg_pc := if_pc_next
   }
   val if_reg_pc_buffer = RegInit(io.reset_vector)
   if_reg_pc_buffer := if_reg_pc

   //val if_reg_intr_buffer = Reg(UInt(32.W))
   //if_reg_intr_buffer := io.imem.data

   val if_pc_plus4 = if_reg_pc + 4.asUInt(32.W)
   val if_pc_minus4 = if_reg_pc - 4.asUInt(32.W)
   val if_id_bubble_injection = RegInit(false.B)

   if_pc_next := exception_target//0.asUInt

   val pv_4_val = WireDefault(false.B)
   switch(io.ctl.exe_pc_sel) {
      is (PC_4) {if_pc_next := if_pc_plus4; pv_4_val := true.B}  // 000
      is (PC_BRJMP) {if_pc_next := exe_brjmp_target} // 001
      is (PC_JALR) {if_pc_next := exe_jump_reg_target} // 010
      is (PC_EXC) {if_pc_next := csr.io.o.mtvec}//011
      is (PC_MRET) {if_pc_next := csr.io.o.mepc} //100
      //is (5.U) {if_pc_next := if_pc_plus4; pv_4_val := true.B} //101
      //is (6.U) {if_pc_next := if_pc_plus4; pv_4_val := true.B} //110
      //is (7.U) {if_pc_next := if_pc_plus4; pv_4_val := true.B} //111
   }

   // for a fencei, refetch the if_pc (assuming no stall, no branch, and no exception)
   when(io.ctl.fencei && io.ctl.exe_pc_sel === PC_4 &&
     !io.ctl.dec_stall && !io.ctl.full_stall && !io.ctl.pipeline_kill) {
      if_pc_next := if_reg_pc
   }

   // Instruction Memory

   when(io.ctl.pipeline_kill || io.ctl.if_kill || if_reg_killed) {
      dec_reg_valid := false.B
      io.imem.addr := if_reg_pc//0.U
      if_id_bubble_injection := true.B
      dec_reg_pc := dec_reg_pc
     }
    .elsewhen(!io.ctl.dec_stall && !dec_reg_stall) {
       dec_reg_valid := true.B
       io.imem.addr := if_reg_pc
       if_id_bubble_injection := false.B
       dec_reg_pc := if_reg_pc
     }
     .elsewhen(io.ctl.dec_stall && !dec_reg_stall) {
        dec_reg_valid := true.B
        io.imem.addr := if_pc_minus4
        if_id_bubble_injection := false.B
        dec_reg_pc := dec_reg_pc//if_reg_pc
     }
     .elsewhen(!io.ctl.dec_stall && dec_reg_stall) {
        dec_reg_valid := true.B
        io.imem.addr := if_pc_minus4
        if_id_bubble_injection := false.B
        dec_reg_pc := if_reg_pc_buffer
     }
     .otherwise {
        dec_reg_valid := false.B
        io.imem.addr := if_reg_pc//0.U
        if_id_bubble_injection := true.B
        dec_reg_pc := dec_reg_pc
     }

   when(if_id_bubble_injection) {
      dec_inst := BUBBLE
   }.otherwise{
      dec_inst := io.imem.data
   }




   //**********************************
   // Decode Stage
   // new decoder
   val decoder = Module(new Decoder())
   decoder.io.dec_reg_inst := dec_inst
   
   // in decode.scala:
   val dec_rs1_addr = dec_inst(19, 15)
   val dec_rs2_addr = dec_inst(24, 20)
   val dec_wbaddr = dec_inst(11, 7)
   // --------

   // Register File
   val regfile = Module(new RegisterFile())
   regfile.io.rs1_addr := dec_rs1_addr
   regfile.io.rs2_addr := dec_rs2_addr
   val rf_rs1_data = regfile.io.rs1_data
   val rf_rs2_data = regfile.io.rs2_data
   regfile.io.waddr := wb_reg_wbaddr
   regfile.io.wdata := wb_reg_wbdata
   regfile.io.wen := wb_reg_ctrl_rf_wen

   //// DebugModule
   //regfile.io.dm_addr := io.ddpath.addr
   //io.ddpath.rdata := regfile.io.dm_rdata
   //regfile.io.dm_en := io.ddpath.validreq

// ================ Conversion: ================

   // Bypass Muxes
   val exe_alu_out = Wire(UInt(32.W))
   val mem_wbdata = Wire(UInt(32.W))

   val dec_op1_data = Wire(UInt(32.W))
   val dec_op2_data = Wire(UInt(32.W))
   val dec_rs2_data = Wire(UInt(32.W))



   // setup decoder
   decoder.io.dec_reg_pc := dec_reg_pc
   decoder.io.exe_alu_out := exe_alu_out
   decoder.io.mem_wbdata := mem_wbdata
   decoder.io.wb_reg_wbdata := wb_reg_wbdata

   decoder.io.rf_rs1_data := rf_rs1_data
   decoder.io.rf_rs2_data := rf_rs2_data

   decoder.io.op1_sel := io.ctl.op1_sel
   decoder.io.op2_sel := io.ctl.op2_sel
   decoder.io.exe_reg_wbaddr := exe_reg_wbaddr
   decoder.io.mem_reg_wbaddr := mem_reg_wbaddr
   decoder.io.wb_reg_wbaddr := wb_reg_wbaddr
   decoder.io.exe_reg_ctrl_rf_wen := exe_reg_ctrl_rf_wen
   decoder.io.mem_reg_ctrl_rf_wen := mem_reg_ctrl_rf_wen
   decoder.io.wb_reg_ctrl_rf_wen := wb_reg_ctrl_rf_wen

   dec_op1_data := decoder.io.dec_op1_data_out
   dec_op2_data := decoder.io.dec_op2_data_out
   dec_rs2_data := decoder.io.dec_rs2_data_out
// ================ Conversion: end ================


   when((io.ctl.dec_stall && !io.ctl.full_stall) || io.ctl.pipeline_kill) {
      // (kill exe stage)
      // insert NOP (bubble) into Execute stage on front-end stall (e.g., hazard clearing)
      exe_reg_valid := false.B
      exe_reg_inst := BUBBLE
      exe_reg_wbaddr := 0.U
      exe_reg_ctrl_rf_wen := false.B
      exe_reg_ctrl_mem_val := false.B
      exe_reg_ctrl_mem_fcn := M_X
      exe_reg_ctrl_br_type := BR_N
   }
     .elsewhen(!io.ctl.dec_stall && !io.ctl.full_stall) {
        // no stalling...
        exe_reg_pc := dec_reg_pc
        exe_reg_rs1_addr := dec_rs1_addr
        exe_reg_rs2_addr := dec_rs2_addr
        exe_reg_op1_data := dec_op1_data
        exe_reg_op2_data := dec_op2_data
        exe_reg_rs2_data := dec_rs2_data
        //exe_reg_ctrl_op2_sel := io.ctl.op2_sel
        exe_reg_ctrl_alu_fun := io.ctl.alu_fun
        exe_reg_ctrl_wb_sel := io.ctl.wb_sel

        when(io.ctl.dec_kill) {
           exe_reg_valid := false.B
           exe_reg_inst := BUBBLE
           exe_reg_wbaddr := 0.U
           exe_reg_ctrl_rf_wen := false.B
           exe_reg_ctrl_mem_val := false.B
           exe_reg_ctrl_mem_fcn := M_X
           exe_reg_ctrl_br_type := BR_N
        }
          .otherwise {
             exe_reg_valid := dec_reg_valid
             exe_reg_inst := dec_inst
             exe_reg_wbaddr := dec_wbaddr
             exe_reg_ctrl_rf_wen := io.ctl.rf_wen
             exe_reg_ctrl_mem_val := io.ctl.mem_val
             exe_reg_ctrl_mem_fcn := io.ctl.mem_fcn
             exe_reg_ctrl_mem_typ := io.ctl.mem_typ
             exe_reg_ctrl_br_type := io.ctl.br_type
          }
     }

   //**********************************
   // Execute Stage
   val alu_module = Module(new ALU())
   val exe_alu_op1 = exe_reg_op1_data.asUInt
   val exe_alu_op2 = exe_reg_op2_data.asUInt

   alu_module.io.op1_data := exe_alu_op1
   alu_module.io.op2_data := exe_alu_op2
   alu_module.io.default_alu_func := exe_reg_inst
   alu_module.io.alu_func := exe_reg_ctrl_alu_fun

   // ALU
   val alu_shamt = exe_alu_op2(4, 0).asUInt
   val exe_adder_out = (exe_alu_op1 + exe_alu_op2)(32 - 1, 0)

   
   exe_alu_out := alu_module.io.out

   // Branch/Jump Target Calculation
   val brjmp_offset = exe_reg_op2_data
   exe_brjmp_target := exe_reg_pc + brjmp_offset
   exe_jump_reg_target := exe_adder_out & ~1.U(32.W)

   // Instruction misalign detection
   // In control path, instruction misalignment exception is always raised in the next cycle once the misaligned instruction reaches
   // execution stage, regardless whether the pipeline stalls or not
   io.dat.exe_inst_misaligned := (exe_brjmp_target(1, 0).orR && io.ctl.exe_pc_sel === PC_BRJMP) ||
     (exe_jump_reg_target(1, 0).orR && io.ctl.exe_pc_sel === PC_JALR)
   mem_tval_inst_ma := RegNext(Mux(io.ctl.exe_pc_sel === PC_BRJMP, exe_brjmp_target, exe_jump_reg_target))

   val exe_pc_plus4 = (exe_reg_pc + 4.U)(32 - 1, 0)
   when(io.ctl.pipeline_kill) {
      mem_reg_valid := false.B
      mem_reg_inst := BUBBLE
      mem_reg_ctrl_rf_wen := false.B
      mem_reg_ctrl_mem_val := false.B
   }
     .elsewhen(!io.ctl.full_stall) {
        mem_reg_valid := exe_reg_valid
        mem_reg_pc := exe_reg_pc
        mem_reg_inst := exe_reg_inst
        mem_reg_alu_out := Mux((exe_reg_ctrl_wb_sel === WB_PC4), exe_pc_plus4, exe_alu_out)
        mem_reg_wbaddr := exe_reg_wbaddr
        mem_reg_rs1_addr := exe_reg_rs1_addr
        mem_reg_rs2_addr := exe_reg_rs2_addr
        mem_reg_op1_data := exe_reg_op1_data
        mem_reg_op2_data := exe_reg_op2_data
        //mem_reg_rs2_data := exe_reg_rs2_data
        mem_reg_ctrl_rf_wen := exe_reg_ctrl_rf_wen
        mem_reg_ctrl_mem_val := exe_reg_ctrl_mem_val
        mem_reg_ctrl_mem_fcn := exe_reg_ctrl_mem_fcn
        mem_reg_ctrl_mem_typ := exe_reg_ctrl_mem_typ
        mem_reg_ctrl_wb_sel := exe_reg_ctrl_wb_sel
     }
   //**********************************
   // Memory Stage

   val sysCounter = Module(new SysCounter)

   //val clint = Module(new Clint(90))

   io.sysCNT := sysCounter.io.counter0
   csr.io.sysCnt0 := sysCounter.io.counter0

   //clint.io.sysCnt0 := sysCounter.io.counter0
   //clint.io.mTimerCMP := 0.U

   csr.io.instruction := mem_reg_inst
   csr.io.rs1 := mem_reg_alu_out //0.U

   var takeIfRegPcToMepc = Reg(Bool())
   takeIfRegPcToMepc := if_id_bubble_injection

   when(io.ctl.if_kill && !if_id_bubble_injection) {
      csr.io.if_pc_reg := exe_reg_pc
   }.elsewhen(takeIfRegPcToMepc) {
      csr.io.if_pc_reg := dec_reg_pc
   }.elsewhen(io.ctl.if_kill && if_id_bubble_injection) {
      csr.io.if_pc_reg := if_reg_pc
   }.otherwise{
      csr.io.if_pc_reg := if_reg_pc
   }

   when(csr.io.o.mstatus(3) === 1.U) {
      csr.io.timerInterrupt := timerInterruptOneCycle
      csr.io.faultInterrupt := faultDetectInterruptOneCycle
   }.otherwise{
      csr.io.timerInterrupt := false.B
      csr.io.faultInterrupt := false.B
   }

   //csr.io.funct3 := 0.U

   // Data misalignment detection
   // For example, if type is 3 (word), the mask is ~(0b111 << (3 - 1)) = ~0b100 = 0b011.
   val misaligned_mask = Wire(UInt(3.W))
   misaligned_mask := ~(7.U(3.W) << (mem_reg_ctrl_mem_typ - 1.U)(1, 0))
   io.dat.mem_data_misaligned := (misaligned_mask & mem_reg_alu_out.asUInt.apply(2, 0)).orR && mem_reg_ctrl_mem_val
   io.dat.mem_store := mem_reg_ctrl_mem_fcn === M_XWR
   mem_tval_data_ma := mem_reg_alu_out.asUInt

   // Sign Extender
   when (mem_reg_ctrl_mem_typ === MT_B_i.asUInt) {
      dmem_data_signExtended := Cat(Fill(24, io.dmem.data(7)), io.dmem.data(7, 0))
   }.elsewhen(mem_reg_ctrl_mem_typ === MT_H_i.asUInt) {
      dmem_data_signExtended := Cat(Fill(16, io.dmem.data(15)), io.dmem.data(15, 0))
   }.otherwise{
      dmem_data_signExtended := io.dmem.data
   }

   // WB Mux
   mem_wbdata := MuxCase(mem_reg_alu_out, Array(
                  (mem_reg_ctrl_wb_sel === WB_ALU) -> mem_reg_alu_out,
                  (mem_reg_ctrl_wb_sel === WB_PC4) -> mem_reg_alu_out,
                  (mem_reg_ctrl_wb_sel === WB_MEM) -> dmem_data_signExtended,//io.dmem.data
                  (mem_reg_ctrl_wb_sel === WB_CSR) -> csr.io.out
                  ).toIndexedSeq)


   //**********************************
   // Writeback Stage
   exception_target := 0.U
   when (!io.ctl.full_stall)
   {
      wb_reg_valid         := mem_reg_valid && !io.ctl.mem_exception
      wb_reg_wbaddr        := mem_reg_wbaddr
      wb_reg_wbdata        := mem_wbdata
      wb_reg_ctrl_rf_wen   := Mux(io.ctl.mem_exception, false.B, mem_reg_ctrl_rf_wen)
   }
   .otherwise
   {
      wb_reg_valid         := false.B
      wb_reg_ctrl_rf_wen   := false.B
   }

   //*********************************
   // External Signals

   // datapath to controlpath outputs
   io.dat.dec_valid  := dec_reg_valid
   io.dat.dec_inst   := dec_inst
   io.dat.exe_br_eq  := (exe_reg_op1_data === exe_reg_rs2_data)
   io.dat.exe_br_lt  := (exe_reg_op1_data.asSInt < exe_reg_rs2_data.asSInt)
   io.dat.exe_br_ltu := (exe_reg_op1_data.asUInt < exe_reg_rs2_data.asUInt)
   io.dat.exe_br_type:= exe_reg_ctrl_br_type

   io.dat.mem_ctrl_dmem_val := mem_reg_ctrl_mem_val

   // datapath to data memory outputs
   io.dmem.en   := exe_reg_ctrl_mem_val // (mem_reg_ctrl_mem_val && !io.dat.mem_data_misaligned)
   io.dmem.req.addr := exe_alu_out.asUInt//mem_reg_alu_out.asUInt
   io.dmem.req.fcn  := exe_reg_ctrl_mem_fcn
   io.dmem.req.typ  := exe_reg_ctrl_mem_typ
   io.dmem.req.data := exe_reg_rs2_data//mem_reg_rs2_data

   val wb_reg_inst = RegNext(mem_reg_inst)


}
