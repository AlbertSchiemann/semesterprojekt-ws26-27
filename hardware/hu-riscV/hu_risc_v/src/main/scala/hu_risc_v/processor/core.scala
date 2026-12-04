//**************************************************************************
// RISCV Processor
//--------------------------------------------------------------------------

package hu_risc_v.processor

import chisel3._
import circt.stage.ChiselStage
import hu_risc_v.common._


class CoreIo extends Bundle
{
   //val ddpath = Flipped(new DebugDPath())
   //val dcpath = Flipped(new DebugCPath())
   val imem = new IMemPortIO//MemPortIo(32)
   val dmem = new MemPortIO(32)
   val counter = new SysCounterIO
   val timerIRQ = Input(Bool())
   val faultIRQ = Input(Bool())
   //val sysCnt = Output(UInt(32.W))
   //val mmioVal = Output(UInt(32.W))
   //val mmioAddr = Output(UInt(32.W))
   //val mmioEn = Output(Bool())
}

abstract class AbstractCore extends Module {
   //val mem_ports: Seq[MemPortIo]
   //val interrupt: CoreInterrupts
   val hartid: UInt
   val reset_vector: UInt
   val io: Data
}

class Core extends Module
{
   val io = IO(new CoreIo())
   val c  = Module(new CtlPath())
   val d  = Module(new DatPath())

   val counter = Module(new SysCounter)
   //var imem = Module(new BootRom(pathToMemFiles + "instruction_mem.hex"))//"/home/thorben/workspace/workspace_chisel/hu_risc_v_24/BeispielSwProjekt/instruction_mem.hex"))
   //var dmem = Module(new DMem(pathToMemFiles + "data_mem.hex"))


   c.io.ctl  <> d.io.ctl
   c.io.dat  <> d.io.dat

   io.imem <> c.io.imem
   io.imem <> d.io.imem

   //io.dmem <> c.io.dmem
   //io.dmem <> d.io.dmem

   io.dmem <> c.io.dmem
   io.dmem <> d.io.dmem

   //io.mmioVal := d.io.dmem.req.data
   //io.mmioAddr := d.io.dmem.req.addr
   //io.mmioEn := d.io.dmem.req.en

   //io.mmio0 <> c.io.dmem
   //io.mmio0 <> d.io.dmem

   //d.io.ddpath <> io.ddpath
   //c.io.dcpath <> io.dcpath

   counter.io <> io.counter

   d.io.hartid := 1234.U
   d.io.reset_vector := 0.U
   d.io.timerInterrupt := io.timerIRQ
   d.io.faultDetectInterrupt := io.faultIRQ

   //val mem_ports = List(io.dmem, io.imem)
   val hartid = 1234.U
   val reset_vector = 0.U
}


/*
object Core extends App {
   val archBitWidth: Int = 32 // toDo Conf object DMemory with Parameters...
   val path: String = "/home/thorben/workspace/workspace_chisel/hu_risc_v_24/BeispielSwProjekt/" // the same as with the bit width -> to Conf object
   val pathDmem: String = path + "data_mem.hex"
   private val data_mem_path = scala.io.Source.fromFile(pathDmem)
   private val splitSource: collection.mutable.Seq[String] = collection.mutable.Seq.fill(archBitWidth / 8)("") //Array[String] = Array.ofDim(4)
   data_mem_path.getLines().zipWithIndex.foreach{
      case (line, lineNr) =>
         splitSource(lineNr%(archBitWidth/8)) += (line + "\n")
   }

   splitSource.zipWithIndex.foreach{
      case (splittedBytes, byteNr) =>
         val byteHexfile: os.Path = os.Path(pathDmem.patch(pathDmem.length-4, "_" + byteNr.toString, 0))
         os.write.over(byteHexfile, splittedBytes)
   }
   data_mem_path.close()
   //(circt.stage.ChiselStage.emitSystemVerilogFile(new DMemory(path))) // for the future...
   (new chisel3.stage.ChiselStage).emitVerilog(new Core(path))
}

 */
 /*
object Core extends App {
   ChiselStage.emitSystemVerilogFile(
      new Core(),//("/home/thorben/workspace/workspace_chisel/hu_risc_v/BeispielSwProjekt/instruction_mem.hex"),
      firtoolOpts = Array("-disable-all-randomization", "-strip-debug-info")
   )
}

  */