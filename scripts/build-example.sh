#!/usr/bin/env bash
#
# Builds examples/temp-mail with the app's own builder.
#
# The build runs in a scratch copy of android/, so the app tree in this repository is not touched —
# not one file is added to it. The harness in examples/temp-mail/harness/ is copied into the scratch
# copy's test sources, the unit tests run there, and their output is copied back here.
#
#   ./scripts/build-example.sh
#
# Needs JAVA_HOME and ANDROID_HOME, like scripts/verify.sh --with-tests.
set -uo pipefail
cd "$(dirname "$0")/.." || exit 1

root=$PWD
example=$root/examples/temp-mail
if [ -z "${JAVA_HOME:-}" ] || [ -z "${ANDROID_HOME:-}" ]; then
  printf 'JAVA_HOME and ANDROID_HOME must be set\n' >&2
  exit 1
fi

work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT

printf '== copying android/ to %s\n' "$work/android"
tar -C "$root" --exclude='build' --exclude='.gradle' -cf - android | tar -C "$work" -xf -
# the exclude above also drops ai/m3ecanvas/build, which is source, not output
tar -C "$root/android" -cf - app/src/main/kotlin/ai/m3ecanvas/build | tar -C "$work/android" -xf -

printf '== adding the harness to the scratch copy\n'
cp "$example"/harness/*.kt "$work/android/app/src/test/kotlin/ai/m3ecanvas/"

printf '== building with the app builder\n'
(cd "$work/android" && ./gradlew --no-daemon --console=plain \
  :app:testDebugUnitTest --tests 'ai.m3ecanvas.TempMailBuildTest' --tests 'ai.m3ecanvas.TempMailShotsTest') || exit 1

out=$work/android/app/build/demo
printf '== copying the results back into examples/temp-mail\n'
cp "$out/temp-mail.apk" "$out/design.json" "$out/build.log" "$out/temp-mail-studio-project.zip" "$example/"
mkdir -p "$example/screens"
cp "$out"/*.png "$example/screens/"
(cd "$example" && sha256sum temp-mail.apk design.json temp-mail-studio-project.zip screens/*.png > SHA256SUMS)

printf '\n== %s\n' "$example"
ls -l "$example"
printf '\nThe APK is signed with a key made on the spot for this run, so a rebuild produces the same\n'
printf 'design and a different file hash. design.json and the pictures are reproducible.\n'
