package hu_risc_v.periphery

import chisel3._

class AddressDecoderIO extends Bundle {
  val address = Input(UInt(32.W))
  val read_en = Input(Bool())
  val write_en = Input(Bool())

}
class AddressDecoder {

}
