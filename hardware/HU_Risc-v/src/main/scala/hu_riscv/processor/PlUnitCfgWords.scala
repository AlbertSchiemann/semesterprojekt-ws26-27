// SPDX-License-Identifier: BSD-3-Clause
// Copyright (c) 2026, Humboldt-Universität zu Berlin

package hu_riscv.processor

import myCpld.pld.BitwisePldExamples

object PlUnitCfgWords extends App {
  private val p = PlUnit.params
  println(p.summary)
  for (ex <- BitwisePldExamples.all :+ BitwisePldExamples.keccakXor3ChiPacked) {
    val words = ex.program(p).toWords
    println(s"\n// ${ex.name}: ${ex.semantics}")
    println(words.map(w => f"0x$w%08x").mkString("{ ", ", ", " }"))
  }
}
