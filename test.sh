#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p build
javac -Xlint:all -Werror -d build src/*.java tests/*.java
java -cp build JavaChecks
for mode in null large unicode cycle; do java -cp build JavaChecks "$mode"; done
java -cp build GenericBoundCheck
python3 tests/test_console.py
