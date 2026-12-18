# About this copy

Private snapshot of the HU Berlin Semesterprojekt WS26/27 tree from the lab PC `dslabor4` (`/home/dsuser4/Desktop/Semesterprojekt`). Directory names under the repository root match the original paths relative to `Semesterprojekt/`.

Nothing on the lab PC was moved, renamed, edited, or placed under git. Only a temporary archive under `/home/dsuser4/` was created and then deleted.

## Included

| Path | In this copy | Notes |
| --- | --- | --- |
| `Identifikations-Tool/` | source, docs, reports, CSVs, Embench sources, `programme/*.elf`, traces | See data section below |
| `CLAUDE.md`, `README.md` | unchanged | |
| `docs/` | inside `Identifikations-Tool/docs/` (there is no top-level `docs/` folder) | |
| `hardware/` | RTL, software, docs, small prebuilt images, and software ELFs | Vivado build trees omitted |
| `fpga-demos/` | user HDL, constraints, block-design `.bd` and wrappers, SDK sources, vendor demo zips | Generated IP omitted |
| `archive/` | docs, results, scripts, compact embench trees, `alte-staende` snapshots, traces, isaac sessions | |
| `identifikation/` | removed on the lab PC by 11 December 2026; no longer in this copy | |

## Project data (added after the first import)

These were omitted from the first commit because of size, then added as data:

| Data | Size | How it is stored |
| --- | --- | --- |
| `Identifikations-Tool/traces/` (19 `*.trace.gz`) | 137.3 MiB | original paths |
| `archive/identifikation-2026-11-27/traces/` (39 regular files, plus the split spike trace) | 182.2 MiB | original paths, except the 149.83 MiB spike trace (see below) |
| `archive/identifikation-2026-11-27/sessions/` (367 isaac-toolkit session files) | 106.9 MiB | original paths |
| `Identifikations-Tool/programme/*.elf` (19 ELFs) | 0.71 MiB | original paths (`git add -f`; the tool's own `.gitignore` still lists `programme/` as generated) |
| Hardware / SDK ELFs (outside Vivado IP trees) | 0.15 MiB | original paths |
| `fpga-demos/demo/*.zip` (Nexys-Video-DMA 34.0 MiB, Keyboard 14 KiB, sw_demo 709 B) | 34.1 MiB | original paths |

`Identifikations-Tool/build/` was **not** added: it is a scons compile tree (`.o` files and rebuilt binaries), not unique experimental data. Rebuild it with the Identifikations-Tool.

### Files larger than 95 MiB

GitHub rejects blobs over 100 MiB. The one file above that limit is stored in 90 MiB parts plus a checksum sidecar:

- `archive/identifikation-2026-11-27/traces/matmult-int.spike.trace` (149.83 MiB, SHA-256 `afb59dfe8c862e591b814a0ea215c56f71bd64e86e5c2a1f3445be0b89239df6`)
- `archive/identifikation-2026-11-27/traces/matmult-int.spike.trace.part-aa` (90.00 MiB)
- `archive/identifikation-2026-11-27/traces/matmult-int.spike.trace.part-ab` (59.83 MiB)
- `archive/identifikation-2026-11-27/traces/matmult-int.spike.trace.sha256`

The original path is listed in `.gitignore` so a reassembled copy is not committed by accident.

To rebuild it, from the repository root:

```bash
./join-large-files.sh
```

The script concatenates every `<path>.part-aa`, `.part-ab`, … in order, writes `<path>`, and checks it against `<path>.sha256`. A mismatch deletes the incomplete file and exits with an error.

## Excluded

- `extern/` (4.5 GiB) — listed with versions in [EXTERN.md](EXTERN.md)
- `Identifikations-Tool/build/` (scons compile artifacts; regenerable)
- Virtualenvs: `archive/.../venv`, `venv-rot`, `hardware/SaCriS-V/venv`, `extern/venv-isaac`
- FPGA/Vivado build products: `hardware/*/vivado_proj/` (bitstreams, `.dcp`, runs), `.Xil/`, `fpga-demos` `ipshared/` and `bd/**/ip/` generated IP, `*.bit`
- `archive/identifikation-2026-11-27/src/` (duplicate Embench git clone; current sources are under `Identifikations-Tool/benchmarks/embench-iot`)
- `archive/reste-doppelte-repos/` (leftover object files and a partial Embench build)
- Nested `.git` directories (commit hashes are recorded in EXTERN.md)
- `.env` files (the only one was `extern/ROT/.env`, path settings only)

The original lab tree remains the working copy, including `extern/` and the unsplit traces.

## ARISE results (4 December 2026, later update)

ARISE is now part of the Identifikations-Tool pipeline (`idtool/arise.py`, `arise_helfer.py`, `familien.py`). Per-benchmark output for all 19 Embench programs lives at `Identifikations-Tool/ergebnisse/<benchmark>/arise/` (stdout, 32- and 48-bit CoreDSL, `*.etiss_asm`, `treffer.json`, `vergleich.md`). The earlier path `Identifikations-Tool/vergleich_arise/` was removed on the lab PC and is no longer in this copy. Converted Spike traces (`*_trace.txt`) were intermediate files and were not left on disk.

The 19 `Identifikations-Tool/traces/*.trace.gz` files were regenerated in the same run (same sizes as the previous snapshot, new content hashes). `programme/*.elf` were unchanged and were not recopied.

## Claude CLI and session logs

Lab Claude CLI logs from 4 December 2026 are under `logs/claude/2026-12-04/`, with a README describing sources and the secret scan. `~/.claude/.credentials.json` was not copied.

## Compiler profiles (11 December 2026)

`Identifikations-Tool/` was restructured. The former top-level `ergebnisse/`, `programme/`, and `traces/` now live per compiler profile under `Identifikations-Tool/profile/<profil>/` (`gcc1610`, `gcc1610zb`, `gcc1510`, `gcc1510zb`, `clang18`, `clang18zb`), with a cross-profile `profile/vergleich.csv`. Those old top-level folders, `docs/kandidaten_aha-mont64.md` (moved to `archive/identifikation-2026-11-27/kandidaten_aha-mont64_erste_handanalyse.md`), and the empty `identifikation/` placeholder were removed on the lab PC and are removed here.

The profile `programme/` and `traces/` folders are listed in `Identifikations-Tool/.gitignore` as generated output; they are included here with `git add -f`, as before. `einstellungen.json` (only `{"profil": "gcc1610"}`) is also included even though the tool's `.gitignore` calls it a personal profile choice.

Four backup archives from 11 December were added under `archive/alte-staende/` (largest 6.06 MiB). No project file exceeds 95 MiB except the already split `matmult-int.spike.trace`.

Lab Claude CLI logs from 11 December are under `logs/claude/2026-12-11/`.
