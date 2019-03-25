#!/bin/bash
set -euo pipefail

source ci/utils.sh

commit="$(git rev-parse HEAD)"
commit_short="$(git rev-parse --short HEAD)"
branch="master"

index_path="/tmp/promotion-index.html"
echo "<!DOCTYPE html>" > "${index_path}"
echo "<p>Available artifacts for commit <a href=\"https://github.com/pietroalbini/todo/commit/${commit}\">${commit_short}</a>:</p>" >> "${index_path}"
echo "<ul>" >> "${index_path}"

for file in todo.jar; do
    path="/tmp/promotion-tmp/${file}"
    mkdir -p "$(dirname "${path}")"
    cmd ci/b2 download-file-by-name pietroalbini "todo/${commit}/${file}" "${path}"
    cmd ci/b2 upload-file pietroalbini "${path}" "todo/${branch}/${file}"
    echo "<li><a href=\"${file}\">${file}</a></li>" >> "${index_path}"
done

echo "</ul>" >> "${index_path}"
cmd ci/b2 upload-file pietroalbini "${index_path}" "todo/${branch}/index.html"
