# External tools (`extern/` is not in this repository)

This repository is a filtered copy of `/home/dsuser4/Desktop/Semesterprojekt` on the lab PC `dslabor4`. The `extern/` tree (about 4.5 GiB) was left out on purpose: it is a set of third-party checkouts and local virtualenvs that can be re-cloned, and GitHub rejects files over 100 MiB.

Paths below are as they existed on the lab PC on Friday 4 December 2026 (Europe/Berlin). Git timestamps from remotes are converted to Europe/Berlin.

## Layout on the lab PC

| Path | Size | What it is |
| --- | --- | --- |
| `extern/isaac-toolkit/` | 16 MiB | Trace analysis toolkit |
| `extern/ROT/` | 2.0 MiB | ARISE / custom-instruction generator (dirty working tree; see below) |
| `extern/riscv-isa-sim/` | 4.0 GiB | Spike (includes a local build) |
| `extern/riscv-pk/` | 4.8 MiB | Proxy kernel (`pk`) used with Spike |
| `extern/mgclient/` | 3.3 MiB | Memgraph C client |
| `extern/mgconsole/` | 20 MiB | Memgraph console |
| `extern/venv-isaac/` | 498 MiB | Local Python venv for isaac-toolkit (not a git repo) |
| `extern/requirements-isaac.lock.txt` | 4 KiB | Frozen pip packages for that venv |

## Exact checkouts

### isaac-toolkit

- Remote: https://github.com/tum-ei-eda/isaac-toolkit.git
- Branch: `main` (matches `origin/main`)
- Commit: `5e4a364b9704b895aa008dfd6b7dd15b17fdc3a7`
- Describe: `0.5.7-183-g5e4a364`
- Commit time: 12 November 2026, 09:41 Europe/Berlin
- Subject: Merge branch 'main' of github.com:tum-ei-eda/isaac-toolkit

### ROT (ARISE)

- Remote: https://github.com/AndHager/ROT.git
- Branch: `main` (matches `origin/main`)
- Commit: `2f5a4ddd61a93d9e45f3cf85836dc7fb7869cc89`
- Describe: `2f5a4dd-dirty`
- Commit time: 12 December 2025, 13:11 Europe/Berlin
- Subject: Added Example and llvm cdfg pass
- Local changes on the lab PC that were **not** copied (the whole `extern/` tree is omitted):
  - modified: `.env` (toolchain/Spike/`pk` paths only; no tokens)
  - modified: `llvm-pass-plugin/CMakeLists.txt`
  - modified: `src/generator.py`
  - untracked: `analysis/`

The ROT `.env` on the lab PC only sets `RISCV_TOOLCHAIN_PATH`, `RISCV_TOOLCHAIN_PATH_UNCHANGED`, `RISCV_TOOLCHAIN_PATH_CHANGED`, `RISCV_GCC_PATH`, `SPIKE`, and `PK`. It was excluded anyway because `.env` files are not committed.

### Spike (`riscv-isa-sim`)

- Remote: https://github.com/riscv-software-src/riscv-isa-sim.git
- Branch: `master` (matches `origin/master`)
- Commit: `41b3525938644fc517cbb7d7d6cd3f32394113b3`
- Describe: `dummy-tag-for-ci-storage-2147-g41b35259`
- Commit time: 13 November 2026, 01:07 Europe/Berlin
- Subject: Merge pull request #2545 from davidharrishmc/dh/misa-h-clear-mpv

Most of the 4.0 GiB is the local build, not the source checkout.

### riscv-pk

- Remote: https://github.com/riscv-software-src/riscv-pk.git
- Branch: `master` (matches `origin/master`)
- Commit: `9c61d29846d8521d9487a57739330f9682d5b542`
- Describe: `9c61d29`
- Commit time: 19 September 2025, 02:06 Europe/Berlin
- Subject: Misaligned fetch exception is not mandatorily delegable

### mgclient

- Remote: https://github.com/memgraph/mgclient.git
- Branch: `master` (matches `origin/master`)
- Commit: `cf8f787f69df7e59916ddba84e57b632bcc0e97d`
- Tag: `v1.8.0`
- Commit time: 22 July 2026, 13:57 Europe/Berlin
- Subject: bump to version 1.8.0 (#88)

### mgconsole

- Remote: https://github.com/memgraph/mgconsole.git
- Branch: `master` (matches `origin/master`)
- Commit: `526b940fd3d097ba2ccf76cf79ace0a4bc9bc6bd`
- Tag: `v1.7.3`
- Commit time: 19 November 2026, 12:42 Europe/Berlin
- Subject: show mgagent message on startup (#107)

## Other nested checkouts that *are* in this repository (source only, no `.git`)

These trees were copied as ordinary files so the repo is self-contained. Re-clone from the remotes below if you need git history.

### Embench (`Identifikations-Tool/benchmarks/embench-iot`)

- Remote: https://github.com/embench/embench-iot.git
- Branch: `master` (matches `origin/master`)
- Commit: `09c2ed8c3b7008c95d08b038de4a3f6dc103ed70`
- Commit time: 13 February 2026, 18:41 Europe/Berlin
- Subject: Remove CPU_MHZ references

### hu-riscV (`hardware/hu-riscV/hu_risc_v`)

- Remote (upstream template): https://github.com/chipsalliance/chisel-template.git
- Branch: `main` (matches `origin/main`)
- Commit: `23d6c30ab9d674d6dd6a69c326b90b0a3239b674`
- Describe: `v3.1.1-49-g23d6c30-dirty`
- Commit time: 30 January 2025, 01:13 Europe/Berlin
- The lab working tree had local edits (GCD samples removed, `Doc/`, `TopLevel.sv`, and a test added). Those working-tree files were copied; the nested `.git` directory was not.

## isaac-toolkit Python lockfile

Copied from `extern/requirements-isaac.lock.txt` on the lab PC:

```
brotli==1.2.1
capstone==5.0.9
certifi==2026.10.23
cffi==2.1.1
charset-normalizer==3.5.2
contourpy==1.4.0
cramjam==2.14.0
cssselect2==0.10.1
cycler==0.12.1
dacite==1.9.2
decomp_settings==0.0.10
fastparquet==2026.9.0
fonttools==4.68.0
fsspec==2026.9.0
gprof2dot==2025.4.14
humanize==4.17.0
idna==3.20
Jinja2==3.1.6
kiwisolver==1.5.1
leb128==1.0.9
lz4==4.4.5
mapfile_parser==2.13.2
MarkupSafe==3.0.4
matplotlib==3.11.2
narwhals==2.28.0
networkx==2.8.8
numpy==2.5.4
packaging==26.3
pandas==3.1.1
pillow==13.0.0
plotly==7.1.0
pyarrow==26.0.1
pycparser==3.12
pydyf==0.13.0
pyelftools==0.33
pyparsing==3.3.3
pyphen==0.18.1
python-dateutil==4.0.0
PyYAML==6.0.3
requests==2.34.2
semantic-version==2.10.0
setuptools==84.2.1
setuptools-rust==1.13.0
tabulate==0.10.0
tinycss2==1.5.1
tinyhtml5==2.1.0
tqdm==4.70.1
tzdata==2026.6
urllib3==2.8.0
weasyprint==70.0
webencodings==0.6.1
zopfli==0.4.3
zstandard==0.25.0
zstd==1.5.7.2
```
