//**************************************************************************
// Scratchpad Memory (asynchronous)
//--------------------------------------------------------------------------
//
// Christopher Celio
// 2013 Jun 12
//
// Provides a variable number of ports to the core, and one port to the HTIF
// (host-target interface).
//
// Assumes that if the port is ready, it will be performed immediately.
// For now, don't detect write collisions.
//
// Optionally uses synchronous read (default is async). For example, a 1-stage
// processor can only ever work using asynchronous memory!

package hu_risc_v.common

import chisel3._
import chisel3.util._
import chisel3.experimental._

import Constants._
import hu_risc_v.common.Util._

trait MemoryOpConstants
{
   val MT_X  = 0.asUInt(3.W)
   val MT_X_i  = 0
   val MT_B  = 1.asUInt(3.W)
   val MT_B_i  = 1
   val MT_H  = 2.asUInt(3.W)
   val MT_H_i  = 2
   val MT_W  = 3.asUInt(3.W)
   val MT_W_i  = 3
   val MT_D  = 4.asUInt(3.W)
   val MT_D_i  = 4
   val MT_BU = 5.asUInt(3.W)
   val MT_BU_i = 5
   val MT_HU = 6.asUInt(3.W)
   val MT_HU_i = 6
   val MT_WU = 7.asUInt(3.W)
   val MT_WU_i = 7

   val M_X   = "b0".asUInt(1.W)
   val M_XRD = "b0".asUInt(1.W) // int load
   val M_XWR = "b1".asUInt(1.W) // int store

   val DPORT = 0
   val IPORT = 1
}

class IMemPortIO extends Bundle
{// from the pov of the datapath
   val addr = Output(UInt(32.W))
   val data = Input(UInt(32.W))
}

// from the pov of the datapath
class MemPortIO(data_width: Int) extends Bundle
{
   val req  = new MemReq(data_width)
   val en = Output(Bool())
   val data = Input(UInt(data_width.W))
   //val resp   = Flipped(new ValidIO(new MemResp(data_width)))
}

class MemReq(data_width: Int) extends Bundle
{
   val addr = Output(UInt(32.W))
   val data = Output(UInt(data_width.W))
   val fcn  = Output(UInt(M_X.getWidth.W))  // memory function code load / store
   val typ  = Output(UInt(MT_X.getWidth.W)) // memory type - byte, 16, 32 Bit

   // To convert MemPortIO type to sign and size in TileLink format: subtract 1 from type, then take inversed MSB as signedness
  // and the remaining two bits as TileLink size
  def getTLSize = (typ - 1.U)(1, 0)
  def getTLSigned = ~(typ - 1.U)(2)
  def setType(tlSigned: Bool, tlSize: UInt) = { typ := Cat(~tlSigned, tlSize + 1.U) }
}

