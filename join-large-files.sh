#!/usr/bin/env bash
# Reassemble files stored as <path>.part-aa, .part-ab, … and verify
# each result against the sibling <path>.sha256 sidecar.
set -euo pipefail

root=$(cd "$(dirname "$0")" && pwd)
cd "$root"

shopt -s nullglob

mapfile -d '' sidecars < <(find "$root" -type f -name '*.sha256' -print0 | sort -z)
if [[ ${#sidecars[@]} -eq 0 ]]; then
  echo "No *.sha256 sidecars found under $root" >&2
  exit 1
fi

ok=0
for sidecar in "${sidecars[@]}"; do
  dest=${sidecar%.sha256}
  parts=( "$dest".part-?? )
  if [[ ${#parts[@]} -eq 0 ]]; then
    echo "error: no parts found for $dest" >&2
    exit 1
  fi
  # sort so .part-aa, .part-ab, … are concatenated in order
  IFS=$'\n' parts=( $(printf '%s\n' "${parts[@]}" | sort) )
  echo "Joining ${#parts[@]} parts -> ${dest#"$root"/}"
  cat "${parts[@]}" > "$dest"
  expected=$(awk 'NF { print $1; exit }' "$sidecar")
  actual=$(sha256sum -- "$dest" | awk '{ print $1 }')
  if [[ "$actual" != "$expected" ]]; then
    echo "error: checksum mismatch for ${dest#"$root"/}" >&2
    echo "  expected $expected" >&2
    echo "  actual   $actual" >&2
    rm -f -- "$dest"
    exit 1
  fi
  echo "OK  ${dest#"$root"/}  ($actual)"
  ok=$((ok + 1))
done

echo "Reassembled and verified $ok file(s)."
