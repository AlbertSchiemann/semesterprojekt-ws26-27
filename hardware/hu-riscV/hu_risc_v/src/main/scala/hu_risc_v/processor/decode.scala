package hu_risc_v.processor

import chisel3._
import chisel3.util._
import hu_risc_v.processor.Constants._

class DecIo extends Bundle {
    // ---- Inputs ----
    val dec_reg_inst: UInt = Input(UInt(32.W))
    // ---- Outputs ----
    val dec_op1_data_out: UInt = Output(UInt(32.W))
    val dec_op2_data_out: UInt = Output(UInt(32.W))
    val dec_rs2_data_out: UInt = Output(UInt(32.W))
    // ---- possible outs for mux's ----
    // val imm_z: UInt = Input(UInt()) // maybe deletable
    val dec_reg_pc: UInt = Input(UInt(32.W))
    val exe_alu_out: UInt = Input(UInt())
    val mem_wbdata: UInt = Input(UInt())
    val wb_reg_wbdata: UInt = Input(UInt())
    // ---- default values ----
    val rf_rs1_data: UInt = Input(UInt())
    // val dec_alu_op2: UInt = Input(UInt()) // maybe deletable
    val rf_rs2_data: UInt = Input(UInt())
    // ---- condition vars ----
    val op1_sel: UInt = Input(UInt())
    val op2_sel: UInt = Input(UInt())
    val exe_reg_wbaddr: UInt = Input(UInt())
    val mem_reg_wbaddr: UInt = Input(UInt())
    val wb_reg_wbaddr: UInt = Input(UInt())
    // val dec_rs1_addr: UInt = Input(UInt()) // maybe deletable
    val exe_reg_ctrl_rf_wen: Bool = Input(Bool())
    val mem_reg_ctrl_rf_wen: Bool = Input(Bool())
    val wb_reg_ctrl_rf_wen: Bool = Input(Bool())
    // val dec_rs2_addr: UInt = Input(UInt()) // maybe deletable
}

class Decoder extends Module {
    val io = IO(new DecIo())

    val dec_rs1_addr = io.dec_reg_inst(19, 15)
    val dec_rs2_addr = io.dec_reg_inst(24, 20)
    val dec_wbaddr = io.dec_reg_inst(11, 7)

    // immediates
    val imm_itype = io.dec_reg_inst(31, 20)
    val imm_stype = Cat(io.dec_reg_inst(31, 25), io.dec_reg_inst(11, 7))
    val imm_sbtype = Cat(io.dec_reg_inst(31), io.dec_reg_inst(7), io.dec_reg_inst(30, 25), io.dec_reg_inst(11, 8))
    val imm_utype = io.dec_reg_inst(31, 12)
    val imm_ujtype = Cat(io.dec_reg_inst(31), io.dec_reg_inst(19, 12), io.dec_reg_inst(20), io.dec_reg_inst(30, 21))


    val imm_z = Cat(Fill(27, 0.U), io.dec_reg_inst(19, 15))

    // sign-extend immediates
    val imm_itype_sext = Cat(Fill(20, imm_itype(11)), imm_itype)
    val imm_stype_sext = Cat(Fill(20, imm_stype(11)), imm_stype)
    val imm_sbtype_sext = Cat(Fill(19, imm_sbtype(11)), imm_sbtype, 0.U)
    val imm_utype_sext = Cat(imm_utype, Fill(12, 0.U))
    val imm_ujtype_sext = Cat(Fill(11, imm_ujtype(19)), imm_ujtype, 0.U)

    // Operand 2 Mux
    val dec_alu_op2 = MuxCase(0.U, Array(
       (io.op2_sel === OP2_RS2) -> io.rf_rs2_data, // io.op2_sel already in io
       (io.op2_sel === OP2_ITYPE) -> imm_itype_sext, // io.op2_sel already in io
       (io.op2_sel === OP2_STYPE) -> imm_stype_sext, // io.op2_sel already in io
       (io.op2_sel === OP2_SBTYPE) -> imm_sbtype_sext, // io.op2_sel already in io
       (io.op2_sel === OP2_UTYPE) -> imm_utype_sext, // io.op2_sel already in io
       (io.op2_sel === OP2_UJTYPE) -> imm_ujtype_sext // io.op2_sel already in io
    ).toIndexedSeq).asUInt
    
    if (USE_FULL_BYPASSING) {
        io.dec_op1_data_out := MuxCase(io.rf_rs1_data, Array(
            ((io.op1_sel === OP1_IMZ)) -> imm_z,
            ((io.op1_sel === OP1_PC)) -> io.dec_reg_pc,
            ((io.exe_reg_wbaddr === dec_rs1_addr) && (dec_rs1_addr =/= 0.U) && io.exe_reg_ctrl_rf_wen) -> io.exe_alu_out,
            ((io.mem_reg_wbaddr === dec_rs1_addr) && (dec_rs1_addr =/= 0.U) && io.mem_reg_ctrl_rf_wen) -> io.mem_wbdata,
            ((io.wb_reg_wbaddr === dec_rs1_addr) && (dec_rs1_addr =/= 0.U) && io.wb_reg_ctrl_rf_wen) -> io.wb_reg_wbdata
        ).toIndexedSeq)
        
        io.dec_op2_data_out := MuxCase(dec_alu_op2, Array(
            ((io.exe_reg_wbaddr === dec_rs2_addr) && (dec_rs2_addr =/= 0.U) && io.exe_reg_ctrl_rf_wen && (io.op2_sel === OP2_RS2)) -> io.exe_alu_out,
            ((io.mem_reg_wbaddr === dec_rs2_addr) && (dec_rs2_addr =/= 0.U) && io.mem_reg_ctrl_rf_wen && (io.op2_sel === OP2_RS2)) -> io.mem_wbdata,
            ((io.wb_reg_wbaddr === dec_rs2_addr) && (dec_rs2_addr =/= 0.U) && io.wb_reg_ctrl_rf_wen && (io.op2_sel === OP2_RS2)) -> io.wb_reg_wbdata
        ).toIndexedSeq)

        io.dec_rs2_data_out := MuxCase(io.rf_rs2_data, Array(
            ((io.exe_reg_wbaddr === dec_rs2_addr) && (dec_rs2_addr =/= 0.U) && io.exe_reg_ctrl_rf_wen) -> io.exe_alu_out,
            ((io.mem_reg_wbaddr === dec_rs2_addr) && (dec_rs2_addr =/= 0.U) && io.mem_reg_ctrl_rf_wen) -> io.mem_wbdata,
            ((io.wb_reg_wbaddr === dec_rs2_addr) && (dec_rs2_addr =/= 0.U) && io.wb_reg_ctrl_rf_wen) -> io.wb_reg_wbdata
        ).toIndexedSeq)
    }
    else {
      // Rely only on control interlocking to resolve hazards
      io.dec_op1_data_out := MuxCase(io.rf_rs1_data, Array(
         ((io.op1_sel === OP1_IMZ)) -> imm_z,
         ((io.op1_sel === OP1_PC)) -> io.dec_reg_pc
      ).toIndexedSeq)
      io.dec_rs2_data_out := io.rf_rs2_data
      io.dec_op2_data_out := dec_alu_op2
    }
    
}