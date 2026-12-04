# About this copy

Private snapshot of the HU Berlin Semesterprojekt WS26/27 tree from the lab PC `dslabor4` (`/home/dsuser4/Desktop/Semesterprojekt`). Directory names under the repository root match the original paths relative to `Semesterprojekt/`.

Nothing on the lab PC was moved, renamed, edited, or placed under git. Only a temporary archive under `/home/dsuser4/` was created and then deleted.

## Included

| Path | In this copy | Notes |
| --- | --- | --- |
| `Identifikations-Tool/` | source, docs, reports, small CSVs, Embench sources, `programme/build_info.txt` | About 30.3 MiB |
| `CLAUDE.md`, `README.md` | unchanged | |
| `docs/` | inside `Identifikations-Tool/docs/` (there is no top-level `docs/` folder) | |
| `hardware/` | RTL, software, docs, small prebuilt `.bin`/`.dts` | Build trees omitted |
| `fpga-demos/` | user HDL, constraints, block-design `.bd` and wrappers, SDK sources | Generated IP and vendor zips omitted |
| `archive/` | `aufgaben_docs`, `results`, scripts, compact `embench` board-support trees, `alte-staende` snapshots | See exclusions below |
| `identifikation/` | empty placeholder `identifikation/traces/rv32/` | A `.gitkeep` was added so git keeps the directory |

Uncompressed payload is about 39 MiB (974 original files plus `.gitignore`, `EXTERN.md`, `REPO-COPY.md`, and the `.gitkeep`).

## Excluded

- `extern/` (4.5 GiB) — listed with versions in [EXTERN.md](EXTERN.md)
- Traces: `Identifikations-Tool/traces/*.trace.gz` (142 MiB), `archive/identifikation-2026-11-27/traces/` (183 MiB, including a 150 MiB `matmult-int.spike.trace`), `*.isaac.log`
- isaac-toolkit sessions: `archive/identifikation-2026-11-27/sessions/` (109 MiB)
- ELFs and tool build outputs: `Identifikations-Tool/programme/*.elf`, `Identifikations-Tool/build/`, `*.o`, `*.class`
- Virtualenvs: `archive/.../venv`, `venv-rot`, `hardware/SaCriS-V/venv`, `extern/venv-isaac`
- FPGA/Vivado build products: `hardware/*/vivado_proj/` (bitstreams, `.dcp`, runs), `.Xil/`, `fpga-demos` `ipshared/` and `bd/**/ip/` generated IP, `*.bit`, `fpga-demos/**/*.zip` (the 34 MiB Nexys-Video-DMA vendor zip)
- `archive/identifikation-2026-11-27/src/` (duplicate Embench git clone; current sources are under `Identifikations-Tool/benchmarks/embench-iot`)
- `archive/reste-doppelte-repos/` (leftover object files and a partial Embench build)
- Nested `.git` directories (commit hashes are recorded in EXTERN.md)
- Files larger than 50 MiB
- `.env` files (the only one was `extern/ROT/.env`, path settings only)

The original lab tree remains the working copy, including `extern/` and the traces.
