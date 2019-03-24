#!/bin/bash
set -euo pipefail
IFS=$'\n\t'

ci/run/common.sh

source ci/utils.sh

cmd ./gradlew jar
cmd ci/b2 upload-file pietroalbini build/libs/todo.jar todo/$(git rev-parse HEAD)/todo.jar
