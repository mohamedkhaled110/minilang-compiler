package tiny;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class CodeGenerator {
    private static final Pattern INT_PATTERN = Pattern.compile("-?\\d+");
    private static final Pattern FLOAT_PATTERN = Pattern.compile("-?\\d+\\.\\d*|-?\\.\\d+");

    public List<String> generate(List<String> tac) {
        List<String> asm = new ArrayList<>();
        for (String line : tac) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            if (trimmed.endsWith(":")) {
                asm.add("LABEL " + trimmed.substring(0, trimmed.length() - 1));
                continue;
            }
            if (trimmed.startsWith("label ")) {
                asm.add("LABEL " + trimmed.substring("label ".length()));
                continue;
            }
            if (trimmed.startsWith("goto ")) {
                asm.add("JMP " + trimmed.substring("goto ".length()));
                continue;
            }
            if (trimmed.startsWith("if ")) {
                String[] parts = trimmed.split("\\s+");
                String cond = parts[1];
                String label = parts[3];
                emitLoad(asm, cond);
                asm.add("JNZ " + label);
                continue;
            }
            if (trimmed.startsWith("param ")) {
                emitLoad(asm, trimmed.substring("param ".length()));
                continue;
            }
            if (trimmed.startsWith("print ")) {
                emitLoad(asm, trimmed.substring("print ".length()));
                asm.add("PRINT");
                continue;
            }
            if (trimmed.startsWith("read ")) {
                asm.add("READ " + trimmed.substring("read ".length()));
                continue;
            }
            if (trimmed.startsWith("return")) {
                String[] parts = trimmed.split("\\s+");
                if (parts.length > 1) {
                    emitLoad(asm, parts[1]);
                }
                asm.add("RET");
                continue;
            }
            if (trimmed.contains("= call ")) {
                String[] parts = trimmed.split("= call ");
                String target = parts[0].trim();
                String[] callParts = parts[1].split(",");
                String func = callParts[0].trim();
                String count = callParts[1].trim();
                asm.add("CALL " + func + " " + count);
                asm.add("STORE " + target);
                continue;
            }
            if (trimmed.contains(" = ")) {
                String[] parts = trimmed.split(" = ");
                String target = parts[0].trim();
                String rhs = parts[1].trim();
                handleAssignment(asm, target, rhs);
                continue;
            }
            asm.add("; " + trimmed);
        }
        asm.add("HALT");
        return asm;
    }

    private void handleAssignment(List<String> asm, String target, String rhs) {
        String trimmed = rhs.trim();
        if (isLiteral(trimmed)) {
            emitLoad(asm, trimmed);
            emitStore(asm, target);
            return;
        }
        String[] parts = trimmed.split("\\s+");
        if (parts.length == 2 && isUnaryOp(parts[0])) {
            emitLoad(asm, parts[1]);
            emitUnary(asm, parts[0]);
            emitStore(asm, target);
            return;
        }
        if (parts.length == 3 && isBinaryOp(parts[1])) {
            emitLoad(asm, parts[0]);
            emitLoad(asm, parts[2]);
            emitBinary(asm, parts[1]);
            emitStore(asm, target);
            return;
        }
        emitLoad(asm, trimmed);
        emitStore(asm, target);
    }

    private boolean isUnaryOp(String op) {
        return op.equals("!") || op.equals("-");
    }

    private boolean isBinaryOp(String op) {
        return switch (op) {
            case "+", "-", "*", "/", "%", "^", "==", "!=", "<", ">", "<=", ">=", "&&", "||" -> true;
            default -> false;
        };
    }

    private void emitLoad(List<String> asm, String operand) {
        if (isLiteral(operand)) {
            asm.add("PUSH " + operand);
        } else {
            asm.add("LOAD " + operand);
        }
    }

    private void emitStore(List<String> asm, String target) {
        asm.add("STORE " + target);
    }

    private void emitUnary(List<String> asm, String op) {
        switch (op) {
            case "!" -> asm.add("NOT");
            case "-" -> asm.add("NEG");
            default -> asm.add("; UNK_UNARY " + op);
        }
    }

    private void emitBinary(List<String> asm, String op) {
        switch (op) {
            case "+" -> asm.add("ADD");
            case "-" -> asm.add("SUB");
            case "*" -> asm.add("MUL");
            case "/" -> asm.add("DIV");
            case "%" -> asm.add("MOD");
            case "^" -> asm.add("POW");
            case "==" -> asm.add("CMP_EQ");
            case "!=" -> asm.add("CMP_NE");
            case "<" -> asm.add("CMP_LT");
            case ">" -> asm.add("CMP_GT");
            case "<=" -> asm.add("CMP_LE");
            case ">=" -> asm.add("CMP_GE");
            case "&&" -> asm.add("AND");
            case "||" -> asm.add("OR");
            default -> asm.add("; UNK_BIN " + op);
        }
    }

    private boolean isLiteral(String operand) {
        if (operand == null) {
            return false;
        }
        String trimmed = operand.trim();
        if (trimmed.equals("true") || trimmed.equals("false")) {
            return true;
        }
        if (trimmed.startsWith("\"") && trimmed.endsWith("\"")) {
            return true;
        }
        if (trimmed.startsWith("'") && trimmed.endsWith("'")) {
            return true;
        }
        return INT_PATTERN.matcher(trimmed).matches() || FLOAT_PATTERN.matcher(trimmed).matches();
    }
}
