package hu_risc_v


import chisel3._
import chisel3.util.{is, switch}
import circt.stage.ChiselStage
import hu_risc_v.periphery.{BootRom, Clint, DMem, SenderReceiver}
import hu_risc_v.processor.Core

class TopLevel(pathToMemFiles: String) extends Module {
  val io = IO (new Bundle {
    val GPO = Output(UInt(16.W))
    val timerIRQ = Output(Bool()) //debug output, delete when finishing the irq
    val faultIRQ = Input(Bool())
    //val RS232TX_val = Output(UInt(8.W))
    //val RS232txValidOut = Output(Bool())
    //val RS232rxReadyOut = Output(Bool())
    val RS232TX = Output(Bool())

  })

  val core = Module(new Core)
  val imem = Module(new BootRom(pathToMemFiles + "instruction_mem.hex"))
  val dmem = Module(new DMem(pathToMemFiles + "data_mem.hex"))
  val uart = Module(new SenderReceiver(90000000, 115200))
  //val clint = Module(new Clint(90))

  //var gpio = Module(new GPIO(16))
  private val gpoValReg = RegInit(0.asUInt(16.W))
  private val rs232txValReg = RegInit(0.asUInt(8.W))
  private val dmemAddrMMIOReg = RegInit(0.asUInt(32.W))
  private val mmioValReg = Reg(UInt(32.W))


  private val testMMIOReg = RegInit(0.asUInt(32.W))
  private val riscv_mtimecmp = RegInit(0xFFFFFFF.asUInt(32.W)) // toDo set to zero, when irq en is implemented
  private val riscv_mtime = RegInit(0.asUInt(32.W))


  var rs232txValidReg = RegInit(false.asBool)
  private val rs232txValidWire = Wire(Bool())
  imem.io <> core.io.imem
  dmem.io.req <> core.io.dmem.req



  uart.io.value := rs232txValReg
  uart.io.valid := rs232txValidReg
  io.RS232TX := uart.io.txd
  //io.RS232rxReadyOut := uart.io.ready_rx

  dmemAddrMMIOReg := core.io.dmem.req.addr

  when(core.io.counter.counter0(9,0) === 900.U) {
    riscv_mtime := riscv_mtime + 1.U
  }

  io.timerIRQ := riscv_mtime === riscv_mtimecmp
  core.io.timerIRQ := riscv_mtime === riscv_mtimecmp

  core.io.faultIRQ := io.faultIRQ

  mmioValReg := 1.U
  switch(core.io.dmem.req.addr) {
    is(0x2004000.U) {mmioValReg := riscv_mtimecmp}
    is(0x200BFF8.U) {mmioValReg := riscv_mtime}
    is(0x200C000.U) {mmioValReg := core.io.counter.counter0(31,0)}
    is(0x200C004.U) {mmioValReg := core.io.counter.counter0(63,32)}
    is(0x64000008.U) {mmioValReg := 1910.U}
    is(0x64000F00.U) {mmioValReg := testMMIOReg}
  }

  when(dmemAddrMMIOReg >= 0x2000000.U) {
    core.io.dmem.data := mmioValReg
  }.otherwise{
    core.io.dmem.data := dmem.io.data
  }

  uart.io.rxd := 0.U
  uart.io.ready := 1.U

  //gpio.io.input <> core.io.dmem

  rs232txValidWire := false.B
  when(core.io.dmem.req.addr > 0x2000000.U) {
    //gpio.io.input.req.en := true.B
    dmem.io.en := false.B
    when(core.io.dmem.en && core.io.dmem.req.fcn === 1.U) {
      switch(core.io.dmem.req.addr) {
        is(0x2004000.U) {riscv_mtimecmp := core.io.dmem.req.data}
        is(0x200BFF8.U) {riscv_mtime := core.io.dmem.req.data}
        is(0x64000F00.U) {testMMIOReg := core.io.dmem.req.data}
        is(0xFFFFFF0.U) {gpoValReg := core.io.dmem.req.data(15, 0)}
        is(0x64000000.U) {
          rs232txValReg := core.io.dmem.req.data(7, 0)
          rs232txValidWire := true.B
        }
      }
    }
  }.otherwise{
    dmem.io.en := core.io.dmem.en
  }
  /*
  when(core.io.dmem.req.addr === 0x64000F00.U && core.io.dmem.en && core.io.dmem.req.fcn === 1.U) {
    dmem.io.en := false.B
    testMMIOReg := core.io.dmem.req.data
  }.otherwise {
    dmem.io.en := core.io.dmem.en
  }
  when(core.io.dmem.req.addr === 0xFFFFFF0.U && core.io.dmem.en) {
    dmem.io.en := false.B
    gpoValReg := core.io.dmem.req.data(15, 0)
  }.otherwise {
    dmem.io.en := core.io.dmem.en
  }

  when(core.io.dmem.req.addr === 0x64000000.U && core.io.dmem.en && core.io.dmem.req.fcn === 1.U) {
    rs232txValReg := core.io.dmem.req.data(7, 0)
    rs232txValidWire := true.B
  }.otherwise{
    rs232txValidWire := false.B
    dmem.io.en := core.io.dmem.en
  }
*/


  rs232txValidReg := rs232txValidWire
  //io.RS232TX_val := rs232txReg
  io.GPO := gpoValReg//gpio.io.input.data
  //io.RS232txValidOut := rs232txValidReg
  //gpio.io.input.data := 0x0.U
  //io.RS232txValidOut := rs232txValidWire
  //io.RS232TX_SIM_out := rs232txValidReg
}
object TopLevel extends App {
  val archBitWidth: Int = 32 // toDo Conf object DMemory with Parameters...

  val std_test : String = "/home/dsuser4/hu-riscV/hu_risc_v/rv32iProgramm/"
  val csrRestProg: String = "/home/thorben/workspace/workspace_rv/rv32i_csr_Programm/" // the same as with the bit width -> to Conf object
  val csrTimer: String =  "/home/thorben/workspace/workspace_chisel/hu_risc_v/testProgamms/rv32i_csr_timer/"

  ChiselStage.emitSystemVerilogFile(
    new TopLevel(std_test),
    firtoolOpts = Array("-disable-all-randomization", "-strip-debug-info")//, "--lower-memories")
  )
}