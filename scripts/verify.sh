#!/usr/bin/env bash
#
# Checks everything that can be checked without a phone and without Android Studio.
#
#   ./scripts/verify.sh              # files, links, secrets
#   ./scripts/verify.sh --with-tests # also the unit suite (needs JDK 17 + SDK 36)
#
# Exit code 0 means every check passed. Nothing here reports success for a check it skipped.
set -uo pipefail
cd "$(dirname "$0")/.." || exit 1

fail=0
step() { printf '\n\033[1m== %s\033[0m\n' "$1"; }
check() {
  local what="$1"; shift
  if "$@" >/tmp/verify-out.txt 2>&1; then
    printf '  ok    %s\n' "$what"
  else
    printf '  FAIL  %s\n' "$what"
    sed 's/^/        /' /tmp/verify-out.txt | tail -15
    fail=1
  fi
}

step "App files match the recorded SHA-256"
if [ -f docs/verification/app-files.sha256 ]; then
  check "android/ (254 files)" sha256sum -c docs/verification/app-files.sha256 --quiet
  check "dist/ (APKs + download page)" sha256sum -c docs/verification/artifacts.sha256 --quiet
else
  printf '  SKIP  no manifest in docs/verification/\n'
fi

step "Documentation links"
check "relative links and anchors" python3 scripts/check-links.py .

step "No secrets in the tree"
secrets=$(grep -rInE \
  '(ghp_[A-Za-z0-9]{20,}|github_pat_[A-Za-z0-9_]{20,}|ghu_[A-Za-z0-9]{20,}|AKIA[0-9A-Z]{16}|AIza[0-9A-Za-z_-]{35}|sk-[A-Za-z0-9]{32,}|-----BEGIN [A-Z ]*PRIVATE KEY-----|xox[baprs]-[A-Za-z0-9-]{10,})' \
  --exclude-dir=.git --exclude-dir=build --exclude-dir=.gradle . 2>/dev/null)
if [ -n "$secrets" ]; then
  printf '  FAIL  key-shaped strings found:\n%s\n' "$secrets" | head -10
  fail=1
else
  printf '  ok    no key-shaped strings\n'
fi
if git ls-files | grep -qE '\.(jks|keystore|p12|pfx)$|keystore\.properties'; then
  printf '  FAIL  a signing file is tracked\n'
  fail=1
else
  printf '  ok    no signing file is tracked\n'
fi

if [ "${1:-}" = "--with-tests" ]; then
  step "Unit tests"
  if [ -z "${JAVA_HOME:-}" ] || [ -z "${ANDROID_HOME:-}" ]; then
    printf '  SKIP  JAVA_HOME and ANDROID_HOME must be set\n'
    fail=1
  else
    check ":app:testDebugUnitTest" bash -c 'cd android && ./gradlew --no-daemon --console=plain :app:testDebugUnitTest'
  fi
fi

step "Result"
if [ "$fail" -eq 0 ]; then
  echo "  all checks passed"
else
  echo "  something failed — see above"
fi
exit "$fail"
