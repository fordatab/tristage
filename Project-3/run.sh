#!/usr/bin/env bash
set -euo pipefail

DIR=$(dirname "$(realpath "$0")")
JAR="$DIR/antlr-4.12.0-complete.jar"
GEN="$DIR/antlr_generated"
BUILD="$DIR/build"

# 1. (Re)generate the lexer & parser
java -Xmx500M -cp "$JAR" org.antlr.v4.Tool -package tiger.antlr -o "$GEN" "$DIR/tiger.g4"

# 2. Compile everything
mkdir -p "$BUILD"
javac -cp "$JAR" "$GEN"/*.java "$DIR"/tigerCLI.java -d "$BUILD"

# 3. Run on the provided file
java -cp "$JAR:$BUILD" tiger.cli.tigerCLI "$1"
