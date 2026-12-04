// SPDX-License-Identifier: BSD-3-Clause
// Copyright (c) 2026, Humboldt-Universität zu Berlin

package hu_riscv

/** Redundanzmodus der Replikationssphäre (`Core`: ControlUnit + Pipeline + SysCounter;
  * Speicher und Peripherie liegen außerhalb und erhalten separat ECC/Parität).
  *   - None:         ein Kern, byte-identisch zum Build ohne Safety (Bit-Identitätsanker).
  *   - DualLockstep: zwei Replikate (DCLS), Schatten `lockstepDelay` Takte versetzt;
  *                   Comparator setzt bei Abweichung ein Sticky-Flag plus Fehler-IRQ (fail-safe).
  *   - TripleVoting: drei Replikate (TMR), Versatz 0 / lockstepDelay / 2*lockstepDelay;
  *                   bitweiser Mehrheits-Voter markiert das überstimmte Replikat.
  */
sealed trait SafetyMode
object SafetyMode {
  case object None         extends SafetyMode
  case object DualLockstep extends SafetyMode
  case object TripleVoting extends SafetyMode
}

/** Einzeln wählbare MMIO-Egress-Ziele für das Output-Voting-Gate (FuSi Block 3 Phase 3c).
  * Jeder Wert benennt einen Peripherie-Egress-Arm, den `safetyMmioGateSet` unabhängig
  * abdecken kann; ersetzt die früheren Booleans safetyMmioGate und safetyMmioGateFifo.
  * Reine Scala-Werte, der Mechanismus ist Elaborationszeit: jeder Arm ist in
  * `if (!p.mmioGated(t))` gekapselt, nie ein Laufzeitsignal. */
sealed trait MmioGateTarget
object MmioGateTarget {
  // Register-Egress der Terminal-Peripherie (durch Überschreiben mit dem Voted-Wert geheilt).
  case object SevenSeg   extends MmioGateTarget
  case object SevenSegDp extends MmioGateTarget
  case object Gpo        extends MmioGateTarget
  case object SimEnd     extends MmioGateTarget
  // FIFO-Enqueue-Egress UART THR (additiv, Deferred-Commit, Lead-Enqueue unterdrückt).
  case object UartThr    extends MmioGateTarget
  // FIFO-Enqueue-Egress der SPI/I2C-TX-FIFOs, gleicher Deferred-Commit wie UART THR.
  // SPI_DATA und I2C_CMD haben eigene Enqueue-Netze (FFI-Analyse §6), daher kein Port-Konflikt.
  // SpiData verlangt withSPI, I2cCmd verlangt withI2C.
  case object SpiData    extends MmioGateTarget
  case object I2cCmd     extends MmioGateTarget
  // Reine Register-Senken der immer elaborierten Interrupt-Struktur (O2,
  // Doc/research/fusi_next_steps_scoping.md §3), Heilung durch Überschreiben wie Terminal.
  //   PlicCfg    : PLIC-Schreibport (priority / enable / threshold / COMPLETE). Der destruktive
  //                CLAIM-Read bleibt außerhalb des Gates (lesegetriggerte Effekte, Scoping §4).
  //   AclintMsip : nur das ACLINT-MSIP-Bit; mtime/mtimecmp bleiben ungegated (Design §5.4).
  // Kein withXxx-Flag nötig; TripleVoting und !(withDmaController && safetyMmioGate) decken
  // sie transitiv ab (DMA-Master schreibt MSIP ungevotet, TopLevel ~:1203).
  case object PlicCfg    extends MmioGateTarget
  case object AclintMsip extends MmioGateTarget
  // UART-Konfigurationsregister am monolithischen Schreibport des 16550 (O3,
  // Doc/research/fusi_next_steps_scoping.md §3 Zeile O3, Design §3.2). Port ist geteilt
  // (THR oder Konfigregister, gewählt über io.addr und das live dlab = lcrReg(7)),
  // die Umleitung muss addr, data und wen gemeinsam aus dem Voted-Slice führen.
  //   UartScr : nur SCR (Offset 7, reines Scratch-Register, keine DLAB-Ambiguität), freistehend.
  //   UartCfg : IER/DLM (Offset 1, per dlab), FCR (2), LCR (3), MCR (4); DLL (Offset 0 unter
  //             dlab) läuft über den UartThr-Commit. Da LCR dlab selbst trägt, ist die Decodierung
  //             nur konsistent, wenn der gesamte UART-Schreibstrom eine Zeitlinie hat: UartCfg
  //             verlangt daher UartThr und UartScr, so bleibt kein Live-Lead-Arm übrig.
  case object UartScr    extends MmioGateTarget
  case object UartCfg    extends MmioGateTarget

  /** Terminal-Register-Teilmenge, entspricht dem alten safetyMmioGate=true. */
  val terminal: Set[MmioGateTarget] = Set(SevenSeg, SevenSegDp, Gpo, SimEnd)
  /** Terminal + UART THR, entspricht der alten Abdeckung von I_TMR_B3_MMIO_FIFO. Bleibt genau
    * {terminal, UartThr}, damit I_TMR_B3_MMIO_FIFO byte-stabil bleibt (SPI/I2C nicht enthalten). */
  val all: Set[MmioGateTarget] = terminal + UartThr
  /** Alle drei FIFO-Enqueue-Ziele (additiv): UART THR + SPI_DATA + I2C_CMD. */
  val fifo: Set[MmioGateTarget] = Set(UartThr, SpiData, I2cCmd)
}

