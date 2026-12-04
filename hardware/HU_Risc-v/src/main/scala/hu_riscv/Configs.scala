// SPDX-License-Identifier: BSD-3-Clause
// Copyright (c) 2026, Humboldt-Universität zu Berlin

package hu_riscv

/** The named generator configurations, split out of TopParams.scala.
  *
  * WHY A TRAIT AND NOT AN OBJECT: `object TopParams` is the case class's
  * companion and must therefore stay in TopParams.scala. Mixing the presets in
  * as a trait moves ~630 lines out of the schema file while leaving every call
  * site (`TopParams.IMB`, `TopParams.all("I_TMR_B3")`, the sweep harness, the
  * test suite) resolving exactly as before — a file move, not an API change.
  * Nothing here is Chisel: every netlist stays byte-identical.
  *
  * Layout: sweep-axis bases first, then the option variants, then the
  * functional-safety configurations, then the lookup map `all`.
  *
  * See Doc/worksummarys/2026-05-01_generator_activation_closure.md §1 for the
  * verified-cell coverage table and §2 for the anchor md5s.
  *
  * `all` enumerates every legal point in the DSD-2026 sweep matrix:
  *   single-issue (10): I, IM, IB, IMB, IMC, IMCB, IMF, IMFC, IMFB, IMFCB
  *   dual-issue   (6):  DualI, DualIM, DualIB, DualIMB, DualIMF, DualIMFB
  * The combinations DualIMC / DualIMCB / DualIMFC / DualIMFCB are illegal
  * (C-ext + dual-issue is forbidden by the require in the case-class body).
  *
  * MATURITY: the configurations whose names carry a safety suffix (_DCLS,
  * _TMR, _B2, _B3 and everything derived from them) select mechanisms that are
  * IMPLEMENTED AND EXERCISED IN SIMULATION ONLY. They carry no qualification
  * argument and no claim that any safety property is complete — see the
  * PROVISIONAL banner over the safety fields in TopParams.scala.
  */
trait ConfigPresets {
  // NB: every config below is a `lazy val` (not `val`). Each new TopParams ctor
  // field adds a default-arg load at every `.copy(...)` site; with ~70 sites this
  // pushed the object's static initializer (<clinit>) over the JVM 64 KiB method
  // limit ("Method too large") — first when safetyMmioGate was added (fixed by
  // making `all` lazy), again when safetyMmioGateFifo was added. Deferring each
  // config's construction out of <clinit> via `lazy` keeps it under. Pure
  // init-timing change — ZERO elaboration effect; every netlist byte-identical
  // (verified by the anchor MD5s).
  // Sweep-axis bases (single-issue). Names encode enabled extensions.
  lazy val I:     TopParams = TopParams()
  lazy val IM:    TopParams = I.copy(enableMExtension = true)
  lazy val IB:    TopParams = I.copy(enableBExtension = true)
  lazy val IMB:   TopParams = IM.copy(enableBExtension = true)
  lazy val IMC:   TopParams = IM.copy(enableCExtension = true)
  lazy val IMCB:  TopParams = IMB.copy(enableCExtension = true)
  // PL-unit variants: the myPL BitwisePld FU on custom-0 (enablePlUnit).
  // I_PL is the minimal diff-vs-I reference; IMB_PL the realistic pairing
  // (the PL complements Zbb/Zbs — three-operand + neighbour-tap functions
  // that B does not cover) and the ISA-suite regression config (rv32im).
  lazy val I_PL:   TopParams = I.copy(enablePlUnit = true)
  lazy val IMB_PL: TopParams = IMB.copy(enablePlUnit = true)
  // Tessera accelerator variants: IM plus DMA-MEM, a 3-channel DMA controller
  // (X / Y / W pacing) and the 4x4 int8 array; _ABFT adds the checksum column,
  // the block checksum and the fault-injection registers the test program
  // uses to exercise detection, in-place correction and recomputation.
  // Regression config: rv32i_tessera_test.
  lazy val IM_TESSERA: TopParams = IM.copy(withDmaMem = true, withDmaController = true, dmaChannels = 3,
    withTessera = true)
  lazy val IM_TESSERA_ABFT: TopParams = IM_TESSERA.copy(tesseraAbft = true, tesseraBlockChecksum = true, tesseraFaultInject = true)
  lazy val IM_TESSERA_8X8: TopParams = IM_TESSERA.copy(tesseraRows = 8, tesseraCols = 8)
  lazy val IMF:   TopParams = IM.copy(enableFExtension = true)
  // WCET calibration point for the two-bits-per-cycle FDIV/FSQRT (13 instead
  // of 26 cycles) on the single-issue pipeline; DualIMFB_r2_d2 below is the
  // only other config with fpDivStepsPerCycle = 2 and it is dual-issue.
  // Doc/research/wcet_model_variants_plan_2026-10-20.md, phase 1.
  lazy val IMF_d2: TopParams = IMF.copy(fpDivStepsPerCycle = 2)
  lazy val IMFC:  TopParams = IMC.copy(enableFExtension = true)
  lazy val IMFB:  TopParams = IMB.copy(enableFExtension = true)
  lazy val IMFCB: TopParams = IMCB.copy(enableFExtension = true)

  // Dual-issue variants. C-extension + dual-issue is forbidden, so there is
  // no DualIMC / DualIMCB / DualIMFCB.
  lazy val DualI:    TopParams = I.copy(enableDualIssue = true)
  lazy val DualIM:   TopParams = IM.copy(enableDualIssue = true)
  lazy val DualIB:   TopParams = IB.copy(enableDualIssue = true)
  lazy val DualIMB:  TopParams = IMB.copy(enableDualIssue = true)
  lazy val DualIMF:  TopParams = IMF.copy(enableDualIssue = true)
  lazy val DualIMFB: TopParams = IMFB.copy(enableDualIssue = true)
  // Phase 2b IRQ-latency study: faster F + I divider (D = 13 instead of 26).
  lazy val DualIMFB_r2_d2: TopParams = DualIMFB.copy(
    fpDivStepsPerCycle = 2,
    divSteps = 2,
  )
  // Dual-issue + PL unit (Slot-A-only, IssueLogic check 12 — see
  // Doc/research/pl_dual_issue.md). Mirrors the IMB_PL rationale: the
  // realistic pairing and the PL regression config for the dual-issue axis;
  // ΔFF/Δnetlist reference is DualIMB.
  lazy val DualIMB_PL: TopParams = DualIMB.copy(enablePlUnit = true)

