// SPDX-License-Identifier: BSD-3-Clause
// Copyright (c) 2026, Humboldt-Universität zu Berlin

package hu_riscv.periphery

import chisel3._
import chisel3.util._
import tessera.{AbftParams, AccelParams, TesseraAccel, TesseraParams}

class TesseraMmio(rows: Int, cols: Int, mTile: Int, abft: Boolean, block: Boolean, fault: Boolean) extends Module {
  val io = IO(new Bundle {
    val regAddr  = Input(UInt(8.W))
    val regWdata = Input(UInt(32.W))
    val regWen   = Input(Bool())
    val regRen   = Input(Bool())
    val regRdata = Output(UInt(32.W))
    val dreqX    = Output(Bool())
    val dreqY    = Output(Bool())
    val dreqW    = Output(Bool())
    val irq      = Output(Bool())
  })

  val params = TesseraParams(
    rows = rows, cols = cols, dataWidth = 8, accWidth = 32,
    psumIn = true,
    abft = if (abft) Some(AbftParams(block = block, maxBlockRows = mTile)) else None,
    faultInject = fault,
  )
  val accel = Module(new TesseraAccel(params, AccelParams(mTile = mTile)))

  accel.io.regAddr  := io.regAddr
  accel.io.regWdata := io.regWdata
  accel.io.regWen   := io.regWen
  accel.io.regRen   := io.regRen

  io.regRdata := RegEnable(accel.io.regRdata, 0.U(32.W), io.regRen)
  io.dreqX := accel.io.dreqX
  io.dreqY := accel.io.dreqY
  io.dreqW := accel.io.dreqW
  io.irq   := accel.io.irq
}
