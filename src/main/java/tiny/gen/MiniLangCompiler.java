package tiny.gen;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import tiny.ASTBuilder;
import tiny.ASTDotGenerator;
import tiny.CodeGenerator;
import tiny.IRGenerator;
import tiny.SemanticAnalyzer;
import tiny.SemanticError;
import tiny.ast.ProgramNode;
import tiny.gen.MiniLangLexer;
import tiny.gen.MiniLangParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MiniLangCompiler {

    public static void main(String[] args) throws IOException {
        String sourcePath = args.length > 0 ? args[0] : "tests/sample.ml";
        String source = Files.readString(Path.of(sourcePath));
        System.out.println("=== MiniLang Compiler ===");
        System.out.println("Source: " + sourcePath + "\n");

        // Phase 0: Lex + Parse
        CharStream input = CharStreams.fromString(source);
        MiniLangLexer lexer = new MiniLangLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MiniLangParser parser = new MiniLangParser(tokens);

        List<String> syntaxErrors = new ArrayList<>();
        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                    int line, int charPositionInLine, String msg, RecognitionException e) {
                syntaxErrors.add(String.format("[SYNTAX ERROR] Line %d:%d - %s", line, charPositionInLine, msg));
            }
        });

        ParseTree tree = parser.program();
        if (!syntaxErrors.isEmpty()) {
            System.out.println("Phase 0: Syntax Analysis");
            syntaxErrors.forEach(System.out::println);
            System.out.println("\nCompilation halted due to syntax errors.");
            return;
        }
        System.out.println("Phase 0: Syntax Analysis - OK\n");

        // Phase 1: AST Construction
        ASTBuilder builder = new ASTBuilder();
        ProgramNode program = (ProgramNode) builder.visit(tree);
        System.out.println("Phase 1: AST Construction - OK");

        // Phase 2: Semantic Analysis
        SemanticAnalyzer analyzer = new SemanticAnalyzer();
        List<SemanticError> semanticErrors = analyzer.analyze(program);
        if (!semanticErrors.isEmpty()) {
            System.out.println("Phase 2: Semantic Analysis - Errors found");
            semanticErrors.forEach(err -> System.out.println(err.toString()));
            System.out.println("\nCompilation halted due to semantic errors.");
            return;
        }
        System.out.println("Phase 2: Semantic Analysis - OK\n");

        // Phase 3: IR Generation
        IRGenerator irGenerator = new IRGenerator();
        List<String> tac = irGenerator.generate(program);
        System.out.println("Phase 3: Three-Address Code");
        tac.forEach(System.out::println);

        // Phase 4: Machine Code Generation
        CodeGenerator codeGenerator = new CodeGenerator();
        List<String> asm = codeGenerator.generate(tac);
        System.out.println("\nPhase 4: Assembly Output");
        asm.forEach(System.out::println);

        // Phase 5: AST Visualization
        ASTDotGenerator dotGenerator = new ASTDotGenerator();
        Path outputDir = Path.of("output");
        Files.createDirectories(outputDir);
        Path tacPath = outputDir.resolve("program.tac");
        Path asmPath = outputDir.resolve("program.asm");
        Path dotPath = outputDir.resolve("ast.dot");

        Files.write(tacPath, tac);
        Files.write(asmPath, asm);
        dotGenerator.writeDot(program, dotPath);

        System.out.println("\nPhase 5: AST .dot written to " + dotPath);
        System.out.println("Phase 6: Outputs written to " + outputDir.toAbsolutePath());
    }
}