  // Functional-safety configurations (FuSi phase 1). Suffix encodes the
  // redundancy mode on top of the named base config.
  lazy val I_DCLS:       TopParams = I.copy(safetyMode = SafetyMode.DualLockstep)
  lazy val I_TMR:        TopParams = I.copy(safetyMode = SafetyMode.TripleVoting)
  lazy val DualIMB_DCLS: TopParams = DualIMB.copy(safetyMode = SafetyMode.DualLockstep)
  // FuSi block 2: I_DCLS / I_TMR plus store gating and memory SECDED.
  // I_DCLS itself stays untouched so every block-1/1.5 measurement remains
  // reproducible on its exact netlist.
  lazy val I_DCLS_B2: TopParams = I_DCLS.copy(safetyStoreGate = true, withMemEcc = true)
  lazy val I_TMR_B2:  TopParams = I_TMR.copy(safetyStoreGate = true, withMemEcc = true)
  // PL unit under the DETECTION safety modes (comparison-sphere stage,
  // Doc/research/pl_safety_integration.md): the PL state-commit lanes ride the
  // safetyVector, so a divergent config/accumulator commit is flagged like any
  // other commit. The recovery modes (safetyRollback/safetyResync) stay
  // require-excluded — see the enablePlUnit require above. I_DCLS / I_TMR stay
  // untouched so every block-1/1.5 measurement remains reproducible.
  lazy val I_DCLS_PL: TopParams = I_DCLS.copy(enablePlUnit = true)
  lazy val I_TMR_PL:  TopParams = I_TMR.copy(enablePlUnit = true)
  // FuSi block 3 phase 3b: I_DCLS_B2 plus checkpoint/rollback. I_DCLS_B2
  // stays untouched so every block-2/3a measurement remains reproducible.
  lazy val I_DCLS_B3: TopParams = I_DCLS_B2.copy(safetyRollback = true)
  // Measurement-only variant: a small checkpoint period so short workloads
  // (riscv-tests, embench) have a valid checkpoint before the injection point
  // and the rollback distance is short. Identical re-sync logic; only the
  // period differs from the shipping I_DCLS_B3 (65536).
  lazy val I_DCLS_B3_fast: TopParams = I_DCLS_B3.copy(safetyCkptPeriod = 256)
  // FuSi block 3 phase 3c: I_TMR_B2 plus TMR majority re-sync. I_TMR_B2
  // stays untouched so every block-1/1.5/2 measurement remains reproducible.
  lazy val I_TMR_B3: TopParams = I_TMR_B2.copy(safetyResync = true)
  // FuSi cross-replica register-file scrub (STAGED-1: detection + escalation).
  // I_TMR_B3 plus the intra-replica Mem-vs-mirror scan folded into the resync
  // trigger. I_TMR_B3 stays untouched (anchor 4f52db46); this config's netlist
  // DIFFERS by construction (the scan logic). See safetyRegfileScrub.
  lazy val I_TMR_B3_SCRUB: TopParams = I_TMR_B3.copy(safetyRegfileScrub = true)
  // FuSi scrub-comparator self-check (V-2 analogue): _SCRUB plus the periodic
  // walking-bit proof test of the Mem-vs-mirror comparator. _SCRUB stays
  // untouched (its netlist DIFFERS from these by the proof-test logic only).
  lazy val I_TMR_B3_SCRUB_SC: TopParams = I_TMR_B3_SCRUB.copy(regfileScrubSelfCheck = true)
  // MEASUREMENT-ONLY FIRE vehicle: the self-check with the comparator forced
  // stuck-at-agree and a fast cadence (proof every 2 sweeps) so scrubStFail
  // latches within a handful of sweeps. Never an anchor.
  lazy val I_TMR_B3_SCRUB_SC_DEFEAT: TopParams =
    I_TMR_B3_SCRUB_SC.copy(regfileScrubSelfCheckDefeat = true, regfileScrubSelfCheckSweeps = 2)
  // FuSi per-replica register-file SECDED ECC (STAGE 1) — the 2x2 regfile-
  // protection comparison matrix against the DWC scrub (design memo
  // regfile_ecc_vs_scrub_comparison_design.md §3.1): I_TMR_B3 (none, the 1.75%
  // baseline) / _SCRUB (DWC detect) / _ECC (SECDED local-correct) / _ECC_SCRUB
  // (both — ECC primary + scrub latent-fault backstop). I_TMR_B3 stays
  // untouched (anchor 4f52db46); these netlists DIFFER by construction.
  lazy val I_TMR_B3_ECC: TopParams = I_TMR_B3.copy(safetyRegfileEcc = true)
  lazy val I_TMR_B3_ECC_SCRUB: TopParams = I_TMR_B3.copy(safetyRegfileEcc = true, safetyRegfileScrub = true)
  // Measurement-only variant for the phase 3c-2 exact-offset re-sync proof.
  // The fail-operational write-back repairs the deviant replica FORWARD from
  // the LIVE (moving) majority through the serial rbRestore GPR walk (one
  // register per cycle, 31 cycles). For the repaired replica to land back in
  // lockstep at its CORRECT temporal offset, the write-back must complete and
  // the staggered release must fire exactly lockstepDelay-derived cycles after
  // capture — which is only possible when the temporal offset is at least the
  // walk duration (else the serial walk is still in flight when the offset
  // window closes). lockstepDelay = 40 (> the 31-cycle walk) makes the offset
  // window large enough for the walk to fit, so the deviant re-syncs to its
  // exact non-zero offset on an actively-executing instruction stream. The
  // re-sync LOGIC is identical to the shipping I_TMR_B3; only the offset
  // (and thus the alignment-delay depth) differs — the analogue of
  // I_DCLS_B3_fast for the 3b-3 measurement. lockstepDelay = 41 is a PRIME so
  // it is divisible by no small loop period — this keeps the supplementary
  // PC-stream cross-correlation offset proof free of loop aliasing (a lag that
  // divides the workload's inner-loop period would alias to lag 0). 41 > the
  // 31-cycle GPR walk, so the staggered release lands the deviant at its exact
  // offset on the live stream.
  lazy val I_TMR_B3_slow: TopParams = I_TMR_B3.copy(lockstepDelay = 41, safetyResyncPcDelay = 4, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 3)

  // FuSi block 3 phase 3c (parallel GPR restore) — measurement variants pinning
  // the residual "Floor B" (PC/GPR coherence depth) that remains AFTER the
  // serial-walk "Floor A" (31) is removed by the parallel banked restore. The
  // re-execute-from-committed-state repair needs the restore PC ~pcDelay cycles
  // back (to re-play the in-flight instructions) and the flushed deviant pays a
  // pipeline-depth refill, so it can only land at offset >= ~pipeline depth.
  // Empirically (rv32i_hello, spike/block3c2_verify): with pcDelay=4 the
  // smallest CONVERGING offset is 7 (L7, post_resync_deviations=0); offset 6 and
  // below ESCALATE (L6). Reducing pcDelay to {0,1,2} does NOT help (it trades
  // coherence) — offsets 2/3/4 escalate for every pcDelay tried. So the parallel
  // restore drops the minimum re-sync offset from 32 to 7, but the shipping
  // lockstepDelay=2 stays below Floor B (that needs a microarchitectural
  // pipeline-state restore — see Doc/research/parallel_gpr_restore.md §2,
  // Doc/worksummarys/2026-06-20_block3_parallel_gpr_restore.md). L6/L7 bracket
  // the floor; pcDelay=4 / mcycleDelay=3 are the coherent calibration from _slow.
  lazy val I_TMR_B3_L6: TopParams = I_TMR_B3.copy(lockstepDelay = 6, safetyResyncPcDelay = 4, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 3)
  lazy val I_TMR_B3_L7: TopParams = I_TMR_B3.copy(lockstepDelay = 7, safetyResyncPcDelay = 4, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 3)

  // ---- DIAGNOSTIC-ONLY (Floor-B root-cause, 2026-06-20) — NOT shipping ----
  // These vary BOTH coherence delays (the prior Floor-B sweep varied only
  // safetyResyncPcDelay, leaving safetyResyncMcycleDelay pinned at 3). The
  // measured landing model from the cycle trace is:
  //   fetch landing offset  = releaseAge + pcDelay
  //   mcycle landing offset = releaseAge + mcycleDelay + 1
  //   releaseAge            = max(Δ − pcDelay, 1)
  // For Δ=2 the jointly-coherent point is pcDelay=1, mcycleDelay=0 (both lanes
  // land at 2). These configs exist only to discriminate H1/H2/H3; revert.
  lazy val I_TMR_B3_d2pc1mc0: TopParams = I_TMR_B3.copy(safetyResyncPcDelay = 1, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 0)
  lazy val I_TMR_B3_d2pc0mc0: TopParams = I_TMR_B3.copy(safetyResyncPcDelay = 0, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 0)
  lazy val I_TMR_B3_d2pc1mc1: TopParams = I_TMR_B3.copy(safetyResyncPcDelay = 1, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 1)
  // Δ=12 pcDelay sweep (mcycleDelay = pcDelay-1 keeps the mcycle lane coherent),
  // ample release room (releaseAge = 12-pcDelay): isolates the COHERENCE depth
  // (min pcDelay for correct in-flight re-execution) from the offset/release clamp.
  lazy val I_TMR_B3_L12pc1mc0: TopParams = I_TMR_B3.copy(lockstepDelay = 12, safetyResyncPcDelay = 1, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 0)
  lazy val I_TMR_B3_L12pc2mc1: TopParams = I_TMR_B3.copy(lockstepDelay = 12, safetyResyncPcDelay = 2, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 1)
  lazy val I_TMR_B3_L12pc3mc2: TopParams = I_TMR_B3.copy(lockstepDelay = 12, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)
  lazy val I_TMR_B3_L12pc4mc3: TopParams = I_TMR_B3.copy(lockstepDelay = 12, safetyResyncPcDelay = 4, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 3)
  lazy val I_TMR_B3_L12pc5mc4: TopParams = I_TMR_B3.copy(lockstepDelay = 12, safetyResyncPcDelay = 5, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 4)
  // Low-Δ at the COHERENT pcDelay=3 (mcycleDelay=2): finds the absolute floor
  // (smallest Δ that converges under the best calibration). releaseAge = Δ-3.
  lazy val I_TMR_B3_L4pc3mc2: TopParams = I_TMR_B3.copy(lockstepDelay = 4, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)
  lazy val I_TMR_B3_L5pc3mc2: TopParams = I_TMR_B3.copy(lockstepDelay = 5, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)
  lazy val I_TMR_B3_L6pc3mc2: TopParams = I_TMR_B3.copy(lockstepDelay = 6, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)

