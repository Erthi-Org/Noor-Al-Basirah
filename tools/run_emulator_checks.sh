#!/usr/bin/env bash
set -euo pipefail

collect_screenshots() {
    adb pull /data/local/tmp/erthi-screenshots screenshots ||
        echo "::warning::Optional emulator screenshots could not be collected"
}

trap collect_screenshots EXIT
adb shell mkdir -p /data/local/tmp/erthi-screenshots
gradle :app:connectedDebugAndroidTest \
    -Pandroid.testInstrumentationRunnerArguments.notClass=org.erthi.noor.ProcessRestartTest \
    --no-daemon --stacktrace
bash tools/check_process_restart.sh
