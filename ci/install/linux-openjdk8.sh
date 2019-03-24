#!/bin/bash
set -euo pipefail
IFS=$'\n\t'

ci/install/backblaze.sh
ci/install/common.sh