  // FuSi block 3 phase 3c — in-flight-FDIV re-sync coherence (the two-arm
  // campaign of Doc/research/fdiv_resync_coherence.md §6). TMR + single-issue +
  // F (Q0-proven legal; F needs M). Built at the Floor-B minimum Δ=6
  // (pcDelay=3, mcycleDelay=2 — the proven-coherent calibration of
  // I_TMR_B3_L6pc3mc2), so the SAME config exercises the FDIV-coherence case
  // AND the Δ=6 phase-robustness sweep. fpDivStepsPerCycle=1 (26-cycle FDIV,
  // the conservative FuSi reference build → widest in-flight window).
  //   I_TMR_B3_F        : gate ON  (the shipping discipline / fix arm).
  //   I_TMR_B3_F_nogate : gate OFF (diagnostic control arm — exposes the
  //                       mid-FDIV in-flight-skip hazard; NOT a shipping path).
  // Both are NEW measurement-only configs; no anchor moves (bit-identity).
  lazy val I_TMR_B3_F: TopParams = I_TMR_B3.copy(
    lockstepDelay = 6, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0,
    safetyResyncMcycleDelay = 2, enableFExtension = true, enableMExtension = true)
  lazy val I_TMR_B3_F_nogate: TopParams = I_TMR_B3_F.copy(safetyResyncFpuGate = false)
  // Large-offset (Δ=41) F variant = the proven 3c-2 baseline calibration
  // (pcDelay=4, mcycleDelay=3) + F. Ample releaseAge (=37) so the settle window
  // can absorb a full 26-cycle FDIV stall in the deviant's re-execution path.
  // Used to classify the Δ=6 residual: gate@slow converging proves the FPU-idle
  // capture gate makes in-flight-FDIV re-sync work, and the Δ=6 escalation is
  // the (FDIV-enlarged) Floor-B offset floor, NOT a gate defect.
  lazy val I_TMR_B3_F_slow: TopParams = I_TMR_B3_slow.copy(enableFExtension = true, enableMExtension = true)
  lazy val I_TMR_B3_F_slow_nogate: TopParams = I_TMR_B3_F_slow.copy(safetyResyncFpuGate = false)
  // FuSi block 3 phase 3c Weg-1 — release-phase FPU-idle gate + FP-regfile
  // restore. I_TMR_B3_F (above) now carries BOTH Weg-1 mechanisms ON (the fix
  // arm, ARM 2). I_TMR_B3_F_w1off turns the two Weg-1 knobs OFF while keeping the
  // capture gate ON — the diagnostic control arm (ARM 1), which reproduces the
  // two-gap (release-phase + FP-restore) failure characterized in
  // Doc/worksummarys/2026-06-20_block3_fpu_quiesce_resync.md §3/§5.
  lazy val I_TMR_B3_F_w1off: TopParams =
    I_TMR_B3_F.copy(safetyResyncReleaseGate = false, safetyResyncFpRestore = false)
  // Δ=41 slow variant with Weg-1 ON (I_TMR_B3_F_slow already has it via the
  // default-ON knobs); explicit w1off slow control for the ample-offset arm.
  lazy val I_TMR_B3_F_slow_w1off: TopParams =
    I_TMR_B3_F_slow.copy(safetyResyncReleaseGate = false, safetyResyncFpRestore = false)

  // FuSi block 3 phase 3c — QuiesceRestore strategy (Option 3,
  // safetyResyncQuiesceAll). All-core halt → restore EVERY replica to the one
  // captured majority snapshot → staggered release. Measurement-only configs;
  // no anchor moves (safetyResyncQuiesceAll defaults false → ForwardRepair).
  //   I_TMR_B3_Q       : minimal-diff — the shipping I_TMR_B3 with ONLY the
  //                      strategy flag flipped (pcDelay=5, lockstepDelay=2). Proves
  //                      QuiesceRestore re-converges at the shipping offset where
  //                      ForwardRepair escalates (floor_b §5), purely by strategy.
  //   I_TMR_B3_Q_L{1,2,4,6}: M5 no-floor sweep at the COHERENT calibration
  //                      (pcDelay=3, mcycleDelay=2 — the floor_b coherent band),
  //                      lockstepDelay swept down. ForwardRepair has a measured
  //                      floor at Δ=6 (I_TMR_B3_L{4,5,6}pc3mc2: L4/L5 escalate, L6
  //                      converges); QuiesceRestore must converge at ALL of these,
  //                      down to Δ=1 — no Δ floor (M5).
  lazy val I_TMR_B3_Q: TopParams = I_TMR_B3.copy(safetyResyncQuiesceAll = true)
  lazy val I_TMR_B3_Q_L1: TopParams = I_TMR_B3.copy(safetyResyncQuiesceAll = true,
    lockstepDelay = 1, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)
  lazy val I_TMR_B3_Q_L2: TopParams = I_TMR_B3.copy(safetyResyncQuiesceAll = true,
    lockstepDelay = 2, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)
  lazy val I_TMR_B3_Q_L4: TopParams = I_TMR_B3.copy(safetyResyncQuiesceAll = true,
    lockstepDelay = 4, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)
  lazy val I_TMR_B3_Q_L6: TopParams = I_TMR_B3.copy(safetyResyncQuiesceAll = true,
    lockstepDelay = 6, safetyResyncPcDelay = 3, safetyResyncCsrDelay = 0, safetyResyncMcycleDelay = 2)
  // M4 in-flight-FDIV by-construction: F + QuiesceRestore. I_TMR_B3_F_Q carries
  // the gates ON (parity with the I_TMR_B3_F ForwardRepair fix arm);
  // I_TMR_B3_F_Q_reloff turns the RELEASE gate OFF — QuiesceRestore must still
  // re-converge on the in-flight-FDIV fault (the halt removes the release-side
  // hazard by construction), where ForwardRepair-reloff (I_TMR_B3_F_w1off) needs
  // the gate to dodge it.
  lazy val I_TMR_B3_F_Q: TopParams = I_TMR_B3_F.copy(safetyResyncQuiesceAll = true)
  lazy val I_TMR_B3_F_Q_reloff: TopParams = I_TMR_B3_F_Q.copy(safetyResyncReleaseGate = false)
  // Low-Δ F + QuiesceRestore: the FDIV case AND the no-floor at shipping Δ=2 in one.
  lazy val I_TMR_B3_F_Q_L2: TopParams = I_TMR_B3_F.copy(safetyResyncQuiesceAll = true, lockstepDelay = 2)

