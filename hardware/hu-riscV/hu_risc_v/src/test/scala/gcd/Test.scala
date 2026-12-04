// See README.md for license details.
import chisel3._
import chisel3.experimental.BundleLiterals._
import chisel3.simulator.EphemeralSimulator._
import hu_risc_v.periphery.BootRom
import org.scalatest.freespec.AnyFreeSpec
import org.scalatest.matchers.must.Matchers
import hu_risc_v.periphery._
/**
  * This is a trivial example of how to run this Specification
  * From within sbt use:
  * {{{
  * testOnly gcd.GCDSpec
  * }}}
  * From a terminal shell use:
  * {{{
  * sbt 'testOnly gcd.GCDSpec'
  * }}}
  * Testing from mill:
  * {{{
  * mill %NAME%.test.testOnly gcd.GCDSpec
  * }}}
  */
class Test extends AnyFreeSpec  {
  "Gcd should calculate proper greatest common denominator" in {
    simulate(new BootRom("/home/thorben/workspace/workspace_chisel/hu_risc_v/BeispielSwProjekt/instruction_mem.hex")) {dut =>
      dut.reset.poke(true.B)
      dut.clock.step()
      dut.reset.poke(false.B)
      dut.clock.step()
      for {
            i <- 0 to 30//75000
          }
      {
        dut.io.addr.poke(i.U)
        println(dut.io.addr.peekValue().asBigInt.toString(16) + " " + dut.io.data.peekValue().asBigInt.toString(16))
        dut.clock.step()
      }
    }
  }
}
