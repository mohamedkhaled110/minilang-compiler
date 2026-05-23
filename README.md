# MiniLang Compiler

A Java and ANTLR compiler pipeline for a small teaching language (MiniLang).

## Overview

This project implements a full front end and a simple back end:

- Lexing and parsing with ANTLR 4
- AST construction from the parse tree
- Semantic analysis (scoped symbol table + type checking)
- Three-address code (TAC) generation
- Pseudo-assembly emission
- AST graph export to Graphviz .dot

## Requirements

- JDK 8+ (11+ recommended)
- Bash and curl
- Graphviz (optional, to render AST PNGs)

## Quick start

```bash
# 1. Make script executable
chmod +x build_and_run.sh

# 2. Build + run the compiler on the sample program
./build_and_run.sh

# 3. Run on your own file (place it in tests/ first)
./build_and_run.sh myfile
```

The script downloads ANTLR 4.13.1 if needed, generates the lexer/parser,
compiles all sources, then runs the full pipeline.

## Example

```minilang
int counter := 0;
int add(int a, int b)
{
	int result := a + b;
	return result;
}

counter += 2;
int total := add(counter, 3);
write total;
```

For the full sample, see tests/sample.ml.

## Outputs

Generated artifacts are written to output/:

- output/program.tac
- output/program.asm
- output/ast.dot

To render the AST:

```bash
dot -Tpng output/ast.dot -o output/ast.png
```

## Project layout

```
minilang-compiler/
├── src/main/antlr4/
│   └── MiniLang.g4            # Combined lexer + parser grammar
├── src/main/java/tiny/
│   ├── ASTBuilder.java        # Parse tree -> AST
│   ├── SemanticAnalyzer.java  # Scoped symbol table + type checks
│   ├── IRGenerator.java       # Three-address code (TAC)
│   ├── CodeGenerator.java     # Pseudo-assembly emitter
│   └── ASTDotGenerator.java   # Graphviz .dot export
├── src/main/java/tiny/ast/
│   └── (AST node classes)
├── src/main/java/tiny/gen/
│   └── MiniLangCompiler.java  # Main driver
├── tests/
│   └── sample.ml              # MiniLang sample program
├── build_and_run.sh           # One-shot build + run script
└── output/                    # TAC, ASM, AST dot outputs
```

## Language overview

- Types: int, float, bool, string, void
- Declarations: variables, arrays, functions
- Statements: assignment, if/elseif/else, while, repeat-until, read/write/print, return
- Expressions: arithmetic, boolean, relational, power, unary, calls, array access

## Notes

- build_and_run.sh downloads ANTLR into lib/ and generates sources into src/main/java/tiny/gen.
- The main entry point is tiny.gen.MiniLangCompiler.

## License

MIT. See LICENSE.

