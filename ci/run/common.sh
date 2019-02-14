#!/bin/bash
set -euo pipefail
IFS=$'\n\t'

cmd() {
    echo ">>> running $@"
    $@
    echo ">>> command exited with status $?"
}

cmd java -version
cmd ./gradlew build
cmd ./gradlew test
