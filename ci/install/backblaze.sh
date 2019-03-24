#!/bin/bash
set -euo pipefail
IFS=$'\n\t'

sudo apt-get update
sudo apt-get install -y python virtualenv
rm -rf /tmp/b2-venv
virtualenv -p python2 /tmp/b2-venv
/tmp/b2-venv/bin/pip install b2

ci/b2 authorize-account "${B2_ACCOUNT_ID}" "${B2_APPLICATION_KEY}"
