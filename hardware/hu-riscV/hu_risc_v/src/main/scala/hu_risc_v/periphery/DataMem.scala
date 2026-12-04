package hu_risc_v.periphery

import chisel3._
import chisel3.util.experimental.loadMemoryFromFileInline
import hu_risc_v.common.MemPortIO
import chisel3.util.{UIntToOH, is, switch}
import hu_risc_v.common.Constants._

class UsesMem(memoryDepth: Int, path: String) extends Module {
  val io = IO(new Bundle {
    val address = Input(UInt(13.W))
    val in_value  = Input(UInt(32.W))
    val wr = Input(UInt(1.W)) //toDo Bool?
    val wrMask = Input(UInt(4.W))
    val out_value   = Output(UInt(32.W))

  })

  val memory = SyncReadMem(memoryDepth, Vec(4, UInt(8.W)))
  loadMemoryFromFileInline(memory, path)

  val rdVec = memory.read(io.address )
  io.out_value := rdVec(3) ## rdVec(2) ## rdVec(1) ## rdVec(0)
  val wrVec = Wire(Vec (4, UInt (8.W)))
  val wrMask = Wire(Vec (4, Bool ()))
  wrMask := io.wrMask.asBools

  for (i <- 0 until 4) {
    wrVec (i) := io.in_value(i * 8 + 7, i * 8)
    wrMask (i) := io.wrMask (i)
  }

  when(io.wr === 1.U) {
    memory.write(io.address , wrVec , wrMask )
  }
}

class DMem(path: String) extends Module {
  val io = IO(Flipped(new MemPortIO(32)))
  val memoryByteOutputDistributer = Module(new MemoryByteOutputDistributer)
  val memoryByteInputDistributer = Module(new MemoryByteInputDistributer)
  val memory = Module(new UsesMem(8192, path))
  val hold_reg_last_val = Reg(UInt(32.W))
  val typeReg = RegInit(0.asUInt(MT_X.getWidth.W))
  val addrReg = RegInit(0.asUInt(2.W))
  val enReg = RegInit(false.B)
  addrReg := io.req.addr(1,0) //todo: take the bundle not the single signals
  typeReg := io.req.typ
  enReg := io.en

  memory.io.address := io.req.addr(12,2)

  memory.io.wrMask := 15.U
  switch(io.req.typ) {
    is(MT_B_i.U) {
      memory.io.wrMask := UIntToOH(io.req.addr(1,0))
    }
    is(MT_BU_i.U) {
      memory.io.wrMask := UIntToOH(io.req.addr(1,0))
    }

    is(MT_H_i.U) {
      when(io.req.addr(1) === 0.U) {
        memory.io.wrMask := 3.U
      }.otherwise {
        memory.io.wrMask := 12.U
      }
    }
    is(MT_HU_i.U) {
      when(io.req.addr(1) === 0.U) {
        memory.io.wrMask := 3.U
      }.otherwise {
        memory.io.wrMask := 12.U
      }
    }
    is(MT_W_i.U) {
      memory.io.wrMask := 15.U
    }
  }

  io.data := 0.U
  when(enReg) {
    io.data := memoryByteOutputDistributer.io.out_value4rd.asUInt
  }
  memory.io.wr := io.req.fcn


  memoryByteInputDistributer.io.in_value(0) := io.req.data(7,0)
  memoryByteInputDistributer.io.in_value(1) := io.req.data(15,8)
  memoryByteInputDistributer.io.in_value(2) := io.req.data(23,16)
  memoryByteInputDistributer.io.in_value(3) := io.req.data(31,24)
  memoryByteInputDistributer.io.address := io.req.addr(1,0)
  memoryByteInputDistributer.io.opTyp := io.req.typ

  memory.io.in_value := 0.U
  when(io.en) {
    memory.io.in_value := memoryByteInputDistributer.io.out_value.asUInt
  }

  memoryByteOutputDistributer.io.address := addrReg
  memoryByteOutputDistributer.io.opTyp := typeReg
  memoryByteOutputDistributer.io.in_value(0) := memory.io.out_value(7,0)
  memoryByteOutputDistributer.io.in_value(1) := memory.io.out_value(15,8)
  memoryByteOutputDistributer.io.in_value(2) := memory.io.out_value(23,16)
  memoryByteOutputDistributer.io.in_value(3) := memory.io.out_value(31,24)

}

class MemoryByteInputDistributer extends Module {
  val io = IO(new Bundle {
    val in_value = Input(Vec(4, UInt(8.W)))
    val address = Input(UInt(2.W)) //two LSBs of Memory Address
    val opTyp = Input(UInt(MT_X.getWidth.W))
    val out_value = Output(Vec(4, UInt(8.W)))
  })

  io.out_value(0) := 0.U
  io.out_value(1) := 0.U
  io.out_value(2) := 0.U
  io.out_value(3) := 0.U

  switch(io.opTyp) {
    is(MT_B_i.U) {
      io.out_value(io.address) := io.in_value(0)
    }

    is(MT_H_i.U) {
      io.out_value(io.address) := io.in_value(0)
      io.out_value(io.address + 1.U) := io.in_value(1)
    }
    is(MT_W_i.U) {
      io.out_value := io.in_value
    }
  }
}

class MemoryByteOutputDistributer extends Module {
  val io = IO(new Bundle {
    val in_value = Input(Vec (4, UInt (8.W)))
    val address = Input(UInt(2.W)) //two LSBs of Memory Address
    val opTyp = Input(UInt(MT_X.getWidth.W))
    val out_value4rd = Output(Vec (4, UInt (8.W)))
  })

  io.out_value4rd(0) := 0.U
  io.out_value4rd(1) := 0.U
  io.out_value4rd(2) := 0.U
  io.out_value4rd(3) := 0.U

  switch(io.opTyp) {
    is(MT_B_i.U) { //8 Bit
      io.out_value4rd(0) := io.in_value(io.address)
    }
    is(MT_BU_i.U) { //8 Bit
      io.out_value4rd(0) := io.in_value(io.address)
    }
    is(MT_H_i.U) {
      when(io.address(1) === 0.U) {
        io.out_value4rd(0) := io.in_value(0)
        io.out_value4rd(1) := io.in_value(1)
      }.otherwise {
        io.out_value4rd(0) := io.in_value(2)
        io.out_value4rd(1) := io.in_value(3)
      }
    }
    is(MT_HU_i.U) {
      when(io.address(1) === 0.U) {
        io.out_value4rd(0) := io.in_value(0)
        io.out_value4rd(1) := io.in_value(1)
      }.otherwise {
        io.out_value4rd(0) := io.in_value(2)
        io.out_value4rd(1) := io.in_value(3)
      }
    }
    is(MT_W_i.U) {
      io.out_value4rd := io.in_value
    }
    //is(3.U) {
    //toDo is it possible to throw an exception at simulation time? here would be a situation
    //}
  }
}