final case class TopParams(
  clkHz: Int = 50_000_000,
  uartBaud: Int = 115_200,
  timerTickCompare: Int = 50,           // mtime zählt alle N Takte (1 MHz bei clkHz=50_000_000; DTS timebase-frequency = clkHz / N; Doc/worksummarys/2026-05-06_aclint_tick_rate_audit.md, Option A)
  mtimecmpReset: BigInt = 0x0FFFFFFF,
  uartTxFifoDepth: Int = 64,
  uartRxFifoDepth: Int = 64,
  imemSize: Int = 32768,//32-Bit-Wörter, nicht Bytes
  dmemSize: Int = 32768,
  enableMExtension: Boolean = false,
  enableBExtension: Boolean = false,
  enableFExtension: Boolean = false,
  enableCExtension: Boolean = false,       // P2 reserviert, in P1 ohne Wirkung
  withLateLoadForward: Boolean = false,    // Load-Use-Stall entfernen (spätes MEM→ID-Forwarding)
  enableIntraPairForward: Boolean = false, // P1.3b: RAW-Forwarding innerhalb des Paars; aus (P1.3a §7 Timing, FPGA-Auslieferung)
  enableDualIssue: Boolean = false,         // P1: 64-Bit-IMEM + FetchSplitter (Slot B in P1.1 verworfen)
  // F-Erweiterung: Radix von DivSqrtRecFN_small. 1 → options=0 (26 Takte FDIV),
  // 2 → options=16 (13 Takte FDIV). Ohne enableFExtension keine Hardware.
  fpDivStepsPerCycle: Int = 1,
  divSteps: Int = 1,
  regOut: Boolean = true,
  spiTxFifoDepth: Int = 64,
  spiRxFifoDepth: Int = 64,
  spiBaud: Int = 20_000_000,
  i2cFifoDepth: Int = 64,
  i2cBaud: Int = 400_000,
  withSPI: Boolean = false,
  withI2C: Boolean = false,
  withSevenSegment: Boolean = false,
  withWDT: Boolean = true,
  withDmaMem: Boolean = false,
  dmaMemSize: Int = 16384,                // 32-Bit-Wörter (Standard 64 KiB)
  withDmaController: Boolean = false,      // Phase 2: DMA-Controller
  dmaChannels: Int = 1,                    // Phase 3: Anzahl DMA-Kanäle (1..4)
  withDmaTestSource: Boolean = false,      // Phase 3: DREQ-Handshake-Testperipherie
  dmaTestSourceCount: Int = 1,             // Phase 3: Anzahl DmaTestSource-Instanzen (1..4)
  testDmaArbContention: Boolean = false,   // Testmodus: Arbiter-Port 1 treiben, um Stalls zu erzeugen
  withSpiLoopback: Boolean = false,        // SPI-Loopback-Slave nur für Simulation
  // Tessera: memory-mapped weight-stationary systolic-array accelerator for
  // int8 inference (GEMM + requantisation), DMA-paced. Sources vendored under
  // src/main/scala/tessera/ (scripts/sync_tessera.sh), wrapper
  // periphery/TesseraMmio.scala, register window AddressMap.TESSERA_BASE,
  // PLIC source 13, DREQ on DMA channels 0 (X), 1 (Y), 2 (W). Default OFF —
  // every existing config elaborates byte-identical Verilog.
  withTessera: Boolean = false,
  tesseraRows: Int = 4,                    // PE rows    = K per weight tile
  tesseraCols: Int = 4,                    // PE columns = N per weight tile (<= 16)
  tesseraMTile: Int = 64,                  // accumulator rows = largest M per pass (power of two)
  tesseraAbft: Boolean = false,            // ABFT column checksum (+1 PE column)
  tesseraBlockChecksum: Boolean = false,   // ABFT block checksum (locates the faulty column)
  tesseraFaultInject: Boolean = false,     // FAULTMASK / FAULT registers hit one PE (experiments, test programs)
  withI2cLoopback: Boolean = false,        // I2C-Loopback-Slave nur für Simulation

  // Dynamische 2-Bit-Bimodal-BHT statt der statischen BTFNT-Heuristik für bedingte
  // Sprünge; JAL/JALR bleiben so oder so always-taken. Bei false vollständig
  // weggelassen (Pipeline.scala, `if (dynPredBranch)`).
  //
  // NIRGENDS AKTIVIERT. Keine benannte Konfiguration setzt es, kein Build-Skript, und
  // keine Netzliste unter generated/ enthält eine BHT. Das Nexys-Projekt synthetisiert
  // die TopLevel.sv im Wurzelverzeichnis (byte-identisch zu generated/I), und das
  // Syntheselog des einzigen existierenden Bitstreams listet kein BHT-Modul. Geprüft 2026-09-13.
  //
  // Diese Zeile endete früher mit "(shipping FPGA default)". Das kam mit f4e3d4f
  // (2026-04-27), das den Default auf true kippte, damit ein nacktes `sbt run` den damals
  // ausgelieferten Build reproduziert; bfafcee (2026-04-28, "checkpoint: before cubic crash
  // diagnosis") kippte ihn zurück auf false und ließ den Klammerzusatz stehen. Er stimmte
  // einen Tag und war vier Monate lang falsch. Doc/processor_inventory_v7.md ist auf dieselbe
  // Art veraltet, und die Messungen in Doc/research/branch_cost_calibration.md und
  // coremark_278_investigation.md entstanden mit -DDYN_PRED_BRANCH=true, auf einem Build,
  // den heute keine benannte Konfiguration reproduziert.
  dynPredBranch: Boolean = false,
  bhtEntries: Int = 256,                   // BHT-Größe (Zweierpotenz, nur bei dynPredBranch=true)
  enableIssueObservability: Boolean = false, // P1.2.5: Reject-Zähler der IssueLogic je Prüfung
  withBranchObserve: Boolean = false,      // 4 dontTouch-64-Bit-Branch-Zähler, gelesen von tb_TopLevel.cpp

  // PL-Einheit: rekonfigurierbare Funktionseinheit myPL BitwisePld auf dem custom-0-Opcode
  // (processor/PlUnit.scala, Fabric unter src/main/scala/pld/). Fügt 224 Bit Architekturzustand
  // hinzu (200 Bit Konfiguration + 32 Bit Akkumulator). Standard AUS, alle Konfigurationen
  // bleiben byte-identisch.
  enablePlUnit: Boolean = false,

  // ==========================================================================
  // FUNKTIONALE SICHERHEIT, REIFEGRAD (vor jedem Zitat lesen)
  //
  // Jeder safety* / withMemEcc / regfileScrub*-Parameter wählt einen Mechanismus, der
  // IMPLEMENTIERT und IN SIMULATION GEPRÜFT ist. Mehr wird nicht beansprucht:
  //   - keine Qualifikation, Zertifizierung oder Assessment-Argumentation;
  //   - keine Vollständigkeit der Diagnosen, alle Abdeckungswerte sind Schätzungen über
  //     die injizierten Fehler, nicht über die existierenden;
  //   - keine Komponierbarkeit der Mechanismen, erlaubte Kombinationen sind höchstens
  //     paarweise gemessen;
  //   - keine Freiheit von residualen, schlafenden oder Common-Cause-Fehlern.
  //     Offene Punkte stehen in Doc/research/.
  // Zahlen aus diesen Flags sind Forschungsmessungen an einem Forschungsdesign.
  // ==========================================================================

  // FuSi Phase 1: Replikation der Kernsphäre + Comparator/Voter. safetyMode=None
  // elaboriert byte-identisch zum Build ohne Safety (Bit-Identitätsanker). Nur Erkennung.
  safetyMode: SafetyMode = SafetyMode.None,
  lockstepDelay: Int = 2,                  // Zeitversatz der Replikate in Takten (SafeLS / AURIX: 2)

  // FuSi Block 2: Egress-Eindämmung + Speicherschutz. Beide standardmäßig AUS,
  // alle Konfigurationen vor Block 2 (inkl. I_DCLS / I_TMR) bleiben byte-identisch.
  //   safetyStoreGate: DMEM-Stores werden maxLag Takte gepuffert und nur nach
  //     übereinstimmendem Vergleich committet; abweichende Stores werden verworfen.
  //     Loads unverändert (Forwarding aus dem Puffer), Timing des Primary unberührt.
  //   withMemEcc: SECDED auf den Speichern außerhalb der Sphäre, (13,8) je Byte auf DMEM,
  //     (39,32) je Wort auf IMEM. Einzelbitfehler korrigiert, unkorrigierbare setzen
  //     ein Sticky auf der Fault-IRQ-Leitung (identisch für alle Replikate).
  safetyStoreGate: Boolean = false,
  withMemEcc: Boolean = false,

  // FuSi Block 3 Phase 3b: DCLS Checkpoint/Rollback. Standard AUS, alle Konfigurationen
  // ohne Rollback (inkl. I_DCLS / I_DCLS_B2) bleiben byte-identisch.
  //   safetyRollback: geprüft sauberer Checkpoint des Primary (GPRs + CSR-Zustand + PC),
  //     bei Comparator-Mismatch Rollback und erneute Ausführung (fail-operational).
  //     Phase 3b-1 enthält nur die Capture-Hälfte, Restore ist 3b-2/3b-3. 3b-4
  //     (2026-10-21): Capture pipeline-kohärent (GPR-Spiegel + WB-Schreibzugriff des
  //     Taktes, CSR auf die MEM-Instruktion bezogen, PC der MEM-Instruktion statt
  //     Fetch-PC), Commit erst maxLag+1 Takte nach sauberem Capture und mit
  //     Shadow-Prüfung des PC, Restore-Flush löscht auch die Steuer-Enables (vorher
  //     liefen die im Flush gefetchten Kopien der Neustart-Instruktion als Geister).
  //   safetyCkptPeriod: Takte zwischen Checkpoint-Aufnahmen, >= CSR-Scrub-Periode (50,000)
  //     aus Block 1.5, damit ein Checkpoint älter als eine Scrub-Periode voll geprüft ist.
  safetyRollback: Boolean = false,
  safetyCkptPeriod: Int = 65536,

  // FuSi Block 3 Phase 3c: TMR Majority-Re-Sync. Standard AUS, alle Konfigurationen
  // ohne Re-Sync (inkl. I_TMR / I_TMR_B2) bleiben byte-identisch.
  //   safetyResync: fail-operationales Gegenstück zum DCLS-Rollback. Der 2-aus-3-Voter
  //     maskiert das überstimmte Replikat bereits; Re-Sync repariert es vorwärts aus der
  //     lebenden Mehrheit (kein Rollback), damit die Dreifachredundanz wiederhergestellt ist.
  //     Phase 3c-1: Trigger + Quellenwahl + Aufnahme von {GPRs, CSR-Zustand, PC} in eine
  //     Holding-Bank. Quiesce, Rückschreiben und gestaffelte Freigabe sind Phase 3c-2.
  //   safetyResyncDebounce: Takte, die eine Abweichung anhalten muss, bevor der Controller
  //     auslöst, damit maskierte Transienten keinen Re-Sync starten.
  safetyResync: Boolean = false,
  safetyResyncDebounce: Int = 16,
  // Der Committed-GPR-Spiegel liegt ~Pipelinetiefe hinter dem Fetch-PC (imem.addr) der
  // Quelle; direkt gepaart wäre der Checkpoint inkohärent (Deviant überspringt Instruktionen
  // im Flug). Daher Restore vom committed-konsistenten PC = Fetch-PC um die IF->WB-Latenz
  // verzögert. safetyResyncPcDelay ist diese Latenz in Takten; 0 nimmt den rohen Fetch-PC.
  safetyResyncPcDelay: Int = 5,
  // Der CSR-Vektor (minstret + Architektur-CSRs) ist kohärent zum GPR-Spiegel, Verzögerung 0.
  safetyResyncCsrDelay: Int = 0,
  // mcycle läuft frei und wird nicht durch Re-Ausführung hergeleitet; sein Feld wird separat
  // verzögert, damit die Basis nach der Freigabe genau auf dem strukturellen Versatz landet.
  safetyResyncMcycleDelay: Int = 3,
  // FuSi Block 3 Phase 3c (FPU-Quiesce-Gate): CAPTURE von der gesunden Quelle wird gehalten,
  // solange dort ein FDIV/FSQRT läuft (full_stall friert den Fetch-PC ein und macht den
  // verzögerten PC inkohärent, Doc/research/fdiv_resync_coherence.md, floor_b_root_cause.md §3).
  // Wirkt nur unter enableFExtension, sonst konstant wahr, Nicht-F-Konfigurationen bleiben
  // bit-identisch. Standard AN; false nur als Diagnose (Kontrollarm der §6-Kampagne).
  safetyResyncFpuGate: Boolean = true,
  // FuSi Block 3 Phase 3c Weg-1 (FP-Registerfile-Restore): Rückschreiben stellt auch die
  // 32 FP-Register des Deviant aus dem Mehrheits-Snapshot wieder her (fcsr liegt im csrState).
  // Wirkt nur unter enableFExtension && safetyResync. Standard AN; false als Diagnosearm.
  safetyResyncFpRestore: Boolean = true,
  // FuSi Block 3 Phase 3c Weg-1 (FPU-Idle bei Freigabe): die gestaffelte Freigabe des Deviant
  // wartet, bis die Quelle FPU-idle ist, damit der Refill nicht über ein laufendes FDIV läuft
  // (Doc/.../2026-06-20_block3_fpu_quiesce_resync.md §3.1). Wirkt nur unter
  // enableFExtension && safetyResync. Standard AN; false als Diagnosearm.
  safetyResyncReleaseGate: Boolean = true,
  // FuSi Block 3 Phase 3c (Strategiewahl, Option 3 QuiesceRestore):
  //   false (Standard) = ForwardRepair: Voter maskiert, Controller repariert den Deviant
  //     vorwärts per Flush+Refill, Primary läuft ungestört. Gemessener Δ>=6-Boden
  //     (floor_b_root_cause.md §5). I_TMR_B3 behält hier seinen Anker 4f52db46.
  //   true = QuiesceRestore (ARM-TCLS-Art): alle drei Replikate an eine Instruktionsgrenze
  //     bringen (rbRestore-Flush über den 3b-3-safetyDelay-Stagger), alle aus EINEM
  //     Mehrheits-Snapshot restaurieren, gestaffelt freigeben mit lag(j) = j*lockstepDelay.
  //     Begrenzter Halt aller Kerne, dafür kein Δ-Boden und keine FDIV-Freigabegefahr.
  // Namensgebung: "quiesce" meint sonst den Flush eines einzelnen Replikats; das Suffix
  // "All" bezeichnet den Halt aller Replikate. Jeder Zweig ist als
  // `if (safetyResyncQuiesceAll) <neu> else <ForwardRepair-Ausdruck>` geschrieben, der
  // false-Arm bleibt byte-identisch. Nur TopLevel, kein g_rs*-Zeilenverschub.
  safetyResyncQuiesceAll: Boolean = false,
  // FuSi Block 3 Phase 3c Option 1 (ForwardRepair mit Kopie des Pipeline-Zustands im Flug):
  // statt Re-Ausführung werden die EX/MEM/WB-Latches + id_inst der Quelle in den Deviant
  // kopiert, so landet er bei releaseAge = Δ ohne pcDelay-Band und ohne Settle-Boden
  // (Design Q4); Speicherschnitt exakt einmal über dmem.bufFlush (Q1.5).
  //   false (Standard) = Flush+Refill, byte-identisch; I_TMR_B3 behält den Anker 4f52db46.
  //   true = Kopie im Flug. Exklusiv zu safetyResyncQuiesceAll, verlangt safetyResync.
  // Der Datenpfad liegt hinter exposeResyncInflight in der Pipeline (in mkCore über dieses
  // Flag gegated), die sieben Bit-Identitätsanker bleiben unberührt.
  safetyResyncInflight: Boolean = false,
  // Option 1: Korrektur der Freigabelatenz in Takten. Der Capture+Load-Pfad hat eine feste
  // Pipeline-Latenz, daher wird der Deviant um safetyResyncInflightReleaseAdj Takte früher als
  // das rohe Δ freigegeben. Eine Konstante, kein pcDelay-Band und kein releaseAge>=3-Boden.
  // 0 = rohes Δ.
  safetyResyncInflightReleaseAdj: Int = 0,
  // FuSi Block 3 Phase 3c (MMIO-Egress-Output-Voting,
  // Doc/research/mmio_lag_commit_output_voting_design.md §8 und
  // Doc/research/mmio_readable_peripheral_extension_design.md §3.3/§9b).
  // Der MMIO-Egress umgeht das Store-Gate: Peripherie-Write-Enables feuern kombinatorisch aus
  // dem Decode des Primary, maxLag Takte vor dem Voter-Urteil. Mit Gate werden die Terminal-
  // Peripherie (SEVENSEG / GPO / SIM_END) aus dem maxLag-ausgerichteten 2-aus-3-`voted`-Slice
  // getrieben, ein Einzelfehler wird maskiert (fail-operational). MASK braucht TMR.
  // FIFO-Enqueue (UART THR, SpiData, I2cCmd) ist additiv: der Lead-Enqueue wird im Decode
  // unterdrückt und das maxLag-verzögerte Voted-Byte einmal über den vorhandenen Schreibport
  // eingereiht. Einschränkung UART (ein Schreibport): kein gleichzeitiger Nicht-THR-Write im
  // Commit-Takt, stabiles dlab über das Deferral-Fenster.
  // Die Menge ersetzt die früheren Booleans safetyMmioGate + safetyMmioGateFifo. LEER
  // (Standard) ⇒ kein Gate ⇒ alle 7 Anker byte-identisch. Abgeleitete Prädikate im Rumpf:
  //   safetyMmioGate     = safetyMmioGateSet.nonEmpty          (Voted-Slice-Infrastruktur)
  //   safetyMmioGateFifo = set contains MmioGateTarget.UartThr (Deferred-Commit-Treiber)
  //   mmioGated(t)       = set contains t                      (Guard je Arm)
  // Elaborationszeit (jeder Arm in if(!p.mmioGated(t))), nie ein Laufzeitsignal.
  safetyMmioGateSet: Set[MmioGateTarget] = Set.empty,

  // FuSi O4 (Forwarded-Status-Sicht; Doc/research/fusi_next_steps_scoping.md §3 Zeile O4,
  // Doc/research/mmio_readable_peripheral_extension_design.md §5.2). Behebt den gemessenen
  // THRE-stale-Defekt der Deferred-Commit-Gates: der Enqueue committet bis zu maxLag spät,
  // die Statusbits (UART LSR THRE/TEMT, SPI_STATUS und I2C_STATUS tx_ready/tx_empty) kommen
  // aber vom lebenden FIFO, ein schnell pollender Treiber kann ein TX-Byte verlieren
  // (Design §5.2 C8). Je Ziel wird stattdessen
  //   effective_ready = (fifo.count + pending) < depth
  // synthetisiert, wobei `pending` die Deferred-Commits im Flug zählt (je Alter 0..maxLag-1
  // das ODER der bereits emittierten Replikat-Kopien, für Alter maxLag die Voted-Entscheidung).
  // Ein fehlerhaftes Replikat kann pending nur aufblähen (spurious busy <=maxLag+1 Takte,
  // fail-safe); die Lesepfade bleiben ohnehin ungevotet vom Primary bedient. Gepatcht wird das
  // Quellsignal (uart lsr_thre / spi txReady/txEmpty / i2c txReady/txEmpty), so sind LSR, IIR
  // und THRE-Interrupt (IER Bit 1) konsistent. Standard LEER ⇒ alle 7 Anker byte-identisch.
  // Erste Leselogik der Gate-Familie: ΔFF > 0 erwartet (Gate D des O4-Schritts).
  safetyMmioFwdStatusSet: Set[MmioGateTarget] = Set.empty,

  // FuSi Voter V-1: Force-Ebenen für Fehlerinjektion an Voter/Egress-Mux. Nur für Messungen
  // (Klasse `_OFF`/Observability, nie in einem Anker oder einer Auslieferungskonfiguration).
  //   voterFiEn/voterFiVal   (2 x vecW): Force-Mux je Lane auf dem Voted-Wert,
  //     votedEff = (voted & ~en) | (val & en). Modelliert Stuck-at am Voter-Ausgang.
  //   deviantFiEn/deviantFiVal (2 x 3): Force-Mux je Replikat auf dem Deviant-One-Hot,
  //     modelliert Fehler im XOR-Reduce/Classify-Baum.
  // RegInit(0) + dontTouch: bei Null transparent, als `reg` von enumerate_manifest.py
  // automatisch für put_bit erfasst. Standard AUS, alle Anker byte-identisch.
  safetyVoterFi: Boolean = false,

  // FuSi Voter V-2: Härtung des Voter-Selbsttests nach der V-1-Defeat-Taxonomie
  // (Doc/research/voter_selfcheck_sizing.md; Raten in spike/voter_fi_verify/FINDINGS.md).
  // Ein Flag je Maßnahme, damit der Gate-D-ΔFF je Maßnahme gegen die _OFF-Basis messbar ist.
  // Alle standardmäßig AUS, alle Anker byte-identisch.
  //
  // safetyWalkRsGate (V-2a, ΔFF 0): Re-Sync-Trigger gaten und Debounce-Zähler/Episoden-
  //   Akkumulator halten, solange der Walking-Lane-Prooftest läuft (safetyWalkBusy). Die
  //   Injektionen des Walks überschreiten sonst das 16-Takt-Debounce, treiben den Controller
  //   an die Retry-Grenze (resync_count=9) und lassen auf I_TMR_B3 14-22 Lanes scheitern
  //   (walk_ok=0). Eine echte Episode vor dem Walk bleibt gehalten. Analog zu sgTestWindow.
  safetyWalkRsGate: Boolean = false,
  // safetyWalkExt (V-2b, ΔFF ≈ +2..8): (i) auch Leg 2 walken (safetyWalkLegs 2→3, Ziel 3×621)
  //   und (ii) in jedem Beobachtungstakt prüfen, dass das Deviant-One-Hot gleich
  //   UIntToOH(walkLegIdx) ist; Sticky safetyWalkDevFail (im SAFETY_WALK-Pass-Bit, firstFail
  //   mit Tag-Bit 15). Schließt die V-1-Klasse S2: deviant(i) stuck-0 ist allein unauffällig,
  //   deviant(0) stuck-0 zerstört zusätzlich den Store-Gate-Key (64 Wörter stille DMEM-Korruption).
  safetyWalkExt: Boolean = false,
  // safetyEgressCheck (V-2c, ΔFF ≈ +1..7): die 69 Egress-Lanes (vEn/vAct/vDat) unabhängig
  //   aus den Legs mit der De-Morgan-dualen Mehrheitsform ((a|b)&(a|c)&(b|c)) neu berechnen,
  //   gegen den konsumierten votedEff-Slice vergleichen, bei Abweichung Sticky setzen
  //   (Fault-IRQ-Pfad, Quittung über SAFETY_CTRL Bit 1). Auf gesunder Hardware nie ein
  //   Fehlalarm; nur ein Fehler zwischen Fork und Konsumenten (V-1: 43.5% stille
  //   Wertkorruption + 25.4% unerkannter Hang von P-E) lässt die Slices auseinanderlaufen.
  safetyEgressCheck: Boolean = false,
  // safetyEgressBlock (V-2c-Option, ΔFF 0): bei Abweichung den gegateten Egress-Commit
  //   zusätzlich unterdrücken (BLOCK statt vergiftetem MASK-Wert; wandelt die V-1-Klasse
  //   "angekündigt, aber vergiftet" 196/210 in Nicht-Emission). Kostet ohne Fehler keine
  //   Verfügbarkeit, da die Prüfung fehlalarmfrei ist.
  safetyEgressBlock: Boolean = false,
  // safetyMmioDropCounter (SAFETY_MG, O5 Residual #7; ΔFF vorhergesagt +17 = 16-Bit-
  //   Sättigungszähler + 1 Sticky-Bit, wie SAFETY_SG; O5-Worksummary §4.7): SW-sichtbarer
  //   Drop-Zähler der Veto-Pfade des MMIO-Egress-Gates. Zählt jeden unterdrückten Commit
  //   (DCLS-BLOCK-Urteil und/oder safetyEgressBlock); RO an SAFETY_BASE+0x2C
  //   {count[16:1], sticky[0]}, jeder Write löscht beides (Drop im selben Takt gewinnt).
  //   Begründung (spike/mmio_dcls_block_verify/FINDINGS.md §2.2 + §8.0): ein Stuck-1 am
  //   Urteilszweig blockiert dauerhaft und still, kein Sticky greift. Steigende Drops bei
  //   SAFETY_STATUS Bit 0 und Bit 7 gleich 0 sind die Signatur des stillen Blocks
  //   (Bit 0 ⇒ BLOCK in der Sphäre; Bit 7 ⇒ Egress-Check-Veto). Standard AUS, alle Anker
  //   byte-identisch.
  safetyMmioDropCounter: Boolean = false,

  // FuSi DCLS-Egress-Re-Check, O5 Folgearbeit (a), Schritt 1
  // (Doc/research/dcls_egress_selfcheck_sizing.md §3.4): Force-Ebenen für Fehlerinjektion am
  // Egress-Zweig. Nur für Messungen (Klasse safetyVoterFi, nie in einem Anker). Das DCLS-
  // BLOCK-Gate elaboriert zwei registergesteuerte Force-Ebenen auf dem Post-Fork-Kegel, den
  // xorAB nicht sieht (der Comparator liest den Fork-Knoten legsInj(0); dEn/dAct/dDat-
  // Extraktion und Urteilszweig danach sind unrepliziert):
  //   egressFiEn/egressFiVal (2 x 69): Force-Mux je Lane auf dem Leg-0-Egress-Slice
  //     (dmem.en + Cat(addr,cmd,typ) + Store-Daten) nach dem xorAB-Fork, vor der Extraktion.
  //   blkFiEn/blkFiVal (2 x 1): Force-Mux auf dem Urteilszweig von mmioGateBlockNow,
  //     modelliert ein still abgeschaltetes Gate.
  // Ermöglicht die Defeat-Taxonomie (Design §6: P-EB/P-V/P-VC), die FF-Kampagnen nicht
  // erreichen (Verilator kann keine kombinatorischen Netze forcen). Force-Mux statt XOR-Maske,
  // da Stuck-at eine Konstante braucht. RegInit(0) + dontTouch, von enumerate_manifest.py
  // erfasst. Standard AUS, alle Anker byte-identisch.
  safetyEgressFi: Boolean = false,

  // FuSi Cross-Replica-Registerfile-Scrub, STAGED-1: nur Erkennung + Eskalation
  // (Doc/research/cross_replica_regfile_scrub_design.md §0). Schließt den gemessenen
  // Common-Mode-SDC gleicher Bits im Registerfile (O6: 1.75% sysSDC, 56/56
  // ff_name=regfile.Memory), indem eine schlafende Divergenz erkannt wird.
  //   Jedes safetyResync-Replikat führt einen gprMirror (Pipeline.scala:1966). Ein
  //   freilaufender Scan-Port vergleicht je Replikat die rohe Mem-Zelle mit dem eigenen
  //   Spiegel (Intra-Replikat-Prüfung, kein Cross-Replica-Vote). Die Inkohärenz fließt in den
  //   vorhandenen Resync-Trigger (devSet): 1 Replikat → Forward-Repair; >=2 → devMulti-
  //   Eskalation. Kein Repair-toward-self (Design §2.4 [OPEN]). Verlangt safetyResync.
  //   Standard AUS, alle Konfigurationen (inkl. der sieben Anker) byte-identisch; nur
  //   I_TMR_B3_SCRUB trägt die Scan-Logik. Geschätzt ΔFF ~30-45 (Design §3.2).
  safetyRegfileScrub: Boolean = false,

  // FuSi Scrub-Comparator-Selbsttest (V-2-Analogon für den Registerfile-Scrub, Design §6.4).
  // Der Comparator scrubIncoh = scrubScanData =/= gprMirror ist ein neuer Single-Point je
  // Replikat ([[voter-fi-v1-v2]]); eine hängende Lane meldet 0 trotz Mem =/= mirror. Alle
  // regfileScrubSelfCheckSweeps Sweeps wird ein 32-Takt-Sweep für einen Walking-Bit-Prooftest
  // durch den echten Comparator (scrubScanData ^ Walking-One) genutzt; bleibt die Meldung aus,
  // setzt scrubStFail je Replikat (dontTouch, wie SAFETY_WALK / scrubFirstFail; STAGE-1
  // eskaliert nicht). Die erzwungene Divergenz bleibt im Testfenster aus dem Resync-Trigger.
  // Verlangt safetyRegfileScrub. Standard AUS, alle Konfigurationen (elf Anker und
  // I_TMR_B3_SCRUB) byte-identisch; nur *_SC-Konfigurationen tragen die Logik.
  // ΔFF ~ (log2(sweeps)+1) x nRep.
  regfileScrubSelfCheck: Boolean = false,
  // Testtakt: ein 32-Takt-Prooftest alle N Sweeps (N*32 Takte). Der Abstand begrenzt das
  // Latenzfenster des Comparators (ISO 26262 MPFDI). 256 => alle 8192 Takte, 0.39% Duty.
  // Nur unter regfileScrubSelfCheck; kleine Werte (z. B. 2) für schnelle FI-FIRE-Tests.
  regfileScrubSelfCheckSweeps: Int = 256,
  // Nur für Messungen (nie in einem Anker, wie safetyVoterFi): Comparator unter Test auf
  // Stuck-at-agree (scrubIncoh := 0) zwingen, der Selbsttest muss das fangen
  // (Disziplin "does it fire?" aus test_rfecc_directed, [[regfile-ecc-vs-scrub]]).
  // Verlangt regfileScrubSelfCheck. Standard AUS.
  regfileScrubSelfCheckDefeat: Boolean = false,

  // FuSi Registerfile-SECDED-ECC je Replikat, STAGE 1: RTL + Observability
  // (Doc/research/regfile_ecc_vs_scrub_comparison_design.md §2). Zweiter Kandidat für dieselbe
  // Lücke wie der Scrub (O6: 1.75% sysSDC): Informationsredundanz im Replikat. Jedes
  // RegisterFile hält 7 SECDED(39,32)-Prüfbits je Eintrag in einem parallelen Mem (Codec
  // periphery.Secded), codiert an den Schreibports (inkl. Banked-Restore) und korrigiert
  // kombinatorisch an rs1/rs2. Korrigierbare Fehler still (fail-operational), Doppelbitfehler
  // als dontTouch-Sticky je Replikat (Eskalation ist Stage-2). Orthogonal zu
  // safetyRegfileScrub (2x2-Vergleichsmatrix, Memo §3). Kosten: Check-Mem (7b x 32 x Replikat)
  // + Decode auf dem Pfad Regfile-Read -> EX, fmax-Effekt wird in OpenLane gemessen (Memo §2.4).
  // Verlangt safetyResync. Standard AUS, alle Konfigurationen (inkl. der sieben Anker)
  // byte-identisch; nur *_ECC-Konfigurationen tragen den Codec.
  safetyRegfileEcc: Boolean = false,

  // BootROM-Abbild, zur Elaborationszeit über scala.io.Source gelesen. Standard relativ zur
  // HU_Risc-v-Projektwurzel; ein integrierender Build (z. B. Chipyard) überschreibt den Pfad.
  // Parameter statt fester Pfad, damit kein emittiertes Verilog sich ändert. Elaborations-
  // EINGABE: ohne das Abbild elaboriert keine Konfiguration.
  bootRomHex: String = "src/Bootloader/instruction_mem.hex",

  // Host-Ladeport: exponiert io.host_*, damit ein ScalaTest ein Programm in IMEM schreibt,
  // während der Kern im Reset ist (siehe Pin-Block in TopLevel.scala). Nur Verifikation,
  // Standard AUS, alle Konfigurationen (inkl. der sieben Anker) byte-identisch.
  hostMemPort: Boolean = false,

  // Registriert den Datenausgang des BootROM (Boot-Read wird 2-taktig) und aktiviert den
  // Frontend-Wartezustand (BootRom.scala waitReq/flush -> Core -> Pipeline). Funktional,
  // BootFetchSpec deckt es mit 6 Fällen ab.
  // Zweck: ROM-Mux-Baum und ID-Decode teilen sonst einen Takt, die Post-Layout-Kritischpfad-
  // Familie #1 in 4 von 6 Konfigurationen. Post-P&R (nom_tt, Doc/asic/openlane/SWEEP_*_WAITEN_*):
  // DualIMB 65.9 -> 71.2 MHz, IMB 66.3 -> 67.9 MHz, jeweils bester Punkt gegen besten Punkt
  // (bei 14 ns gegen 16 ns, nicht bei gleichem Constraint vergleichen). 71.2 ist provisorisch
  // (Einzelläufe), konservativ 68.4 MHz für DualIMB.
  // Der Halt ist ein Register-ENABLE, kein Mux in if_pc_next (Mux-Form kostete 0.74 ns gegen
  // 0.26 ns). Daten und Vorbehalte: Doc/research/wfi_port_and_timing_plan.md §7.4.
  bootRomRegisteredData: Boolean = false,

  // Frontend stall-edge fetch address taken from registers instead of the
  // `if_reg_pc - 4` ripple. The two stall-edge arms of the io.imem.addr mux
  // (Pipeline.scala, "stall just asserted" / "stall just released") replay a
  // previous fetch address; today both compute it as `if_reg_pc - 4`. With this
  // flag the assert arm uses `id_pc` (the address of the instruction currently
  // held in ID) and the release arm uses `if_reg_pc_buffer` (the PC captured on
  // the assert cycle). Both are the SAME VALUE as `if_reg_pc - 4` on the arms'
  // reachable states -- see the derivation in the commit message; the C-ext
  // frontend already replaced the assert arm with `id_pc` for exactly this
  // reason and calls the minus-4 form "a heuristic" (Pipeline.scala, C-ext
  // block).
  //
  // Purpose: post-layout STA of DualIMB_BOOTREG at a 14 ns constraint
  // (SWEEP_DualIMB_WAITEN_T14, 2026-07-22, nom_tt) MEASURED the worst path as
  // selApp_d -> fetch-data mux -> ID decode -> arm select -> if_pc_minus4
  // borrow chain -> imem.addr(31) -> IMEM macro R0_en, slack -0.0473 ns. ABC
  // fuses the late arm-select term into the LSB end of that 29-bit borrow
  // chain, so 3.483 ns (26.4 % of the data path) is spent rippling a
  // subtraction that a register already holds. All 3 violating paths and 12 of
  // the top 50 are this family. Registering the arms leaves the decode result
  // driving only the mux SELECT.
  //
  // PREDICTED, not measured: worst-slack goes to +0.4888 ns, where the next
  // family (ALU -> MMIO store decode -> imemWrPtr) caps it -- i.e. +0.536 ns,
  // 3.8 % of the 14 ns period. The raw path saving is ~3.6 ns, so the fix
  // saturates its cap with margin. On IMB the predicted WNS gain is ZERO (three
  // other families lead); it only lifts IMB's ROM-endpoint families.
  // Side effect: `if_pc_minus4` becomes dead, so a 32-bit subtractor drops out.
  // Cost: no new register, no new port, no cycle-count change.
  // Not supported with the C extension -- see the require() below.
  //
  // REFUTED 2026-07-22, DO NOT ENABLE. The equivalence above does not hold, and
  // the "no cycle-count change" claim is false. `io.ctl.fencei` is
  // `cs_fencei || fencei_d` (ControlUnit.scala:962), so the FENCE.I PC hold
  // fires on two consecutive cycles while `if_kill_w` (:771) holds `id_pc` on
  // the second -- the PC step is 0, not +4, and `if_reg_pc - 4` is then off by
  // exactly 4 from `id_pc`. MEASURED on stock RTL with `fence.i` + `csrrw`:
  // IMB 33/34/35/36 cycles off vs 31/32/33/34 on; on DualIMB the sign of the
  // error flips. Separately, `core.io.imem.addr` is a safety observable (field 0
  // of safetyVector(), TopLevel.scala:1476; the block-3 checkpoint PC at :2332),
  // this flag routes `id_pc` into it, and `id_pc` is not in the rollback restore
  // set -- no require() excludes the safety modes. The timing analysis that
  // motivated the flag stands; this particular substitution does not.
  // Full account: Doc/worksummarys/2026-07-22_critical_path_rtl_optimisation.md §5.2.
  frontendStallAddrFromReg: Boolean = false,

  // Keep if_reg_pc-4 in a dedicated register, updated in lockstep with if_reg_pc
  // (same enable, value if_pc_next-4), so the two stall-edge io.imem.addr arms
  // mux a REGISTER instead of recomputing the live 32-bit if_pc_minus4 borrow
  // chain (post-layout STA: 3.483 ns / 26.4 % of the DualIMB critical path).
  // This is register retiming, NOT the refuted frontendStallAddrFromReg
  // substitution: by construction if_reg_pc_m4 == if_reg_pc-4 in EVERY cycle
  // (induction on the shared enable), so it is bit-identical to if_pc_minus4 --
  // it does not try to be semantically smarter with id_pc/if_reg_pc_buffer and
  // therefore cannot suffer the FENCE.I double-hold divergence that killed that
  // flag (§5.2). Because the value is identical, the imem.addr safety observable
  // (safetyVector/ckptPC/repPC) is unchanged. Whether relocating the subtractor
  // onto the if_pc_next path actually shortens the critical path is a P&R
  // question, deliberately left to measurement.
  frontendMinus4FromReg: Boolean = false,

  // Instruction-fetch READ ENABLES opened: the two fetch memories read
  // unconditionally (BootROM: from the registered mode bit) instead of from
  // `selApp` = `core.io.imem.addr(31)`.
  //
  // Purpose. Post-layout STA named the worst path family as
  //   selApp_d -> fetch-data mux -> ID decode -> arm select
  //            -> if_pc_minus4 borrow chain -> imem.addr(31) -> IMEM macro R0_en
  // (SWEEP_DualIMB_WAITEN_T14, 2026-07-22 §1.1). `imem.addr(31)` is the LAST
  // bit of that borrow chain to resolve, and today it fans out to two SRAM
  // macro enable pins plus the ROM's register enables. This flag deletes that
  // fan-out: the only remaining consumer of the combinational `selApp` is the
  // D input of `selApp_d` (and, in withMemEcc builds, the D input of the IMEM's
  // ECC read qualifier).
  //
  // Provenance: this is the HU_Risc-v transfer of the VLIW project's `hazEnOpen`
  // / `ceSlim` levers (doc/p11b.md §2, doc/p11e.md §1-3), where taking a
  // don't-care term out of a memory's CEA and out of wide register enables was
  // worth +3.5 % and +1.1..3.2 % at zero cycle cost, and moved the STA endpoint
  // off the enable pin in 6 of 6 seeds. It is the one lever class the three
  // refuted 2026-07-22 flags never touched -- all three were datapath edits.
  //
  // Exactness. The IMEM read is a don't-care while `selApp` is low: TopLevel
  // muxes ROM against IMEM with the REGISTERED `selApp_d`, which is high
  // exactly in the cycles whose read was issued with `selApp` high, so an
  // always-read IMEM returns the same word to the core in every cycle it is
  // selected. Write exclusivity is preserved (see InstructionMem.scala for the
  // two enable forms and why the ECC branch keeps write cycles excluded), and
  // the ECC flags keep their existing `io.en` qualifier, so no unconsumed
  // boot-phase read can raise a spurious eccCorr/eccUncorr.
  //
  // The BootROM cannot take a constant: with `bootRomRegisteredData` its `en`
  // drives the two-phase `serving` FSM, and free-running it would leave the
  // phase undefined if the core ever re-entered ROM space. `!selApp_d` keeps
  // the FSM forced to its restart phase for as long as the app is running --
  // identical to today throughout boot (selApp and selApp_d are both 0 there),
  // and a re-entry costs one extra wait cycle, which the waitReq protocol
  // already absorbs. Without the wait state the 1-cycle ROM has no phase state,
  // so it takes the constant.
  //
  // Cost: no register, no port, no cycle-count change; the fetch macros burn
  // read power during the boot phase (`selApp` is constant 1 once the
  // application runs, so steady-state power is unchanged).
  fetchEnableOpen: Boolean = false,

  // Data-memory effective address taken from the dedicated adder, and the MMIO
  // WRITE decode taken from the pre-mux copy of it. Two substitutions, both of
  // an expression by an already-existing expression that carries the same value:
  //
  //   (i) Pipeline: `ex_effective_addr` = `ex_adder_out` instead of
  //       `alu_module.io.out`. Every instruction that sets mem_val decodes
  //       aluFun = AluOp.ADD -- the 8 positional MEN_1 rows in ControlUnit
  //       (LW/LB/LBU/LH/LHU + SW/SB/SH) spell
  //       it out and the two named-argument F rows (FLW / FSW) take the ADD
  //       default -- and the ALU's ADD arm is literally `op1 + op2`, the same
  //       expression `ex_adder_out` already computes for the JALR target. So the
  //       ALU's function-select result mux drops out of the address path.
  //       Non-memory instructions do get a different value here, but dmem.en /
  //       exMemValid are false for them and the safety comparator export is
  //       already masked by Mux(exMemValid, exMemAddr, 0.U).
  //
  //   (ii) TopLevel: every isStore-gated MMIO decode reads `core.io.exMemAddr`
  //       instead of `core.io.dmem.req.addr`. Those two differ ONLY inside the
  //       `full_stall && mem_is_load` DMEM-address override, and that branch
  //       forces cmd := Read, so isStore is false there and the whole write
  //       decode is suppressed regardless of the address. The isLoad-gated
  //       side-effect decodes (UART RBR pop, PLIC claim) and the DMEM enable
  //       steering keep using req.addr -- see the restore statement next to the
  //       decode chain in TopLevel.
  //
  // Purpose: post-layout STA of IMB_BOOTREG at a 14 ns constraint
  // (SWEEP_IMB_WAITEN_T14/runs/RUN_2026-07-22_08-12-01, nom_tt) MEASURED the
  // worst path as ex_reg_op2_data[4] -> ALU carry chain -> ALU function mux
  // (_32589_/_32590_/_32591_, 0.550 ns) -> full_stall DMEM-address mux
  // (_32592_ mux2_2, 0.455 ns) -> MMIO region decode -> store-valid AND ->
  // imemWrPtr[31] carry ripple, slack -0.7299 ns. Both muxes sit upstream of
  // the point where the imemWrPtr family and the UART-TX-FIFO family diverge,
  // i.e. on the trunk shared by 537 of the 1000 reported IMB paths and by
  // DualIMB's two next-in-line families B1 (+0.4888) and B2 (+0.5261).
  //
  // PREDICTED, not measured: 1.005 ns off that shared trunk. Realisable WNS
  // gain is capped by the next family and differs per config -- on DualIMB the
  // cap is loose (the successor is outside the reported top 50, so somewhere
  // between +1.49 and +2.45 ns) and close to the full 1.0 ns is expected; on
  // IMB it is 0.085 ns only, because the 33x33 single-cycle HWMultiplier
  // (hwMul.s1_a -> hwMul.s2_prod, -0.6450 ns) is right behind and becomes the
  // limiter. Cost: no new register, no new port, no cycle-count change; the
  // adder already exists (it drives ex_jump_reg_target) and the ALU keeps its
  // own ADD arm for the writeback result.
  // Not supported with the DMA option group -- see the require() below.
  dmemAddrFromAdder: Boolean = false,

  // Rebalance the 33x33 MUL array across the HWMultiplier's s1/s2 flops by
  // registering two partial products instead of their sum. Split the
  // multiplier exactly at bit 17 -- b = bHi*2^17 + bLo, bLo = b[16:0]
  // unsigned, bHi = b[32:17] signed -- register a*bLo and a*bHi, and do the
  // recombination (shift + 66-bit add) in the s2 -> s3 stage, feeding the
  // existing s3 result register. See HWMultiplier.scala for the exactness
  // argument; it holds for all four of MUL/MULH/MULHSU/MULHU because bHi
  // carries the sign of the 33-bit extended operand and bLo is a non-negative
  // slice.
  //
  // Purpose: post-layout STA of IMB_BOOTREG at a 14 ns constraint
  // (SWEEP_IMB_WAITEN_T14/runs/RUN_2026-07-22_08-12-01, nom_tt) MEASURED
  // hwMul.s1_a[12] -> hwMul.s2_prod[63:59] (HWMultiplier.scala:54 -> :60) as
  // the #2 setup family at -0.6450 ns nom_tt / -0.8942 ns max_tt, 18 of 1000
  // paths and 5 of the top 50 -- 63 logic stages of one single-cycle 33x33
  // signed multiply. It is what caps dmemAddrFromAdder's realisable IMB gain
  // at 0.085 ns. On DualIMB it is invisible only because the fetch loop leads
  // there.
  //
  // PREDICTED, not measured: enough to clear the 0.645 ns violation and hand
  // the lead to IMB family 3 (if_id_bubble -> if_reg_pc, -0.1672 ns), i.e.
  // a WNS gain of ~0.563 ns once dmemAddrFromAdder has removed family 1.
  // Basis: the partial-product row count per array halves (33 -> 18 and 16,
  // ~2 of ~9 CSA levels), the two arrays are independent, and their final
  // adders narrow from 66 to 51/49 bits. NOTE the honest caveat: each partial
  // array still synthesises its own carry-propagate adder, so this is a
  // narrower-and-parallel argument, not the "the CPA leaves the stage"
  // argument -- the size of the win is unmeasured.
  // Latency is UNCHANGED (3 cycles, same reqValid pulse, same busy shadowing
  // in the MDU wrapper), which is the whole point of splitting rather than
  // adding a fourth stage: no cycle count anywhere moves.
  // Cost: +34 FF (s2 holds 51+49 = 100 bits instead of 66), MUL path only.
  // The new s2 -> s3 work (shift + 66-bit add) lands on a stage that held one
  // mux and was not in the reported top 1000 (> 2.36 ns of slack); that it
  // stays off the critical path must be CONFIRMED post-layout, not assumed.
  mduSplitPartials: Boolean = false,
) extends ParamSummary {
  // Abgeleitete MMIO-Gate-Prädikate über safetyMmioGateSet, alle Elaborationszeit.
  //   - safetyMmioGate: irgendein Arm gegated ⇒ Voted-Slice-Infrastruktur elaboriert.
  //   - safetyMmioGateFifo: der UART-THR-Deferred-Commit-Treiber ist gewählt.
  //   - mmioGated(t): Abfrage je Ziel für die Guards im Rumpf.
  def safetyMmioGate: Boolean     = safetyMmioGateSet.nonEmpty
  def safetyMmioGateFifo: Boolean = safetyMmioGateSet.contains(MmioGateTarget.UartThr)
  def mmioGated(t: MmioGateTarget): Boolean = safetyMmioGateSet.contains(t)
  //   - mmioFwdStatus(t): O4-Forwarded-Status-Sicht für Ziel t elaboriert.
  def mmioFwdStatus(t: MmioGateTarget): Boolean = safetyMmioFwdStatusSet.contains(t)

  // enablePlUnit × enableDualIssue ist zulässig: PL-Operationen sind Slot-A-only (IssueLogic
  // Prüfung 12), rs3-Forwarding hat Slot-B-Abgriffe, RegisterFileDI den dritten Leseport.
  // Design: Doc/research/pl_dual_issue.md.
  require(!enablePlUnit || (!safetyRollback && !safetyResync),
    "enablePlUnit is incompatible with the RECOVERY modes: the PL state (200-bit configuration + " +
    "32-bit accumulator) is in the SafetyCommitIO comparison sphere (state-commit lanes, " +
    "Doc/research/pl_safety_integration.md) but NOT in the checkpoint/restore state vector — a " +
    "rollback would re-execute PL sequences against live (post-checkpoint) PL state, coherently in " +
    "all replicas (silent corruption), and a re-sync cannot repair a PL-resident fault (retry " +
    "escalation). Detection modes (DCLS/TMR, +B2/MMIO gates) are integrated; the checkpoint/restore " +
    "integration is the named follow-up work package (design doc §8)")
  // PL + Dual-Issue + Safety-Modus ist unelaboriert und ungemessen (Slot-A-Policy und
  // Vergleichssphäre wurden je auf eigener Achse geprüft); gesperrt bis gemessen.
  require(!(enablePlUnit && enableDualIssue) || safetyMode == SafetyMode.None,
    "enablePlUnit + enableDualIssue + a safety mode is not verified: the Slot-A-only " +
    "issue policy (Doc/research/pl_dual_issue.md) and the PL comparison-sphere lanes " +
    "(Doc/research/pl_safety_integration.md) were built and FI-verified on separate " +
    "axes; their combination has no named config, no netlist and no FI evidence")

  // The C-extension frontend block already overrides io.imem.addr on both
  // stall-edge arms with stride-aware values (if_pc_minus_step / the
  // id_pc-relative override), so the register substitution would either be
  // dead or fight those overrides. Excluded rather than reasoned about.
  require(!(frontendStallAddrFromReg && enableCExtension),
    "frontendStallAddrFromReg is not supported with enableCExtension")

  // Same C-extension exclusion as above (the C frontend overrides both arms).
  // ADDITIONALLY excluded under any safety mode: rollback/resync restore
  // if_reg_pc from the checkpoint at Pipeline.scala:2114/2136 but would NOT
  // restore if_reg_pc_m4, breaking the lockstep invariant exactly on the cycle
  // the comparator/voter reads imem.addr. The flag targets the plain IMB/DualIMB
  // timing path, where if_reg_pc has a single writer (the PC-update enable).
  require(!(frontendMinus4FromReg && (enableCExtension || safetyMode != SafetyMode.None)),
    "frontendMinus4FromReg is not supported with enableCExtension or a safety mode")

  // The DMA option group adds three more region decodes to the same MMIO
  // priority chain (DMA-MEM / DMA-controller / DMA-test-source) plus a second,
  // DMA-mastered write path into it. Re-deriving those from the EX-stage
  // address would have to be argued arm by arm for no benefit -- they are
  // constant-false in every configuration this probe is measured on. Excluded
  // rather than reasoned about.
  require(!(dmemAddrFromAdder && (withDmaMem || withDmaController || withDmaTestSource)),
    "dmemAddrFromAdder is not supported with the DMA option group")

  require(!withDmaController || withDmaMem,
    "withDmaController requires withDmaMem")
  require(!withDmaTestSource || withDmaController,
    "withDmaTestSource requires withDmaController")
  require(!(withDmaController && testDmaArbContention),
    "testDmaArbContention is a stimulus-only mode, incompatible with withDmaController")
  require(dmaChannels >= 1 && dmaChannels <= 4,
    s"dmaChannels must be in 1..4, got $dmaChannels")
  require(dmaTestSourceCount >= 1 && dmaTestSourceCount <= 4,
    s"dmaTestSourceCount must be in 1..4, got $dmaTestSourceCount")
  require(!withDmaTestSource || dmaTestSourceCount <= dmaChannels,
    s"dmaTestSourceCount ($dmaTestSourceCount) must be <= dmaChannels ($dmaChannels)")
  require(!withSpiLoopback || withSPI,
    "withSpiLoopback requires withSPI")
  require(!withTessera || (tesseraRows >= 1 && tesseraCols >= 1 && tesseraCols <= 16),
    s"tessera geometry must be 1..n rows x 1..16 cols, got ${tesseraRows}x$tesseraCols")
  require(!withTessera || (tesseraMTile >= 2 && (tesseraMTile & (tesseraMTile - 1)) == 0),
    s"tesseraMTile must be a power of two >= 2, got $tesseraMTile")
  require(!tesseraBlockChecksum || tesseraAbft,
    "tesseraBlockChecksum requires tesseraAbft")
  require(!(withTessera && withDmaTestSource),
    "withTessera and withDmaTestSource both claim the DMA DREQ inputs")
  require(!withTessera || safetyMode == SafetyMode.None,
    "withTessera is not part of the FuSa comparison sphere (no DCLS/TMR config)")
  require(!withI2cLoopback || withI2C,
    "withI2cLoopback requires withI2C")
  require(!dynPredBranch || (bhtEntries > 0 && (bhtEntries & (bhtEntries - 1)) == 0),
    s"bhtEntries must be a power of 2, got $bhtEntries")
  require(fpDivStepsPerCycle == 1 || fpDivStepsPerCycle == 2,
    s"fpDivStepsPerCycle must be 1 or 2, got $fpDivStepsPerCycle")
  require(lockstepDelay >= 1,
    s"lockstepDelay must be >= 1, got $lockstepDelay")
  require(!safetyStoreGate || safetyMode != SafetyMode.None,
    "safetyStoreGate requires a redundant safetyMode (the gate is the " +
    "comparator's per-cycle verdict — there is nothing to gate on at None)")
  require(!withMemEcc || !enableDualIssue,
    "withMemEcc is implemented for the 32-bit InstructionMem only; the " +
    "64-bit dual-issue IMEM has no ECC variant yet")
  require(!safetyRollback || safetyMode == SafetyMode.DualLockstep,
    "safetyRollback (phase 3b) is the DCLS checkpoint/rollback path; it " +
    "requires safetyMode = DualLockstep")
  require(!safetyRollback || safetyStoreGate,
    "safetyRollback requires safetyStoreGate: a rollback must drop the " +
    "uncommitted stores of the discarded instructions, which is the store " +
    "gate's buffer-flush path (block 2)")
  require(!safetyRollback || !enableDualIssue,
    "safetyRollback is implemented for the single-issue core only (the " +
    "flop-based GPR snapshot/restore path); dual-issue is later work")
  require(!safetyRollback || safetyCkptPeriod >= 1,
    s"safetyCkptPeriod must be >= 1, got $safetyCkptPeriod")
  require(!safetyResync || safetyMode == SafetyMode.TripleVoting,
    "safetyResync (phase 3c) is the TMR majority re-sync path; it requires " +
    "safetyMode = TripleVoting (the voter is what makes a forward, " +
    "rollback-free repair possible — DCLS has no majority to copy from)")
  require(!safetyResync || !enableDualIssue,
    "safetyResync is implemented for the single-issue core only (it reuses " +
    "the flop-based GPR snapshot/restore datapath from phase 3b); dual-issue " +
    "is later work")
  require(!(safetyResync && safetyRollback),
    "safetyResync (TMR) and safetyRollback (DCLS) are mutually exclusive — " +
    "they are the recovery paths of two different safetyModes")
  require(!safetyRegfileScrub || safetyResync,
    "safetyRegfileScrub (cross-replica register-file scrub, STAGED-1) reuses the " +
    "per-replica gprMirror and the TMR resync classify/source-select datapath, both " +
    "of which ship only under safetyResync (⇒ TripleVoting). It is detection + " +
    "escalation folded into the existing resync trigger, not a freestanding mode.")
  require(!regfileScrubSelfCheck || safetyRegfileScrub,
    "regfileScrubSelfCheck (scrub-comparator walking-bit proof test, V-2 analogue) " +
    "proof-tests the Mem-vs-mirror comparator the scrub introduces, so it needs the " +
    "scrub itself (safetyRegfileScrub) present.")
  require(!regfileScrubSelfCheck || regfileScrubSelfCheckSweeps >= 2,
    "regfileScrubSelfCheckSweeps must be >= 2: N=1 would steal EVERY sweep for the " +
    "proof test and never scan for real faults (stActive always true).")
  require(!regfileScrubSelfCheckDefeat || regfileScrubSelfCheck,
    "regfileScrubSelfCheckDefeat (measurement-only stuck-comparator injection) only " +
    "makes sense with the self-check running to catch it.")
  require(!safetyRegfileEcc || safetyResync,
    "safetyRegfileEcc (per-replica register-file SECDED ECC, STAGE 1) is one arm of " +
    "the regfile-protection comparison matrix against safetyRegfileScrub (design memo " +
    "regfile_ecc_vs_scrub_comparison_design.md §3.1) and reuses the safetyResync " +
    "observability plumbing (SafetyCommitIO) for its correctable/uncorrectable event " +
    "export; like the scrub it requires safetyResync (=> TripleVoting).")
  require(!safetyResync || safetyResyncDebounce >= 1,
    s"safetyResyncDebounce must be >= 1, got $safetyResyncDebounce")
  require(!safetyResyncQuiesceAll || safetyResync,
    "safetyResyncQuiesceAll selects the QuiesceRestore variant of the TMR " +
    "re-sync; it requires safetyResync (it is a sub-flag selecting a strategy, " +
    "not a freestanding mode)")
  require(!safetyResyncInflight || safetyResync,
    "safetyResyncInflight selects the ForwardRepair in-flight pipeline-state copy " +
    "(Option 1); it requires safetyResync (it is a sub-flag, not a freestanding mode)")
  require(!(safetyResyncInflight && safetyResyncQuiesceAll),
    "safetyResyncInflight (ForwardRepair Δ=2 via in-flight copy) and " +
    "safetyResyncQuiesceAll (QuiesceRestore via all-core halt) are the two re-sync " +
    "strategies — mutually exclusive; QuiesceRestore reaches no-floor by halting, " +
    "ForwardRepair by copying in-flight state")
  require(!safetyMmioGate || safetyMode == SafetyMode.TripleVoting ||
          (safetyMode == SafetyMode.DualLockstep &&
           safetyMmioGateSet.subsetOf(MmioGateTarget.terminal)),
    "safetyMmioGate (MMIO egress commit gate) requires safetyMode = TripleVoting " +
    "(MASK: the 2-of-3 voted value commits, fail-operational) or DualLockstep " +
    "(BLOCK, FuSi O5: the maxLag-delayed primary slice commits only on a clean " +
    "same-cycle comparison, fail-safe — DCLS has no majority, so MASK is " +
    "information-theoretically impossible). The DCLS BLOCK arm is RESTRICTED to the " +
    "terminal register subset: FIFO-enqueue targets are ADDITIVE emits and the " +
    "DCLS-B3 rollback replays the checkpoint window, so a replayed gated enqueue " +
    "would double-emit (registers are overwrite-idempotent; queues are not). The " +
    "PLIC/MSIP/UART sinks are excluded not merely as unstaged: DCLS BLOCK drops on " +
    "EVERY divergence, so a dropped PLIC COMPLETE reproduces the persistent " +
    "IRQ-source-loss hazard the safetyEgressBlock x PlicCfg require forbids on TMR " +
    "(and a rollback replay double-executes the destructive CLAIM read); a dropped " +
    "MSIP self-IPI can WFI-deadlock. Extending the DCLS subset requires that " +
    "posture analysis, not just wiring.")
  require(!safetyMmioGateFifo || safetyMmioGate,
    "safetyMmioGateFifo (FIFO-enqueue deferred-commit prototype, UART THR) extends " +
    "the terminal MMIO egress gate and reuses its maxLag-delayed voted store slice; " +
    "it requires safetyMmioGate (⇒ TripleVoting)")
  require(!safetyMmioGateSet.contains(MmioGateTarget.SpiData) || withSPI,
    "MmioGateTarget.SpiData (SPI TX-FIFO deferred-commit) gates the SPI_DATA enqueue " +
    "egress — it requires withSPI so the SPI TX FIFO (spiTxFifo) is elaborated and the " +
    "deferred-commit driver has a consumer. (SpiData implies safetyMmioGate ⇒ TripleVoting.)")
  require(!safetyMmioGateSet.contains(MmioGateTarget.UartCfg) ||
          (safetyMmioGateSet.contains(MmioGateTarget.UartThr) &&
           safetyMmioGateSet.contains(MmioGateTarget.UartScr)),
    "MmioGateTarget.UartCfg (16550 config-register gate, O3) is only sound over the " +
    "FULLY voted UART write stream: the monolithic write port routes offset 0/1 by the " +
    "LIVE dlab = lcrReg(7), and a gated (maxLag-deferred) LCR write against a LIVE lead " +
    "offset-0/7 write arm breaks the DLAB-decode timeline and re-opens the lead/deferred " +
    "port-contention window. UartCfg therefore requires UartThr AND UartScr in the set " +
    "(readable design §3.2: re-route addr+data+wen together — a partial re-route is " +
    "wrong by construction).")
  require(!safetyMmioGateSet.contains(MmioGateTarget.I2cCmd) || withI2C,
    "MmioGateTarget.I2cCmd (I2C TX-FIFO deferred-commit) gates the I2C_CMD enqueue " +
    "egress — it requires withI2C so the I2C TX FIFO (i2cTxFifo) is elaborated and the " +
    "deferred-commit driver has a consumer. (I2cCmd implies safetyMmioGate ⇒ TripleVoting.)")
  require(safetyMmioFwdStatusSet.subsetOf(
      Set[MmioGateTarget](MmioGateTarget.UartThr, MmioGateTarget.SpiData, MmioGateTarget.I2cCmd)),
    "safetyMmioFwdStatusSet (O4 forwarded-status view) is defined only for the " +
    "FIFO-enqueue deferred-commit targets whose device status can go stale " +
    "(UartThr → LSR THRE/TEMT + THRE irq, SpiData → SPI_STATUS tx_ready/tx_empty, " +
    "I2cCmd → I2C_STATUS tx_ready/tx_empty). Register sinks (terminal/PLIC/MSIP/" +
    "UART config) have no occupancy status to forward.")
  require(safetyMmioFwdStatusSet.subsetOf(safetyMmioGateSet),
    "safetyMmioFwdStatusSet (O4 forwarded-status view) compensates the staleness " +
    "INTRODUCED by the deferred commit of the same target — each viewed target must " +
    "itself be in safetyMmioGateSet (an un-gated target's live enqueue keeps its " +
    "status exact; a view over it would be wrong). Transitively this pulls in " +
    "safetyMmioGate ⇒ TripleVoting and withSPI/withI2C where applicable.")
  require(!safetyVoterFi || safetyMode == SafetyMode.TripleVoting,
    "safetyVoterFi (voter/egress-mux FI force plane, measurement-only) targets " +
    "the TMR majority voter and its egress consumers; it requires safetyMode = " +
    "TripleVoting (there is no voted value to force in DCLS/None)")
  require(!safetyEgressFi || (safetyMode == SafetyMode.DualLockstep && safetyMmioGate),
    "safetyEgressFi (DCLS egress-branch FI force plane, measurement-only) targets " +
    "the post-fork MMIO egress branch of the DCLS BLOCK gate — the single-instance " +
    "combinational cone between the legsInj(0) fork and the gated destination " +
    "registers, which the xorAB comparator is structurally blind to (it compares " +
    "the fork NODE, not the branch after it). That branch exists only in the " +
    "DualLockstep arm, so the flag requires safetyMode = DualLockstep (the TMR " +
    "equivalent of this fault site is safetyVoterFi's votedEff/deviant planes), " +
    "AND it requires safetyMmioGate: without the gate the egress consumers " +
    "(dEn/dAct/dDat extraction, mmioGateBlockNow) do not elaborate and there is " +
    "nothing to force.")
  require(!safetyWalkRsGate || safetyResync,
    "safetyWalkRsGate (V-2a walk-window re-sync suppression) gates the re-sync " +
    "trigger during the walking-lane proof test; it requires safetyResync " +
    "(without the controller there is no trigger to gate — the walk is already " +
    "clean on non-resync configs)")
  require(!safetyWalkExt || safetyMode == SafetyMode.TripleVoting,
    "safetyWalkExt (V-2b leg-2 walk + deviant one-hot check) walks the third " +
    "TMR leg and checks the 3-bit deviant classify one-hot; it requires " +
    "safetyMode = TripleVoting (DCLS has neither a third leg nor a deviant " +
    "one-hot)")
  require(!safetyEgressCheck || safetyMmioGate,
    "safetyEgressCheck (V-2c egress-slice re-check) re-computes and compares " +
    "the vEn/vAct/vDat egress slices consumed by the MASK muxes/FIFO drivers; " +
    "it requires safetyMmioGate (without the gate those consumers do not " +
    "elaborate and there is nothing to check)")
  require(!safetyEgressCheck || safetyMode == SafetyMode.TripleVoting ||
          (safetyMode == SafetyMode.DualLockstep && safetyMmioGate &&
           safetyMmioGateSet.subsetOf(MmioGateTarget.terminal)),
    "safetyEgressCheck (egress-slice re-check) requires safetyMode = TripleVoting " +
    "(V-2c: recompute the 2-of-3 majority over the egress lanes with the " +
    "De-Morgan-dual form and compare against the votedEff slice — a VOTER " +
    "self-check) or DualLockstep with the O5 MMIO gate (egress re-check, O5 " +
    "follow-up (a): dual-source DWC — re-derive the egress slice from the " +
    "second channel legsInj(1) and compare against the committing " +
    "legsInj(0)-sourced copy at the point of consumption). Scope note on the " +
    "earlier TripleVoting-only rationale (\"DCLS has no voter to re-check — its " +
    "commit source is the primary's alignment delay line, whose per-cycle " +
    "verdict IS the xorAB comparison itself\"): that argument is correct for " +
    "faults AT OR BEFORE the legsInj(0) fork, where both branches see the " +
    "fault alike, and it is scoped to them — it is not an argument about the " +
    "cone AFTER the fork, where the xorAB compare and the egress extraction " +
    "are two separate branches of the same node. The blindness there is " +
    "MEASURED: 122/122 outcome-changing post-fork forces silent, " +
    "mismatch_ever = 0 in 276/276 (spike/mmio_dcls_block_verify/FINDINGS.md). " +
    "There is still no voter to re-check; there IS a second SOURCE to " +
    "re-derive from. The DCLS arm is RESTRICTED to the terminal register " +
    "subset like the O5 gate itself (transitively guaranteed by the " +
    "safetyMmioGate require above, kept explicit here).")
  require(!safetyEgressBlock || safetyEgressCheck,
    "safetyEgressBlock (V-2c commit-suppress option) blocks the gated egress " +
    "commit on a live slice disagreement; it requires safetyEgressCheck (the " +
    "disagreement signal is the check's output)")
  require(!(safetyEgressBlock && safetyMmioGateSet.contains(MmioGateTarget.PlicCfg)),
    "safetyEgressBlock and MmioGateTarget.PlicCfg do NOT compose (yet): a V-2c-blocked " +
    "commit permanently DROPS the gated write, and for a PLIC COMPLETE that leaves the " +
    "source claimed (the CLAIM happened by un-gated destructive READ; the completing " +
    "WRITE is the only thing that un-claims it) — persistent IRQ-source loss, a heavier " +
    "fail-safe consequence than a dropped/stale terminal-display write and one no " +
    "read-back software contract recovers automatically (FFI/DFA pass 2, " +
    "Doc/research/mmio_ffi_dfa_analysis.md; in-source note at the PLIC gate driver). " +
    "Forbidden until the dropped-COMPLETE posture is analysed/mitigated (e.g. SW " +
    "COMPLETE-retry contract keyed on the egressCheckSticky flag).")
  require(!safetyMmioDropCounter || (safetyMmioGate &&
          (safetyMode == SafetyMode.DualLockstep || safetyEgressBlock)),
    "safetyMmioDropCounter (SAFETY_MG drop counter) counts gated MMIO commits " +
    "suppressed by a veto path, so it requires the MMIO egress gate " +
    "(safetyMmioGateSet nonempty) AND at least one veto term to observe: the " +
    "DCLS BLOCK verdict (safetyMode = DualLockstep, mmioGateBlockNow) and/or " +
    "the V-2c egress veto (safetyEgressBlock). Pure TMR MASK never drops — " +
    "the voted value still commits (substitution, not suppression), so a " +
    "counter there would read 0 by construction and falsely suggest the " +
    "drop-observability gap is covered.")
  require(!(withDmaController && safetyMmioGate),
    "withDmaController and safetyMmioGate do NOT compose: the DMA-master MMIO write " +
    "decode (TopLevel.scala ~:1124) is a PARALLEL, UN-VOTED egress that writes the gated " +
    "peripherals (gpoValReg / sevenSegmentReg / simulation_end / ...) directly from " +
    "ctrl.io.mmioWdata with no if(!safetyMmioGate) guard and no voted slice — bypassing the " +
    "2-of-3 voted MASK. That is a low->high Freedom-From-Interference cascade from the " +
    "out-of-sphere DMA master into the safety output (Doc/research/mmio_ffi_dfa_analysis.md " +
    "§6). Forbidden until the DMA decode is routed through the voted slice or the DMA engine " +
    "is brought into the replication sphere. (Transitively covers safetyMmioGateFifo, which " +
    "requires safetyMmioGate above.)")
  // Sweep-Achsen-Invarianten (Option A: Prüfung im Case-Class-Rumpf, greift bei Konstruktion).
  require(!(enableCExtension && enableDualIssue),
    "TopParams: C-extension and dual-issue cannot be combined (see §8). " +
    "Got enableCExtension=true, enableDualIssue=true.")
  require(!(enableFExtension && !enableMExtension),
    "TopParams: F-extension requires M-extension in this generator. " +
    "Got enableFExtension=true, enableMExtension=false.")
}

/** Companion des Parameterschemas. Die benannten Konfigurationen liegen in Configs.scala
  * als `trait ConfigPresets` und werden hier eingemischt, damit `TopParams.IMB` /
  * `TopParams.all(...)` unverändert auflösen (ein Companion kann nicht in eine andere
  * Datei wandern). */
object TopParams extends ConfigPresets
