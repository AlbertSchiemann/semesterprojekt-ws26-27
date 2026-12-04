package hu_risc_v.periphery

import chisel3._
import chisel3.util.experimental.loadMemoryFromFileInline

import hu_risc_v.common.IMemPortIO

class BootRom(fileName: String) extends Module{
  val io = IO(Flipped(new IMemPortIO()))
  val memory = SyncReadMem(8192,UInt(32.W))
  loadMemoryFromFileInline(memory, fileName)
  io.data := memory(io.addr / 4.U)
}
