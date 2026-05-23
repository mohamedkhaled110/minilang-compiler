#!/usr/bin/env bash
set -e
ANTLR_VERSION="4.13.1"
ANTLR_JAR="antlr-${ANTLR_VERSION}-complete.jar"
LIB_DIR="lib"
GEN_DIR="src/main/java/tiny/gen"
SRC_PKG="src/main/java"
OUT_DIR="out"
GRAMMAR_DIR="src/main/antlr4"
GRAMMAR_FILE="MiniLang.g4"
TEST_FILE="${1:-sample}"
ML_INPUT="tests/${TEST_FILE}.ml"

mkdir -p "$LIB_DIR"
if [ ! -f "${LIB_DIR}/${ANTLR_JAR}" ]; then
    echo "[1/5] Downloading ANTLR ${ANTLR_VERSION}..."
    curl -L -o "${LIB_DIR}/${ANTLR_JAR}" "https://www.antlr.org/download/${ANTLR_JAR}"
else
    echo "[1/5] ANTLR jar already present. Skipping download."
fi

ANTLR_CP="${LIB_DIR}/${ANTLR_JAR}"

echo "[2/5] Running ANTLR code generation..."
mkdir -p "$GEN_DIR"
java -jar "$ANTLR_CP" -Dlanguage=Java -package tiny.gen -visitor -listener -Xexact-output-dir -o "$GEN_DIR" "${GRAMMAR_DIR}/${GRAMMAR_FILE}"
echo "      Generated files in ${GEN_DIR}/"

echo "[3/5] Compiling Java sources..."
mkdir -p "$OUT_DIR"
javac -cp "${ANTLR_CP}:${GEN_DIR}" -d "$OUT_DIR" $(find "$GEN_DIR" -name "*.java") $(find "$SRC_PKG" -name "*.java")
echo "      Compiled to ${OUT_DIR}/"

echo ""
echo "════════════════════════════════════════════════════"
echo "  MiniLang Compiler  (input: ${ML_INPUT})"
echo "════════════════════════════════════════════════════"
java -cp "${ANTLR_CP}:${OUT_DIR}" tiny.gen.MiniLangCompiler "$ML_INPUT"

echo ""
echo "[Done] MiniLang build + run complete."
