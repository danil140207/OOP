#!/usr/bin/env bash
set -e

SRC_DIR="src/main/java"
OUT_DIR="out"
DOC_DIR="docs"
JAR_FILE="heapsort.jar"

rm -rf "$OUT_DIR" "$DOC_DIR"
mkdir -p "$OUT_DIR" "$DOC_DIR"

echo "==> Компиляция"
javac -encoding UTF-8 -d "$OUT_DIR" $(find "$SRC_DIR" -name '*.java')

echo "==> Javadoc"
javadoc -encoding UTF-8 -d "$DOC_DIR" -Xdoclint:none -quiet \
    $(find "$SRC_DIR" -name '*.java')

echo "==> Сборка jar"
jar cfe "$JAR_FILE" heapsort.Main -C "$OUT_DIR" .

echo "==> Запуск"
java -jar "$JAR_FILE"

echo "Готово: $JAR_FILE, документация: $DOC_DIR/"