  // FuSi block 3 phase 3c — Option 1 (ForwardRepair in-flight pipeline-state copy,
  // safetyResyncInflight). Measurement-only configs; no anchor moves
  // (safetyResyncInflight defaults false → flush+refill ForwardRepair). The copy
  // lands at releaseAge = Δ (no pcDelay band, no releaseAge≥3 settle floor —
  // design doc Q4), so the campaign sweeps lockstepDelay DOWN from a large offset
  // (mechanism proof) to the shipping Δ=2 (the load-bearing convergence claim).
  //   I_TMR_B3_IF_L12 : Δ=12, large offset — proves the copy converges AT ALL
  //                     (Stage 1, isolates the latch round-trip from the floor).
  //   I_TMR_B3_IF_L6/_L4 : Δ-walk (Stage 2). flush+refill converges at 6,
  //                     escalates at 4 (floor_b §4) — Option 1 must converge at all.
  //   I_TMR_B3_IF     : Δ=2 (shipping offset, inherited) — the load-bearing claim.
  // releaseAdj=1 = the Stage-1-measured fixed capture/load-latency correction
  // (releaseAge = Δ − 1); Δ-independent, held fixed across the Stage-2 Δ sweep.
  lazy val I_TMR_B3_IF:     TopParams = I_TMR_B3.copy(safetyResyncInflight = true, safetyResyncInflightReleaseAdj = 1)
  // Regfile-scrub on the ForwardRepair strategy: a scrub-detected single-replica
  // regfile divergence is forward-repaired (fail-operational), not escalated —
  // the measurement vehicle distinguishing "scrub over-escalates" from "plain
  // I_TMR_B3 has no repair strategy so any trigger escalates".
  lazy val I_TMR_B3_IF_SCRUB: TopParams = I_TMR_B3_IF.copy(safetyRegfileScrub = true)
  // Self-check on the ForwardRepair strategy (the shippable-shaped scrub config).
  lazy val I_TMR_B3_IF_SCRUB_SC: TopParams = I_TMR_B3_IF_SCRUB.copy(regfileScrubSelfCheck = true)
  // Regfile-SECDED on the ForwardRepair strategy — the IF arm of the 2x2 ECC-
  // vs-scrub comparison matrix (see I_TMR_B3_ECC above): ECC corrects locally
  // (no trigger at all for single-bit), so the repair-strategy axis isolates
  // what the residual (uncorrectable / logical-write) classes cost per strategy.
  lazy val I_TMR_B3_IF_ECC: TopParams = I_TMR_B3_IF.copy(safetyRegfileEcc = true)
  lazy val I_TMR_B3_IF_ECC_SCRUB: TopParams = I_TMR_B3_IF.copy(safetyRegfileEcc = true, safetyRegfileScrub = true)
  lazy val I_TMR_B3_IF_L12: TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 12, safetyResyncInflightReleaseAdj = 1)
  // Stage-1 release-latency calibration sweep at the large offset Δ=12 (adj 1/2/3;
  // 1 converges, 2/3 over-correct → escalate — pins the constant at exactly 1).
  lazy val I_TMR_B3_IF_L12a1: TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 12, safetyResyncInflightReleaseAdj = 1)
  lazy val I_TMR_B3_IF_L12a2: TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 12, safetyResyncInflightReleaseAdj = 2)
  lazy val I_TMR_B3_IF_L12a3: TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 12, safetyResyncInflightReleaseAdj = 3)
  lazy val I_TMR_B3_IF_L6:  TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 6, safetyResyncInflightReleaseAdj = 1)
  lazy val I_TMR_B3_IF_L4:  TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 4, safetyResyncInflightReleaseAdj = 1)
  // Δ=4 adj-sweep: discriminate loop-aliasing (no adj converges → lag==hot-loop
  // period) from a release-mis-calibration (some adj converges).
  lazy val I_TMR_B3_IF_L4a0: TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 4, safetyResyncInflightReleaseAdj = 0)
  lazy val I_TMR_B3_IF_L4a2: TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 4, safetyResyncInflightReleaseAdj = 2)
  lazy val I_TMR_B3_IF_L4a3: TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 4, safetyResyncInflightReleaseAdj = 3)
  // Δ=5 (lag 5, not the 4-period loop) — coherence check that an odd small Δ
  // between the converging 2 and 6 also converges (isolates the Δ=4 anomaly).
  lazy val I_TMR_B3_IF_L5:  TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 5, safetyResyncInflightReleaseAdj = 1)
  lazy val I_TMR_B3_IF_L3:  TopParams = I_TMR_B3.copy(safetyResyncInflight = true, lockstepDelay = 3, safetyResyncInflightReleaseAdj = 1)
  // Option 1 + F: in-flight FDIV via the B-drain (the existing FpuGate, ON, holds
  // the cut armed until the source divider is idle; design doc Q3.4). ReleaseGate
  // OFF — the copy needs no release-phase FPU gating (it reproduces the source's
  // divider timing forward), so release is the plain rsAge===releaseAge. Δ=6 and
  // the shipping Δ=2 (Stage 3).
  lazy val I_TMR_B3_IF_F:    TopParams = I_TMR_B3_F.copy(safetyResyncInflight = true, safetyResyncReleaseGate = false, safetyResyncInflightReleaseAdj = 1)
  lazy val I_TMR_B3_IF_F_L2: TopParams = I_TMR_B3_F.copy(safetyResyncInflight = true, safetyResyncReleaseGate = false, lockstepDelay = 2, safetyResyncInflightReleaseAdj = 1)

  // FuSi block 3 phase 3c — MMIO egress output-voting (STAGED de-risking step,
  // Doc/research/mmio_lag_commit_output_voting_design.md §8). I_TMR_B3 with the
  // terminal-peripheral egress gate ON (safetyMmioGate). NOT an anchor — its
  // netlist DIFFERS from I_TMR_B3 by construction; every OTHER config (None,
  // DCLS, I_TMR_B2, base I_TMR_B3, the Q/IF/F variants) keeps safetyMmioGate=false
  // and MUST stay byte-identical. Exercises MASK (fail-operational) on the
  // terminal peripherals SEVENSEG / GPO / SIM_END: a single-replica fault on the
  // lead's egress store is outvoted, so the majority value reaches the pin.
  lazy val I_TMR_B3_MMIO: TopParams = I_TMR_B3.copy(safetyMmioGateSet = MmioGateTarget.terminal)

  // FuSi block 3 phase 3c — FIFO-enqueue deferred-commit PROTOTYPE config. Extends
  // I_TMR_B3_MMIO (terminal gate) to the UART THR FIFO enqueue (safetyMmioGateFifo).
  // NOT an anchor; its netlist DIFFERS from I_TMR_B3_MMIO by the THR fold + deferred-
  // commit driver only. Every anchor + base I_TMR_B3_MMIO keep safetyMmioGateFifo=false
  // and MUST stay byte-identical. Investment-validation vehicle: measures whether
  // deferred-commit enqueue works (MASK + no double-enqueue), its ΔFF vs I_TMR_B3_MMIO,
  // and FIFO-semantics preservation on one peripheral.
  // == terminal subset + UART THR (MmioGateTarget.all): extends I_TMR_B3_MMIO by the
  // THR fold + deferred-commit driver only.
  lazy val I_TMR_B3_MMIO_FIFO: TopParams = I_TMR_B3_MMIO.copy(safetyMmioGateSet = MmioGateTarget.all)

  // FuSi block 3 phase 3c — SPI_DATA / I2C_CMD FIFO-enqueue deferred-commit configs
  // (the next gated peripherals after UART THR, Doc/research/mmio_readable_peripheral_
  // extension_design.md §3.3 / handover §5 item 3). Each extends the terminal gate
  // (so the voted-slice infra is present, as in I_TMR_B3_MMIO) by ONE bus FIFO target,
  // with the corresponding bus enabled. NOT anchors — new test vehicles. The _OFF
  // variants are the ΔFF-isolation BASE: same withSPI/withI2C + terminal gate, but the
  // bus target NOT gated, so (gated − OFF) measures EXACTLY the bus enqueue gate's ΔFF
  // (both already carry the voted-slice infrastructure, exactly as I_TMR_B3_MMIO_FIFO
  // is measured against I_TMR_B3_MMIO). Both anchors + every pre-existing config keep
  // SpiData/I2cCmd OUT of safetyMmioGateSet and MUST stay byte-identical.
  lazy val I_TMR_B3_MMIO_SPI_OFF: TopParams =
    I_TMR_B3.copy(withSPI = true, safetyMmioGateSet = MmioGateTarget.terminal)
  lazy val I_TMR_B3_MMIO_SPI: TopParams =
    I_TMR_B3.copy(withSPI = true, safetyMmioGateSet = MmioGateTarget.terminal + MmioGateTarget.SpiData)
  lazy val I_TMR_B3_MMIO_I2C_OFF: TopParams =
    I_TMR_B3.copy(withI2C = true, safetyMmioGateSet = MmioGateTarget.terminal)
  lazy val I_TMR_B3_MMIO_I2C: TopParams =
    I_TMR_B3.copy(withI2C = true, safetyMmioGateSet = MmioGateTarget.terminal + MmioGateTarget.I2cCmd)

  // FuSi O2 — pure-register-sink gate configs (PLIC config port + ACLINT MSIP;
  // Doc/research/fusi_next_steps_scoping.md §3 O2, unblocked by the voter V-1/V-2
  // validation). NOT anchors — test vehicles. PLIC + ACLINT are ALWAYS elaborated,
  // so no withXxx flag is involved and the ΔFF-isolation BASE is I_TMR_B3_MMIO
  // itself (terminal set, voted-slice infra present): (gated − I_TMR_B3_MMIO)
  // measures exactly the sink gate's ΔFF (expected 0 — combinational re-route of
  // an existing write port / register, the terminal-analogue [to be MEASURED, not
  // assumed]). One config per target so per-target independence stays provable.
  // Every anchor + pre-existing config keeps PlicCfg/AclintMsip OUT of
  // safetyMmioGateSet and MUST stay byte-identical.
  lazy val I_TMR_B3_MMIO_PLIC: TopParams =
    I_TMR_B3.copy(safetyMmioGateSet = MmioGateTarget.terminal + MmioGateTarget.PlicCfg)
  lazy val I_TMR_B3_MMIO_MSIP: TopParams =
    I_TMR_B3.copy(safetyMmioGateSet = MmioGateTarget.terminal + MmioGateTarget.AclintMsip)

  // FuSi O3 — UART config-register gate configs (16550 monolithic write port;
  // Doc/research/fusi_next_steps_scoping.md §3 row O3, staged per step 9a).
  // NOT anchors — test vehicles. UART always elaborates, so like O2 no withXxx
  // flag is involved.
  //   I_TMR_B3_MMIO_SCR     : staged fold probe — terminal set + UartScr ONLY
  //     (offset 7, dlab-free). ΔFF base = I_TMR_B3_MMIO (terminal set, same
  //     voted-slice infra): (SCR − MMIO) measures exactly the SCR re-route.
  //     Also proves per-target independence: SCR gated WITHOUT UartThr.
  //   I_TMR_B3_MMIO_UARTCFG : the full O3 step — terminal + UartThr + UartScr +
  //     UartCfg = EVERY write-reachable UART offset rides the voted deferred
  //     timeline (no live lead write arm remains; DLAB decode self-consistent;
  //     port contention structurally eliminated). ΔFF base = I_TMR_B3_MMIO_FIFO
  //     (terminal + UartThr): (UARTCFG − FIFO) measures exactly the SCR+config
  //     re-route on top of the proven THR fold.
  // Every anchor + pre-existing config keeps UartScr/UartCfg OUT of
  // safetyMmioGateSet and MUST stay byte-identical.
  lazy val I_TMR_B3_MMIO_SCR: TopParams =
    I_TMR_B3.copy(safetyMmioGateSet = MmioGateTarget.terminal + MmioGateTarget.UartScr)
  lazy val I_TMR_B3_MMIO_UARTCFG: TopParams =
    I_TMR_B3.copy(safetyMmioGateSet = MmioGateTarget.all +
      MmioGateTarget.UartScr + MmioGateTarget.UartCfg)

  // FuSi O5 — DCLS BLOCK-mode MMIO gate config (the DCLS arm of the egress commit
  // gate; scoping row O5). NOT an anchor — test vehicle. I_DCLS_B3 with the
  // terminal-register subset gated: the commit value is the maxLag-delayed primary
  // slice legsInj(0) (the alignment delay line that already exists for xorAB —
  // the DCLS analogue of the TMR voted-reuse), committed only on a clean
  // same-cycle comparison (BLOCK, fail-safe: any divergence drops the commit;
  // DCLS cannot attribute, so a shadow-side fault also drops — the availability
  // cost the DMEM store gate already accepts). ΔFF-isolation base = I_DCLS_B3
  // (expected 0: value source and test-window shifts pre-exist). Every anchor +
  // pre-existing config keeps the set EMPTY and MUST stay byte-identical.
  lazy val I_DCLS_B3_MMIO: TopParams =
    I_DCLS_B3.copy(safetyMmioGateSet = MmioGateTarget.terminal)
  // Recovery-interplay measurement variant: checkpoint period short enough that
  // ckptValid holds when the directed fault lands (shipping 65536 > the whole
  // Gate-B run, so the sticky latches with NO rollback and the blocked value is
  // never replayed — the pure fail-safe posture). With 256 the B3 rollback fires
  // on the block-latched sticky and the REPLAY re-executes the dropped store:
  // BLOCK (prevention) + rollback (recovery) compose. Ungated control =
  // I_DCLS_B3_fast (same period).
  lazy val I_DCLS_B3_MMIO_fast: TopParams =
    I_DCLS_B3_MMIO.copy(safetyCkptPeriod = 256)
  // FuSi DCLS egress re-check, build step 1 — egress-branch FI campaign config
  // (safetyEgressFi force planes elaborated;
  // Doc/research/dcls_egress_selfcheck_sizing.md §4.1). NOT an anchor —
  // measurement-only test vehicle, the I_TMR_B3_VFI precedent;
  // ΔFF-isolation base = I_DCLS_B3_MMIO (predicted +140: the 2x69
  // egress-branch plane + the 2x1 verdict plane, design §5). Every anchor +
  // pre-existing config keeps safetyEgressFi=false and MUST stay byte-identical.
  lazy val I_DCLS_B3_MMIO_EFI: TopParams =
    I_DCLS_B3_MMIO.copy(safetyEgressFi = true)
  // FuSi DCLS egress re-check, build steps 3+4 — hardening configs, one flag
  // per step so Gate D isolates each item's ΔFF (design §4.1/§5, the
  // I_TMR_B3_MMIO_V2NB/_V2 precedent). NOT anchors — test vehicles.
  //   I_DCLS_B3_MMIO_EC  : + check, NO block (vs I_DCLS_B3_MMIO → ΔFF(check),
  //                        predicted +1: the egressCheckSticky — the leg-1
  //                        re-extraction is bit-selects of the existing
  //                        depth-0 leg, zero FFs)
  //   I_DCLS_B3_MMIO_ECB : + check + block   (vs _EC → ΔFF(block), predicted
  //                        +0: one AND term into gStore)
  lazy val I_DCLS_B3_MMIO_EC: TopParams =
    I_DCLS_B3_MMIO.copy(safetyEgressCheck = true)
  lazy val I_DCLS_B3_MMIO_ECB: TopParams =
    I_DCLS_B3_MMIO_EC.copy(safetyEgressBlock = true)
  // Step-5 regression vehicle: planes + check + block TOGETHER — re-running
  // the step-2 defeat selections with the hardening live needs both at once
  // (the I_TMR_B3_MMIO_VFI_V2 precedent). NOT an anchor — measurement-only
  // test vehicle; ΔFF-isolation base = I_DCLS_B3_MMIO_EFI.
  lazy val I_DCLS_B3_MMIO_EFI_ECB: TopParams =
    I_DCLS_B3_MMIO_EFI.copy(safetyEgressCheck = true, safetyEgressBlock = true)
  // Rollback-window false-positive vehicle (design §7 condition 4): ckptPeriod
  // 256 so a directed B3 rollback lands inside a short sim (the
  // I_DCLS_B3_MMIO_fast precedent) — the rbPhase 1-2 staggered-restore
  // misalignment must latch NOTHING on the egress sticky (rbSuppress
  // qualification). NOT an anchor — test vehicle; ΔFF-isolation base =
  // I_DCLS_B3_MMIO_ECB.
  lazy val I_DCLS_B3_MMIO_ECB_fast: TopParams =
    I_DCLS_B3_MMIO_ECB.copy(safetyCkptPeriod = 256)
  // FuSi O5 residual #7 — SAFETY_MG drop-counter vehicles. NOT anchors — test
  // vehicles.
  //   I_DCLS_B3_MMIO_MG     : + counter alone; ΔFF-isolation base =
  //                           I_DCLS_B3_MMIO (predicted +17: mgDropCnt 16 +
  //                           mgDropSticky 1 — the O5 §4.7 estimate).
  //   I_DCLS_B3_MMIO_EFI_MG : counter + the safetyEgressFi planes, so Gate B
  //                           can force the verdict branch stuck-1 (the
  //                           MEASURED silent-DoS face, FINDINGS §2.2/§8.0)
  //                           and watch SAFETY_MG climb while both stickies
  //                           stay clear; ΔFF-isolation base =
  //                           I_DCLS_B3_MMIO_EFI.
  lazy val I_DCLS_B3_MMIO_MG: TopParams =
    I_DCLS_B3_MMIO.copy(safetyMmioDropCounter = true)
  lazy val I_DCLS_B3_MMIO_EFI_MG: TopParams =
    I_DCLS_B3_MMIO_EFI.copy(safetyMmioDropCounter = true)

  // FuSi O4 — forwarded-status-view configs (Doc/research/fusi_next_steps_scoping.md
  // §3 row O4; the THRE-stale defect closed per device). NOT anchors — test
  // vehicles. Each extends the matching gated config by EXACTLY the view of its
  // one FIFO target, so (STAT − base) measures the view's ΔFF per device (Gate D,
  // the O4 deliverable — first read-path logic of the gate family):
  //   I_TMR_B3_MMIO_STAT     vs I_TMR_B3_MMIO_FIFO : UART THRE/TEMT + THRE-irq view
  //   I_TMR_B3_MMIO_STAT_SPI vs I_TMR_B3_MMIO_SPI  : SPI tx_ready/tx_empty view
  //   I_TMR_B3_MMIO_STAT_I2C vs I_TMR_B3_MMIO_I2C  : I2C tx_ready/tx_empty view
  // Every anchor + pre-existing config keeps safetyMmioFwdStatusSet EMPTY and
  // MUST stay byte-identical.
  lazy val I_TMR_B3_MMIO_STAT: TopParams =
    I_TMR_B3_MMIO_FIFO.copy(safetyMmioFwdStatusSet = Set(MmioGateTarget.UartThr))
  lazy val I_TMR_B3_MMIO_STAT_SPI: TopParams =
    I_TMR_B3_MMIO_SPI.copy(safetyMmioFwdStatusSet = Set(MmioGateTarget.SpiData))
  lazy val I_TMR_B3_MMIO_STAT_I2C: TopParams =
    I_TMR_B3_MMIO_I2C.copy(safetyMmioFwdStatusSet = Set(MmioGateTarget.I2cCmd))

  // FuSi voter V-1 — voter/egress-mux FI campaign configs (safetyVoterFi force
  // planes elaborated). NOT anchors — measurement-only test vehicles, exactly
  // the `_MMIO_*`/`_OFF` precedent. Every anchor + pre-existing config keeps
  // safetyVoterFi=false and MUST stay byte-identical.
  //   I_TMR_B3_VFI      : the shipping-strategy resync config + force planes —
  //                       the campaign's primary vehicle (voter trunk, deviant
  //                       classify, store-gate key, walk interaction).
  //   I_TMR_B3_MMIO_VFI : terminal MMIO egress gate + force planes — measures
  //                       the 3c-5 egress-mux consumers (vEn/vAct/vDat slices,
  //                       terminal MASK muxes) under a forced voter.
  lazy val I_TMR_B3_VFI: TopParams = I_TMR_B3.copy(safetyVoterFi = true)
  lazy val I_TMR_B3_MMIO_VFI: TopParams = I_TMR_B3_MMIO.copy(safetyVoterFi = true)

  // FuSi voter V-2 — voter self-check hardening configs (sizing doc
  // Doc/research/voter_selfcheck_sizing.md; V-1 taxonomy in
  // spike/voter_fi_verify/FINDINGS.md). NOT anchors. Two families:
  //
  // ΔFF-measurement chain (no force planes — the Gate-D reg-decl diff bases,
  // each item measured against the config without it, the _OFF precedent):
  //   I_TMR_B3_V2A       : + V-2a only            (vs I_TMR_B3      → ΔFF(a), expect 0)
  //   I_TMR_B3_V2AB      : + V-2a + V-2b          (vs I_TMR_B3_V2A  → ΔFF(b))
  //   I_TMR_B3_MMIO_V2AB : MMIO gate + a + b      (vs I_TMR_B3_MMIO → cross-check a+b)
  //   I_TMR_B3_MMIO_V2NB : + V-2c check, NO block (vs _MMIO_V2AB    → ΔFF(c))
  //   I_TMR_B3_MMIO_V2   : + V-2c check + block   (vs _MMIO_V2NB    → ΔFF(block), expect 0)
  //
  // Campaign vehicles (force planes + self-check — the Gate-B regression
  // needs BOTH at once; the V-1 VFI configs are not anchors and get V-2
  // siblings instead of moving):
  //   I_TMR_B3_VFI_V2A      : planes + V-2a — the isolated A11/walk-baseline
  //                           proof (walk target still 2×621)
  //   I_TMR_B3_VFI_V2       : planes + V-2a + V-2b (walk target 3×621)
  //   I_TMR_B3_MMIO_VFI_V2  : planes + MMIO gate + all three + block
  lazy val I_TMR_B3_V2A:       TopParams = I_TMR_B3.copy(safetyWalkRsGate = true)
  lazy val I_TMR_B3_V2AB:      TopParams = I_TMR_B3_V2A.copy(safetyWalkExt = true)
  lazy val I_TMR_B3_MMIO_V2AB: TopParams = I_TMR_B3_MMIO.copy(safetyWalkRsGate = true, safetyWalkExt = true)
  lazy val I_TMR_B3_MMIO_V2NB: TopParams = I_TMR_B3_MMIO_V2AB.copy(safetyEgressCheck = true)
  lazy val I_TMR_B3_MMIO_V2:   TopParams = I_TMR_B3_MMIO_V2NB.copy(safetyEgressBlock = true)
  lazy val I_TMR_B3_VFI_V2A:   TopParams = I_TMR_B3_VFI.copy(safetyWalkRsGate = true)
  lazy val I_TMR_B3_VFI_V2:    TopParams = I_TMR_B3_VFI_V2A.copy(safetyWalkExt = true)
  lazy val I_TMR_B3_MMIO_VFI_V2: TopParams = I_TMR_B3_MMIO_VFI.copy(
    safetyWalkRsGate = true, safetyWalkExt = true,
    safetyEgressCheck = true, safetyEgressBlock = true)

  /** Lookup map for the parametrized TopLeve
   * l main and the sweep harness.
    * The 16 legal configurations of the DSD-2026 sweep matrix, plus the
    * FuSi safety configurations (suffixes _DCLS / _TMR). */
  // lazy: this Map literal + the ~70 config vals above had pushed the object's
  // static initializer (<clinit>) to the JVM 64 KiB method-size limit; deferring
  // the Map construction out of <clinit> keeps it under. Pure init-timing change
  // — no elaboration effect, every netlist byte-identical.
  lazy val all: Map[String, TopParams] = Map(
    "I"        -> I,
    "IM"       -> IM,
    "IB"       -> IB,
    "IMB"      -> IMB,
    "I_PL"     -> I_PL,
    "IMB_PL"   -> IMB_PL,
    "IM_TESSERA"      -> IM_TESSERA,
    "IM_TESSERA_ABFT" -> IM_TESSERA_ABFT,
    "IM_TESSERA_8X8"  -> IM_TESSERA_8X8,
    "IMC"      -> IMC,
    "IMCB"     -> IMCB,
    "IMF"      -> IMF,
    "IMF_d2"   -> IMF_d2,
    "IMFC"     -> IMFC,
    "IMFB"     -> IMFB,
    "IMFCB"    -> IMFCB,
    "DualI"    -> DualI,
    "DualIM"   -> DualIM,
    "DualIB"   -> DualIB,
    "DualIMB"  -> DualIMB,
    "DualIMF"  -> DualIMF,
    "DualIMFB" -> DualIMFB,
    "DualIMFB_r2_d2" -> DualIMFB_r2_d2,
    "DualIMB_PL" -> DualIMB_PL,
    "I_DCLS"       -> I_DCLS,
    "I_TMR"        -> I_TMR,
    "DualIMB_DCLS" -> DualIMB_DCLS,
    "I_DCLS_B2"    -> I_DCLS_B2,
    "I_TMR_B2"     -> I_TMR_B2,
    "I_DCLS_PL"    -> I_DCLS_PL,
    "I_TMR_PL"     -> I_TMR_PL,
    "I_DCLS_B3"    -> I_DCLS_B3,
    "I_DCLS_B3_fast" -> I_DCLS_B3_fast,
    "I_TMR_B3"     -> I_TMR_B3,
    "I_TMR_B3_SCRUB" -> I_TMR_B3_SCRUB,
    "I_TMR_B3_SCRUB_SC" -> I_TMR_B3_SCRUB_SC,
    "I_TMR_B3_SCRUB_SC_DEFEAT" -> I_TMR_B3_SCRUB_SC_DEFEAT,
    "I_TMR_B3_IF_SCRUB" -> I_TMR_B3_IF_SCRUB,
    "I_TMR_B3_IF_SCRUB_SC" -> I_TMR_B3_IF_SCRUB_SC,
    "I_TMR_B3_ECC"  -> I_TMR_B3_ECC,
    "I_TMR_B3_ECC_SCRUB" -> I_TMR_B3_ECC_SCRUB,
    "I_TMR_B3_IF_ECC" -> I_TMR_B3_IF_ECC,
    "I_TMR_B3_IF_ECC_SCRUB" -> I_TMR_B3_IF_ECC_SCRUB,
    "I_TMR_B3_slow" -> I_TMR_B3_slow,
    "I_TMR_B3_L6"  -> I_TMR_B3_L6,
    "I_TMR_B3_L7"  -> I_TMR_B3_L7,
    "I_TMR_B3_d2pc1mc0" -> I_TMR_B3_d2pc1mc0,
    "I_TMR_B3_d2pc0mc0" -> I_TMR_B3_d2pc0mc0,
    "I_TMR_B3_d2pc1mc1" -> I_TMR_B3_d2pc1mc1,
    "I_TMR_B3_L12pc1mc0" -> I_TMR_B3_L12pc1mc0,
    "I_TMR_B3_L12pc2mc1" -> I_TMR_B3_L12pc2mc1,
    "I_TMR_B3_L12pc3mc2" -> I_TMR_B3_L12pc3mc2,
    "I_TMR_B3_L12pc4mc3" -> I_TMR_B3_L12pc4mc3,
    "I_TMR_B3_L12pc5mc4" -> I_TMR_B3_L12pc5mc4,
    "I_TMR_B3_L4pc3mc2" -> I_TMR_B3_L4pc3mc2,
    "I_TMR_B3_L5pc3mc2" -> I_TMR_B3_L5pc3mc2,
    "I_TMR_B3_L6pc3mc2" -> I_TMR_B3_L6pc3mc2,
    "I_TMR_B3_F"        -> I_TMR_B3_F,
    "I_TMR_B3_F_nogate" -> I_TMR_B3_F_nogate,
    "I_TMR_B3_F_slow"   -> I_TMR_B3_F_slow,
    "I_TMR_B3_F_slow_nogate" -> I_TMR_B3_F_slow_nogate,
    "I_TMR_B3_F_w1off"  -> I_TMR_B3_F_w1off,
    "I_TMR_B3_F_slow_w1off" -> I_TMR_B3_F_slow_w1off,
    "I_TMR_B3_Q"        -> I_TMR_B3_Q,
    "I_TMR_B3_Q_L1"     -> I_TMR_B3_Q_L1,
    "I_TMR_B3_Q_L2"     -> I_TMR_B3_Q_L2,
    "I_TMR_B3_Q_L4"     -> I_TMR_B3_Q_L4,
    "I_TMR_B3_Q_L6"     -> I_TMR_B3_Q_L6,
    "I_TMR_B3_F_Q"      -> I_TMR_B3_F_Q,
    "I_TMR_B3_F_Q_reloff" -> I_TMR_B3_F_Q_reloff,
    "I_TMR_B3_F_Q_L2"   -> I_TMR_B3_F_Q_L2,
    "I_TMR_B3_IF"       -> I_TMR_B3_IF,
    "I_TMR_B3_IF_L12"   -> I_TMR_B3_IF_L12,
    "I_TMR_B3_IF_L12a1" -> I_TMR_B3_IF_L12a1,
    "I_TMR_B3_IF_L12a2" -> I_TMR_B3_IF_L12a2,
    "I_TMR_B3_IF_L12a3" -> I_TMR_B3_IF_L12a3,
    "I_TMR_B3_IF_L6"    -> I_TMR_B3_IF_L6,
    "I_TMR_B3_IF_L5"    -> I_TMR_B3_IF_L5,
    "I_TMR_B3_IF_L4"    -> I_TMR_B3_IF_L4,
    "I_TMR_B3_IF_L4a0"  -> I_TMR_B3_IF_L4a0,
    "I_TMR_B3_IF_L4a2"  -> I_TMR_B3_IF_L4a2,
    "I_TMR_B3_IF_L4a3"  -> I_TMR_B3_IF_L4a3,
    "I_TMR_B3_IF_L3"    -> I_TMR_B3_IF_L3,
    "I_TMR_B3_IF_F"     -> I_TMR_B3_IF_F,
    "I_TMR_B3_IF_F_L2"  -> I_TMR_B3_IF_F_L2,
    "I_TMR_B3_MMIO"     -> I_TMR_B3_MMIO,
    "I_DCLS_B3_MMIO"    -> I_DCLS_B3_MMIO,
    "I_DCLS_B3_MMIO_fast" -> I_DCLS_B3_MMIO_fast,
    "I_DCLS_B3_MMIO_EFI" -> I_DCLS_B3_MMIO_EFI,
    "I_DCLS_B3_MMIO_EC"  -> I_DCLS_B3_MMIO_EC,
    "I_DCLS_B3_MMIO_ECB" -> I_DCLS_B3_MMIO_ECB,
    "I_DCLS_B3_MMIO_EFI_ECB" -> I_DCLS_B3_MMIO_EFI_ECB,
    "I_DCLS_B3_MMIO_ECB_fast" -> I_DCLS_B3_MMIO_ECB_fast,
    "I_DCLS_B3_MMIO_MG" -> I_DCLS_B3_MMIO_MG,
    "I_DCLS_B3_MMIO_EFI_MG" -> I_DCLS_B3_MMIO_EFI_MG,
    "I_TMR_B3_MMIO_FIFO" -> I_TMR_B3_MMIO_FIFO,
    "I_TMR_B3_MMIO_SPI_OFF" -> I_TMR_B3_MMIO_SPI_OFF,
    "I_TMR_B3_MMIO_SPI" -> I_TMR_B3_MMIO_SPI,
    "I_TMR_B3_MMIO_I2C_OFF" -> I_TMR_B3_MMIO_I2C_OFF,
    "I_TMR_B3_MMIO_I2C" -> I_TMR_B3_MMIO_I2C,
    "I_TMR_B3_MMIO_PLIC" -> I_TMR_B3_MMIO_PLIC,
    "I_TMR_B3_MMIO_MSIP" -> I_TMR_B3_MMIO_MSIP,
    "I_TMR_B3_MMIO_SCR" -> I_TMR_B3_MMIO_SCR,
    "I_TMR_B3_MMIO_UARTCFG" -> I_TMR_B3_MMIO_UARTCFG,
    "I_TMR_B3_MMIO_STAT" -> I_TMR_B3_MMIO_STAT,
    "I_TMR_B3_MMIO_STAT_SPI" -> I_TMR_B3_MMIO_STAT_SPI,
    "I_TMR_B3_MMIO_STAT_I2C" -> I_TMR_B3_MMIO_STAT_I2C,
    "I_TMR_B3_VFI"      -> I_TMR_B3_VFI,
    "I_TMR_B3_MMIO_VFI" -> I_TMR_B3_MMIO_VFI,
    "I_TMR_B3_V2A"        -> I_TMR_B3_V2A,
    "I_TMR_B3_V2AB"       -> I_TMR_B3_V2AB,
    "I_TMR_B3_MMIO_V2AB"  -> I_TMR_B3_MMIO_V2AB,
    "I_TMR_B3_MMIO_V2NB"  -> I_TMR_B3_MMIO_V2NB,
    "I_TMR_B3_MMIO_V2"    -> I_TMR_B3_MMIO_V2,
    "I_TMR_B3_VFI_V2A"    -> I_TMR_B3_VFI_V2A,
    "I_TMR_B3_VFI_V2"     -> I_TMR_B3_VFI_V2,
    "I_TMR_B3_MMIO_VFI_V2" -> I_TMR_B3_MMIO_VFI_V2,
    // Wait-state measurement points — see bootRomRegisteredData. DualIMB
    // carries the cleanest signal (10/10 of its top-10 setup paths are the
    // BootROM fetch loop); on IMB a second family (ALU -> MMIO decode ->
    // imemWrPtr) leads instead and caps the gain at ~0.27 ns, which is why the
    // ROM work is judged on DualIMB and not on IMB.
    "DualIMB_BOOTREG" -> DualIMB.copy(bootRomRegisteredData = true),
    "IMB_BOOTREG"     -> IMB.copy(bootRomRegisteredData = true),
    // Stall-edge fetch address from registers — see frontendStallAddrFromReg.
    // Wait-state-free variants first: these ISOLATE the change (one RTL
    // variable against the stock IMB / DualIMB control) and they are the ones
    // the riscv-tests ISA suite can actually run — MEASURED 2026-07-22: the
    // _BOOTREG configs time out on every ISA test with the flag OFF too, i.e.
    // the wait state is not exercisable by scripts/riscv-tests' testbench.
    "IMB_STALLREG"     -> IMB.copy(frontendStallAddrFromReg = true),
    "DualIMB_STALLREG" -> DualIMB.copy(frontendStallAddrFromReg = true),
    // Stacked ON TOP of the wait state, because the ROM split has already
    // landed: the family this removes (if_pc_minus4 borrow chain) is the one
    // that replaced the LUT tree as DualIMB's limiter, so it is only visible
    // in a netlist that already carries bootRomRegisteredData.
    "DualIMB_BOOTREG_STALLREG" ->
      DualIMB.copy(bootRomRegisteredData = true, frontendStallAddrFromReg = true),
    "IMB_BOOTREG_STALLREG"     ->
      IMB.copy(bootRomRegisteredData = true, frontendStallAddrFromReg = true),
    // DMEM effective address from the dedicated adder + MMIO write decode off
    // the pre-mux copy — see dmemAddrFromAdder. Isolated variants first (one
    // RTL variable against stock IMB / DualIMB, and the only ones the riscv-tests
    // ISA suite can run: the _BOOTREG configs time out on it with every flag
    // OFF too).
    "IMB_DADDR"     -> IMB.copy(dmemAddrFromAdder = true),
    "DualIMB_DADDR" -> DualIMB.copy(dmemAddrFromAdder = true),
    // Stacked on the wait state AND the stall-edge fix, because this family is
    // the CAP on that one: DualIMB's B1 (+0.4888) is where the frontend fix
    // stops paying, and B1 is exactly the trunk this removes 1.0 ns from. The
    // full stack is what the P&R measurement needs.
    "DualIMB_BOOTREG_STALLREG_DADDR" -> DualIMB.copy(
      bootRomRegisteredData = true, frontendStallAddrFromReg = true, dmemAddrFromAdder = true),
    "IMB_BOOTREG_STALLREG_DADDR"     -> IMB.copy(
      bootRomRegisteredData = true, frontendStallAddrFromReg = true, dmemAddrFromAdder = true),
    // MUL partial-product split across the HWMultiplier s1/s2 flops — see
    // mduSplitPartials. Isolated variants first (one RTL variable against stock
    // IMB / DualIMB, and the only ones the riscv-tests ISA suite can run — it is
    // the rv32um-p-mul* tests that actually exercise this).
    "IMB_MDUSPLIT"     -> IMB.copy(mduSplitPartials = true),
    "DualIMB_MDUSPLIT" -> DualIMB.copy(mduSplitPartials = true),
    // Stacked on the full frontend + DMEM stack, because this family is the CAP
    // on dmemAddrFromAdder for IMB: it is what holds IMB's realisable gain from
    // that fix down to 0.085 ns. The full stack is what the P&R measurement needs.
    "DualIMB_BOOTREG_STALLREG_DADDR_MDUSPLIT" -> DualIMB.copy(
      bootRomRegisteredData = true, frontendStallAddrFromReg = true,
      dmemAddrFromAdder = true, mduSplitPartials = true),
    "IMB_BOOTREG_STALLREG_DADDR_MDUSPLIT"     -> IMB.copy(
      bootRomRegisteredData = true, frontendStallAddrFromReg = true,
      dmemAddrFromAdder = true, mduSplitPartials = true),
    // Clean IMB wall-clearing stack — the two VERIFIED flags only
    // (dmemAddrFromAdder survived four adversarial passes; mduSplitPartials is
    // arithmetically confirmed over 613k vectors), deliberately WITHOUT the
    // refuted frontendStallAddrFromReg. This is the pair that clears IMB's top
    // two setup families (family 1 ex_reg_op2 -> imemWrPtr, then family 2 the
    // 33x33 MDU array), which a single flag cannot: family 2 sits 0.085 ns
    // behind family 1, well inside the flow scatter, so only the STACK is
    // measurable through P&R.
    //  - IMB_DADDR_MDUSPLIT boots, so the riscv-tests ISA suite can prove the
    //    two flags COMPOSE (rv32um-p-mul* exercise the split, LW/SW the adder
    //    address). It is the functional witness for the _BOOTREG stack below.
    //  - IMB_BOOTREG_DADDR_MDUSPLIT carries the wait state, so its critical-path
    //    geometry matches the measured WAITEN baseline (Doc/worksummarys/
    //    2026-07-22_critical_path_rtl_optimisation.md §1.2). It is the P&R
    //    target; it cannot boot the ISA-suite testbench (wait state), so its
    //    functional coverage is inherited from IMB_DADDR_MDUSPLIT.
    "IMB_DADDR_MDUSPLIT" -> IMB.copy(
      dmemAddrFromAdder = true, mduSplitPartials = true),
    "IMB_BOOTREG_DADDR_MDUSPLIT" -> IMB.copy(
      bootRomRegisteredData = true, dmemAddrFromAdder = true, mduSplitPartials = true),
    // Registered if_reg_pc-4 for the two stall-edge arms -- see
    // frontendMinus4FromReg. This attacks DualIMB family A (the if_pc_minus4
    // borrow chain, 3.483 ns / 26.4 % of the critical path), which the refuted
    // frontendStallAddrFromReg also targeted but got wrong; this one is
    // bit-identical to if_pc_minus4 by construction. DualIMB_M4REG boots, so the
    // ISA suite (and a fence.i differential) can prove equivalence to flag-off;
    // DualIMB_BOOTREG_M4REG carries the wait state so its critical-path geometry
    // matches the measured WAITEN baseline (§1.1) and is the P&R target.
    "DualIMB_M4REG"         -> DualIMB.copy(frontendMinus4FromReg = true),
    "DualIMB_BOOTREG_M4REG" -> DualIMB.copy(
      bootRomRegisteredData = true, frontendMinus4FromReg = true),

    // Fetch-enable opening -- see fetchEnableOpen. Attacks the SAME family A as
    // the two flags above, but at its ENDPOINT (the macro enable pin and the
    // ROM's register enables) instead of inside the borrow chain, which is why
    // it adds no logic for ABC to re-map: it only DELETES fan-out.
    // The _FEOPEN pair boots, so the ISA suite and a boot differential can
    // prove equivalence to flag-off; the _BOOTREG_FEOPEN pair carries the wait
    // state so its critical-path geometry matches the measured WAITEN baseline
    // and is the P&R curve target.
    "IMB_FEOPEN"             -> IMB.copy(fetchEnableOpen = true),
    "IMB_BOOTREG_FEOPEN"     -> IMB.copy(
      bootRomRegisteredData = true, fetchEnableOpen = true),
    "DualIMB_FEOPEN"         -> DualIMB.copy(fetchEnableOpen = true),
    "DualIMB_BOOTREG_FEOPEN" -> DualIMB.copy(
      bootRomRegisteredData = true, fetchEnableOpen = true),

    // mduSplitPartials ALONE on the wait-state geometry. It exists because the
    // 2026-08-07 verdict on that flag was taken under SYNTH_STRATEGY = "AREA 0"
    // and inside a two-flag stack; with a delay-driven mapper the DualIMB worst
    // path starts at core.d.mdu_unit.hwMul.s1_b[4], i.e. exactly the array this
    // flag splits. Isolated and on the measured geometry, so the re-measurement
    // has one variable.
    "DualIMB_BOOTREG_MDUSPLIT" -> DualIMB.copy(
      bootRomRegisteredData = true, mduSplitPartials = true),

    // dmemAddrFromAdder ALONE, and stacked with mduSplitPartials, both on the
    // wait-state geometry. Same reason as DualIMB_BOOTREG_MDUSPLIT: the
    // 2026-08-07 verdict on this flag was taken under SYNTH_STRATEGY = "AREA 0"
    // and only as a two-flag stack on IMB. Under a delay-driven mapper the
    // family it targets (ALU -> MMIO store decode -> imemWrPtr) is the
    // SECOND-worst on DualIMB at both measured constraints, so the isolated arm
    // is expected to move the population and not the worst slack; the stack is
    // the arm that can, because it clears the second-worst family together with
    // the worst one.
    "DualIMB_BOOTREG_DADDR" -> DualIMB.copy(
      bootRomRegisteredData = true, dmemAddrFromAdder = true),
    "DualIMB_BOOTREG_DADDR_MDUSPLIT" -> DualIMB.copy(
      bootRomRegisteredData = true, dmemAddrFromAdder = true, mduSplitPartials = true),
  )
}
