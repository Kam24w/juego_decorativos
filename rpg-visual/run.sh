#!/bin/bash
# ─────────────────────────────────────────────────────
#  RPG Hero Builder — Visual Edition
#  Build & run script for Linux / macOS
# ─────────────────────────────────────────────────────
set -e

SRC="src/main/java"
OUT="out"
RES="resources"
MAIN="com.rpg.Main"

echo "🧹 Cleaning..."
rm -rf "$OUT"; mkdir -p "$OUT"

echo "⚙  Compiling..."
find "$SRC" -name "*.java" > /tmp/sources.txt
javac -d "$OUT" -sourcepath "$SRC" @/tmp/sources.txt
rm /tmp/sources.txt

echo "🚀 Starting server..."
java -cp "$OUT:$RES" "$MAIN"
