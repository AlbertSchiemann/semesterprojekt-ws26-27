// SPDX-License-Identifier: BSD-3-Clause
// Copyright (c) 2026, Humboldt-Universität zu Berlin

package hu_riscv.processor

import chisel3._
import myCpld.pld.{BitwisePldExamples, BitwisePldParams}

object PlUnit {

  val params: BitwisePldParams = BitwisePldExamples.rv32CandidateAcc

  def OPCODE: UInt = "b0001011".U(7.W)

  def OPCODE3: UInt = "b0101011".U(7.W)

  def SUB_COMPUTE:   UInt = 0.U(2.W)
  def SUB_CFG_WRITE: UInt = 1.U(2.W)
  def SUB_ACC_READ:  UInt = 2.U(2.W)
  def SUB_ACC_WRITE: UInt = 3.U(2.W)

  val ACC_SEL_BIT:  Int = 27
  val ACC_LOAD_BIT: Int = 28

  val RS3_HI: Int = 31
  val RS3_LO: Int = 27
  val ACC_LOAD3_BIT: Int = 25

  require(params.width == 32, "the PL unit is integrated at XLEN = 32")
  require(params.cfgWordPort && !params.cfgScanPort,
    "the integration loads configuration through the word write port only")
  require(params.hasAccumulator, "pl.accr/pl.accw/accSel/accLoad need the accumulator")
  require(params.ctrlWidth == 3, "funct3 carries exactly the 3 broadcast ctrl bits")
  require(params.nOperands == 3, "encoding reads rs1, rs2 and old-rd/rs3/acc")
  require(params.cfgAddrBits == 3, "pl.cfgw takes a 3-bit word index in the rs2 field")
}
