package hu_risc_v.processor
import hu_risc_v.common.RISCVConstants
import hu_risc_v.processor.constants._

//TODO: When compiler bug SI-5604 is fixed in 2.10, change object Constants to
//      package object rocket and remove import Constants._'s from other files
object Constants extends
   SodorProcConstants with
   ScalarOpConstants with
   RISCVConstants with
   hu_risc_v.common.MemoryOpConstants
{
}
