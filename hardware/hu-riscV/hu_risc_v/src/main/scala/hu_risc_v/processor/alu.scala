package hu_risc_v.processor

import chisel3._
import chisel3.util._
import hu_risc_v.processor.Constants._


// Statt nur ALU gesamte Execute Stage auslagern?

class AluIo extends Bundle {
    val default_alu_func: UInt = Input(UInt(32.W))
    val op1_data: UInt = Input(UInt(32.W))
    val op2_data: UInt = Input(UInt(32.W))
    val alu_func: UInt = Input(UInt(32.W))
    val out: UInt = Output(UInt(32.W))
}

class ALU extends Module {
   val io = IO(new AluIo())
   val alu_shamt     = io.op2_data(4,0).asUInt
   val exe_adder_out = (io.op1_data + io.op2_data)(32-1,0)
   io.out := MuxCase(io.default_alu_func.asUInt, Array(
                  (io.alu_func === ALU_ADD)  -> exe_adder_out,
                  (io.alu_func === ALU_SUB)  -> (io.op1_data - io.op2_data).asUInt,
                  (io.alu_func === ALU_AND)  -> (io.op1_data & io.op2_data).asUInt,
                  (io.alu_func === ALU_OR)   -> (io.op1_data | io.op2_data).asUInt,
                  (io.alu_func === ALU_XOR)  -> (io.op1_data ^ io.op2_data).asUInt,
                  (io.alu_func === ALU_SLT)  -> (io.op1_data.asSInt < io.op2_data.asSInt).asUInt,
                  (io.alu_func === ALU_SLTU) -> (io.op1_data < io.op2_data).asUInt,
                  (io.alu_func === ALU_SLL)  -> ((io.op1_data << alu_shamt)(32-1, 0)).asUInt,
                  (io.alu_func === ALU_SRA)  -> (io.op1_data.asSInt >> alu_shamt).asUInt,
                  (io.alu_func === ALU_SRL)  -> (io.op1_data >> alu_shamt).asUInt,
                  (io.alu_func === ALU_COPY_1)-> io.op1_data,
                  (io.alu_func === ALU_COPY_2)-> io.op2_data
                  ).toIndexedSeq)
}