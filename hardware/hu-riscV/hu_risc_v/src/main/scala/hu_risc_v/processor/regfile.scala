//**************************************************************************
// RISCV Processor Register File
//--------------------------------------------------------------------------
//

package hu_risc_v.processor

import chisel3._

class RFileIo extends Bundle()
{
   val rs1_addr = Input(UInt(5.W))
   val rs1_data = Output(UInt(32.W))
   val rs2_addr = Input(UInt(5.W))
   val rs2_data = Output(UInt(32.W))
   //val dm_addr = Input(UInt(5.W))
   //val dm_rdata = Output(UInt(32.W))
   //val dm_wdata = Input(UInt(32.W))
   //val dm_en = Input(Bool())

   val waddr    = Input(UInt(5.W))
   val wdata    = Input(UInt(32.W))
   val wen      = Input(Bool())
}

class RegisterFile extends Module
{
   val io = IO(new RFileIo())
   val regfile = Mem(32, UInt(32.W))
   when (io.wen && (io.waddr =/= 0.U))
   {
      regfile(io.waddr) := io.wdata
   }

   io.rs1_data := Mux((io.rs1_addr =/= 0.U), regfile(io.rs1_addr), 0.U)
   io.rs2_data := Mux((io.rs2_addr =/= 0.U), regfile(io.rs2_addr), 0.U)


}
