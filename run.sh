#!/usr/bin/env bash
set -euo pipefail

KOTLIN_DIR="${KOTLIN_DIR:-$PWD/.kotlin}"
mkdir -p build

if command -v kotlinc >/dev/null 2>&1; then
    kotlinc src/Main.kt -include-runtime -d build/meal-planner.jar
else
    "$KOTLIN_DIR/kotlinc/bin/kotlinc" src/Main.kt -include-runtime -d build/meal-planner.jar
fi

java -jar build/meal-planner.jar
