#!/usr/bin/env bash
set -euo pipefail
ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
echo "== Python =="
(cd "$ROOT_DIR/tracks/python" && python -m unittest)
echo "== Node.js =="
(cd "$ROOT_DIR/tracks/node" && node orderService.test.js)
echo "== Java =="
(cd "$ROOT_DIR/tracks/java" && rm -rf out && javac -d out src/main/java/com/example/copilot/*.java src/test/java/com/example/copilot/*.java && java -cp out com.example.copilot.OrderServiceTest)
if command -v dotnet >/dev/null 2>&1; then
  echo "== .NET =="
  (cd "$ROOT_DIR/tracks/dotnet" && dotnet run)
else
  echo "== .NET skipped: dotnet CLI not found =="
fi
