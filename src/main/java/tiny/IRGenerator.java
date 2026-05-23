package tiny;

import tiny.ast.*;

import java.util.ArrayList;
import java.util.List;

public class IRGenerator implements ASTVisitor<String> {
    private final List<String> code = new ArrayList<>();
    private int tempCounter = 0;
    private int labelCounter = 0;

    public List<String> generate(ProgramNode program) {
        code.clear();
        tempCounter = 0;
        labelCounter = 0;
        program.accept(this);
        return new ArrayList<>(code);
    }

    @Override
    public String visitProgram(ProgramNode node) {
        for (ASTNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        return null;
    }

    @Override
    public String visitBlock(BlockNode node) {
        for (ASTNode stmt : node.getStatements()) {
            stmt.accept(this);
        }
        return null;
    }

    @Override
    public String visitVarDecl(VarDeclNode node) {
        if (node.getInitializer() != null) {
            String value = node.getInitializer().accept(this);
            emit(node.getName() + " = " + value);
        }
        return null;
    }

    @Override
    public String visitFunDecl(FunDeclNode node) {
        emit("label " + node.getName());
        node.getBody().accept(this);
        if (node.getReturnType() == Type.VOID) {
            emit("return");
        }
        return null;
    }

    @Override
    public String visitParam(ParamNode node) {
        return null;
    }

    @Override
    public String visitAssign(AssignNode node) {
        String value = node.getExpression().accept(this);
        if (node.getOp() != null) {
            String op = node.getOp().substring(0, 1);
            String left = extractTargetName(node.getTarget());
            String temp = newTemp();
            emit(temp + " = " + left + " " + op + " " + value);
            emitTargetAssign(node.getTarget(), temp);
        } else {
            emitTargetAssign(node.getTarget(), value);
        }
        return null;
    }

    @Override
    public String visitIf(IfNode node) {
        String endLabel = newLabel();

        String elseLabel = newLabel();
        String condition = node.getCondition().accept(this);
        emit("if " + condition + " goto " + elseLabel + "_then");
        emit("goto " + elseLabel);
        emit(elseLabel + "_then:");
        node.getThenBlock().accept(this);
        emit("goto " + endLabel);
        emit(elseLabel + ":");

        for (ElseIfNode elseIf : node.getElseIfs()) {
            String nextElse = newLabel();
            String cond = elseIf.getCondition().accept(this);
            emit("if " + cond + " goto " + nextElse + "_then");
            emit("goto " + nextElse);
            emit(nextElse + "_then:");
            elseIf.getBlock().accept(this);
            emit("goto " + endLabel);
            emit(nextElse + ":");
        }

        if (node.getElseBlock() != null) {
            node.getElseBlock().accept(this);
        }

        emit(endLabel + ":");
        return null;
    }

    @Override
    public String visitElseIf(ElseIfNode node) {
        return null;
    }

    @Override
    public String visitWhile(WhileNode node) {
        String startLabel = newLabel();
        String bodyLabel = newLabel();
        String endLabel = newLabel();

        emit(startLabel + ":");
        String condition = node.getCondition().accept(this);
        emit("if " + condition + " goto " + bodyLabel);
        emit("goto " + endLabel);
        emit(bodyLabel + ":");
        node.getBody().accept(this);
        emit("goto " + startLabel);
        emit(endLabel + ":");
        return null;
    }

    @Override
    public String visitRepeat(RepeatNode node) {
        String startLabel = newLabel();
        String endLabel = newLabel();
        emit(startLabel + ":");
        node.getBody().accept(this);
        String condition = node.getCondition().accept(this);
        emit("if " + condition + " goto " + endLabel);
        emit("goto " + startLabel);
        emit(endLabel + ":");
        return null;
    }

    @Override
    public String visitRead(ReadNode node) {
        emit("read " + node.getName());
        return null;
    }

    @Override
    public String visitWrite(WriteNode node) {
        String value = node.getExpression().accept(this);
        emit("print " + value);
        return null;
    }

    @Override
    public String visitReturn(ReturnNode node) {
        if (node.getExpression() != null) {
            String value = node.getExpression().accept(this);
            emit("return " + value);
        } else {
            emit("return");
        }
        return null;
    }

    @Override
    public String visitExpressionStatement(ExpressionStatementNode node) {
        node.getExpression().accept(this);
        return null;
    }

    @Override
    public String visitBinaryOp(BinaryOpNode node) {
        String left = node.getLeft().accept(this);
        String right = node.getRight().accept(this);
        String temp = newTemp();
        emit(temp + " = " + left + " " + node.getOp() + " " + right);
        return temp;
    }

    @Override
    public String visitUnaryOp(UnaryOpNode node) {
        String value = node.getExpression().accept(this);
        String temp = newTemp();
        emit(temp + " = " + node.getOp() + " " + value);
        return temp;
    }

    @Override
    public String visitLiteral(LiteralNode node) {
        return node.getValue();
    }

    @Override
    public String visitIdentifier(IdentifierNode node) {
        return node.getName();
    }

    @Override
    public String visitArrayAccess(ArrayAccessNode node) {
        String index = node.getIndex().accept(this);
        String temp = newTemp();
        emit(temp + " = " + node.getName() + "[" + index + "]");
        return temp;
    }

    @Override
    public String visitCall(CallNode node) {
        for (ExpressionNode arg : node.getArgs()) {
            emit("param " + arg.accept(this));
        }
        String temp = newTemp();
        emit(temp + " = call " + node.getName() + ", " + node.getArgs().size());
        return temp;
    }

    private String newTemp() {
        return "t" + (++tempCounter);
    }

    private String newLabel() {
        return "L" + (++labelCounter);
    }

    private void emit(String line) {
        code.add(line);
    }

    private String extractTargetName(ASTNode target) {
        if (target instanceof IdentifierNode id) {
            return id.getName();
        }
        if (target instanceof ArrayAccessNode arr) {
            String index = arr.getIndex().accept(this);
            return arr.getName() + "[" + index + "]";
        }
        return "<unknown>";
    }

    private void emitTargetAssign(ASTNode target, String value) {
        if (target instanceof IdentifierNode id) {
            emit(id.getName() + " = " + value);
        } else if (target instanceof ArrayAccessNode arr) {
            String index = arr.getIndex().accept(this);
            emit(arr.getName() + "[" + index + "] = " + value);
        }
    }
}

