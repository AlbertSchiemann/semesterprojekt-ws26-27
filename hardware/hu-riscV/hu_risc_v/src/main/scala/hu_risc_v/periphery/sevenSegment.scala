package hu_risc_v.periphery

import chisel3._
import chisel3.util._

class sevenSegment() extends Module {
  val io = IO(new Bundle {
    val number = Input(UInt(4.W))
    val segments = Output(UInt(8.W))
  })
  switch(io.number) {
    is(0.U) {io.segments := 0x01.U}
    is(1.U) {io.segments := 0x4f.U}
    is(2.U) {io.segments := 0x12.U}
    is(3.U) {io.segments := 0x06.U}
    is(4.U) {io.segments := 0x4c.U}
    is(5.U) {io.segments := 0x24.U}
    is(6.U) {io.segments := 0x20.U}
    is(7.U) {io.segments := 0x0f.U}
    is(8.U) {io.segments := 0x00.U}
    is(9.U) {io.segments := 0x04.U}
    is(0xA.U) {io.segments := 0x08.U}
    is(0xB.U) {io.segments := 0x60.U}
    is(0xC.U) {io.segments := 0x31.U}
    is(0xD.U) {io.segments := 0x42.U}
    is(0xE.U) {io.segments := 0x30.U}
    is(0xF.U) {io.segments := 0x38.U}
  }
}
