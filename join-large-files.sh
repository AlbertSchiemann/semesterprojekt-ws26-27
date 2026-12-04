#!/usr/bin/env bash
# Reassemble files stored as <path>.part-aa, .part-ab, ... and verify
# each result against the sibling <path>.sha256 sidecar.
#
# Compatible with Bash 3.2 (macOS /bin/bash) and Bash 4+ (Linux).
# Uses sha256sum when present, otherwise shasum -a 256.
set -euo pipefail

root=$(cd "$(dirname "$0")" && pwd)
cd "$root"

shopt -s nullglob

sha256_of() {
  if command -v sha256sum >/dev/null 2>&1; then
    sha256sum -- "$1" | awk '{ print $1 }'
  elif command -v shasum >/dev/null 2>&1; then
    shasum -a 256 -- "$1" | awk '{ print $1 }'
  else
    echo "error: need sha256sum or shasum" >&2
    return 1
  fi
}

relpath() {
  case "$1" in
    "$root"/*) printf '%s\n' "${1#"$root"/}" ;;
    *) printf '%s\n' "$1" ;;
  esac
}

# Collect sidecar paths (no mapfile, no sort -z).
sidecar_list=$(find "$root" -type f -name '*.sha256' | LC_ALL=C sort)
if [ -z "$sidecar_list" ]; then
  echo "No *.sha256 sidecars found under $root" >&2
  exit 1
fi

ok=0
# Use a here-doc so the loop is not in a pipeline subshell (Bash 3.2).
while IFS= read -r sidecar || [ -n "$sidecar" ]; do
  [ -n "$sidecar" ] || continue
  dest=${sidecar%.sha256}
  parts=( "$dest".part-?? )
  if [ ${#parts[@]} -eq 0 ]; then
    echo "error: no parts found for $(relpath "$dest")" >&2
    exit 1
  fi
  # Sort so .part-aa, .part-ab, ... are concatenated in order.
  parts_sorted=$(printf '%s\n' "${parts[@]}" | LC_ALL=C sort)
  parts=()
  while IFS= read -r part || [ -n "$part" ]; do
    [ -n "$part" ] || continue
    parts[${#parts[@]}]=$part
  done <<PARTS
$parts_sorted
PARTS
  echo "Joining ${#parts[@]} parts -> $(relpath "$dest")"
  cat "${parts[@]}" > "$dest"
  expected=$(awk 'NF { print $1; exit }' "$sidecar")
  actual=$(sha256_of "$dest")
  if [ "$actual" != "$expected" ]; then
    echo "error: checksum mismatch for $(relpath "$dest")" >&2
    echo "  expected $expected" >&2
    echo "  actual   $actual" >&2
    rm -f -- "$dest"
    exit 1
  fi
  echo "OK  $(relpath "$dest")  ($actual)"
  ok=$((ok + 1))
done <<SIDECARS
$sidecar_list
SIDECARS

echo "Reassembled and verified $ok file(s)."
