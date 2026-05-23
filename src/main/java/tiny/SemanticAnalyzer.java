package tiny;

import tiny.ast.*;

import java.util.ArrayList;
import java.util.List;

public class SemanticAnalyzer implements ASTVisitor<Void> {
    private final SymbolTable symbols = new SymbolTable();
    private final List<SemanticError> errors = new ArrayList<>();
    private Type currentReturnType = null;

    public List<SemanticError> analyze(ProgramNode program) {
        symbols.enterScope();
        predeclareFunctions(program);
        program.accept(this);
        symbols.exitScope();
        return errors;
    }

    private void predeclareFunctions(ProgramNode program) {
        for (ASTNode node : program.getDeclarations()) {
            if (node instanceof FunDeclNode fun) {
                if (!symbols.declare(fun.getName(), new SymbolInfo(fun.getName(), fun.getReturnType(),
                        fun.getParams().stream().map(ParamNode::getTypeRef).toList()))) {
                    errors.add(new SemanticError(fun.getLine(), fun.getColumn(),
                            "Function redeclared: " + fun.getName()));
                }
            }
        }
    }

    @Override
    public Void visitProgram(ProgramNode node) {
        for (ASTNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        return null;
    }

    @Override
    public Void visitBlock(BlockNode node) {
        symbols.enterScope();
        for (ASTNode stmt : node.getStatements()) {
            stmt.accept(this);
        }
        symbols.exitScope();
        return null;
    }

    @Override
    public Void visitVarDecl(VarDeclNode node) {
        if (symbols.isDeclaredInCurrentScope(node.getName())) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "Variable redeclared: " + node.getName()));
            return null;
        }
        symbols.declare(node.getName(), new SymbolInfo(node.getName(), node.getTypeRef()));
        node.setType(node.getTypeRef().getBase());
        if (node.getInitializer() != null) {
            Type initType = evaluate(node.getInitializer());
            if (!isAssignable(node.getTypeRef().getBase(), initType)) {
                errors.add(new SemanticError(node.getLine(), node.getColumn(),
                        "Type mismatch in initializer for " + node.getName() + ": expected "
                                + node.getTypeRef().getBase() + " but found " + initType));
            }
        }
        return null;
    }

    @Override
    public Void visitFunDecl(FunDeclNode node) {
        symbols.enterScope();
        Type previousReturn = currentReturnType;
        currentReturnType = node.getReturnType();

        for (ParamNode param : node.getParams()) {
            if (!symbols.declare(param.getName(), new SymbolInfo(param.getName(), param.getTypeRef()))) {
                errors.add(new SemanticError(param.getLine(), param.getColumn(),
                        "Parameter redeclared: " + param.getName()));
            }
        }

        node.getBody().accept(this);

        currentReturnType = previousReturn;
        symbols.exitScope();
        return null;
    }

    @Override
    public Void visitParam(ParamNode node) {
        return null;
    }

    @Override
    public Void visitAssign(AssignNode node) {
        Type targetType = resolveTargetType(node.getTarget());
        Type exprType = evaluate(node.getExpression());

        if (node.getOp() != null) {
            if (!targetType.isNumeric() || !exprType.isNumeric()) {
                errors.add(new SemanticError(node.getLine(), node.getColumn(),
                        "Compound assignment requires numeric types"));
            }
        }

        if (!isAssignable(targetType, exprType)) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "Type mismatch in assignment: expected " + targetType + " but found " + exprType));
        }
        return null;
    }

    @Override
    public Void visitIf(IfNode node) {
        Type condType = evaluate(node.getCondition());
        if (condType != Type.BOOL) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "If condition must be bool"));
        }
        node.getThenBlock().accept(this);
        for (ElseIfNode elseIf : node.getElseIfs()) {
            elseIf.accept(this);
        }
        if (node.getElseBlock() != null) {
            node.getElseBlock().accept(this);
        }
        return null;
    }

    @Override
    public Void visitElseIf(ElseIfNode node) {
        Type condType = evaluate(node.getCondition());
        if (condType != Type.BOOL) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "Else-if condition must be bool"));
        }
        node.getBlock().accept(this);
        return null;
    }

    @Override
    public Void visitWhile(WhileNode node) {
        Type condType = evaluate(node.getCondition());
        if (condType != Type.BOOL) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "While condition must be bool"));
        }
        node.getBody().accept(this);
        return null;
    }

    @Override
    public Void visitRepeat(RepeatNode node) {
        node.getBody().accept(this);
        Type condType = evaluate(node.getCondition());
        if (condType != Type.BOOL) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "Repeat-until condition must be bool"));
        }
        return null;
    }

    @Override
    public Void visitRead(ReadNode node) {
        SymbolInfo info = symbols.lookup(node.getName());
        if (info == null || info.isFunction()) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "Undeclared variable: " + node.getName()));
        }
        return null;
    }

    @Override
    public Void visitWrite(WriteNode node) {
        evaluate(node.getExpression());
        return null;
    }

    @Override
    public Void visitReturn(ReturnNode node) {
        if (currentReturnType == null) {
            errors.add(new SemanticError(node.getLine(), node.getColumn(),
                    "Return statement outside of function"));
            return null;
        }
        if (node.getExpression() == null) {
            if (currentReturnType != Type.VOID) {
                errors.add(new SemanticError(node.getLine(), node.getColumn(),
                        "Non-void function must return a value"));
            }
        } else {
            Type exprType = evaluate(node.getExpression());
            if (!isAssignable(currentReturnType, exprType)) {
                errors.add(new SemanticError(node.getLine(), node.getColumn(),
                        "Return type mismatch: expected " + currentReturnType + " but found " + exprType));
            }
        }
        return null;
    }

    @Override
    public Void visitExpressionStatement(ExpressionStatementNode node) {
        evaluate(node.getExpression());
        return null;
    }

    @Override
    public Void visitBinaryOp(BinaryOpNode node) {
        return null;
    }

    @Override
    public Void visitUnaryOp(UnaryOpNode node) {
        return null;
    }

    @Override
    public Void visitLiteral(LiteralNode node) {
        return null;
    }

    @Override
    public Void visitIdentifier(IdentifierNode node) {
        return null;
    }

    @Override
    public Void visitArrayAccess(ArrayAccessNode node) {
        return null;
    }

    @Override
    public Void visitCall(CallNode node) {
        return null;
    }

    private Type resolveTargetType(ASTNode target) {
        if (target instanceof IdentifierNode id) {
            SymbolInfo info = symbols.lookup(id.getName());
            if (info == null || info.isFunction()) {
                errors.add(new SemanticError(id.getLine(), id.getColumn(),
                        "Undeclared variable: " + id.getName()));
                return Type.ERROR;
            }
            return info.getTypeRef().getBase();
        }
        if (target instanceof ArrayAccessNode arrayAccess) {
            SymbolInfo info = symbols.lookup(arrayAccess.getName());
            if (info == null || info.isFunction()) {
                errors.add(new SemanticError(arrayAccess.getLine(), arrayAccess.getColumn(),
                        "Undeclared array: " + arrayAccess.getName()));
                return Type.ERROR;
            }
            if (!info.getTypeRef().isArray()) {
                errors.add(new SemanticError(arrayAccess.getLine(), arrayAccess.getColumn(),
                        "Not an array: " + arrayAccess.getName()));
            }
            Type indexType = evaluate(arrayAccess.getIndex());
            if (indexType != Type.INT) {
                errors.add(new SemanticError(arrayAccess.getLine(), arrayAccess.getColumn(),
                        "Array index must be int"));
            }
            return info.getTypeRef().getBase();
        }
        return Type.ERROR;
    }

    private Type evaluate(ExpressionNode expr) {
        if (expr instanceof LiteralNode literal) {
            return literal.getLiteralType();
        }
        if (expr instanceof IdentifierNode id) {
            SymbolInfo info = symbols.lookup(id.getName());
            if (info == null || info.isFunction()) {
                errors.add(new SemanticError(id.getLine(), id.getColumn(),
                        "Undeclared variable: " + id.getName()));
                expr.setType(Type.ERROR);
                return Type.ERROR;
            }
            Type type = info.getTypeRef().getBase();
            expr.setType(type);
            return type;
        }
        if (expr instanceof ArrayAccessNode access) {
            SymbolInfo info = symbols.lookup(access.getName());
            if (info == null || info.isFunction()) {
                errors.add(new SemanticError(access.getLine(), access.getColumn(),
                        "Undeclared array: " + access.getName()));
                expr.setType(Type.ERROR);
                return Type.ERROR;
            }
            if (!info.getTypeRef().isArray()) {
                errors.add(new SemanticError(access.getLine(), access.getColumn(),
                        "Not an array: " + access.getName()));
            }
            Type indexType = evaluate(access.getIndex());
            if (indexType != Type.INT) {
                errors.add(new SemanticError(access.getLine(), access.getColumn(),
                        "Array index must be int"));
            }
            Type type = info.getTypeRef().getBase();
            expr.setType(type);
            return type;
        }
        if (expr instanceof CallNode call) {
            SymbolInfo info = symbols.lookup(call.getName());
            if (info == null || !info.isFunction()) {
                errors.add(new SemanticError(call.getLine(), call.getColumn(),
                        "Undeclared function: " + call.getName()));
                expr.setType(Type.ERROR);
                return Type.ERROR;
            }
            if (info.getParamTypes().size() != call.getArgs().size()) {
                errors.add(new SemanticError(call.getLine(), call.getColumn(),
                        "Argument count mismatch for " + call.getName()));
            }
            int count = Math.min(info.getParamTypes().size(), call.getArgs().size());
            for (int i = 0; i < count; i++) {
                Type argType = evaluate(call.getArgs().get(i));
                Type expected = info.getParamTypes().get(i).getBase();
                if (!isAssignable(expected, argType)) {
                    errors.add(new SemanticError(call.getLine(), call.getColumn(),
                            "Argument type mismatch for " + call.getName() + " at position " + (i + 1)));
                }
            }
            expr.setType(info.getReturnType());
            return info.getReturnType();
        }
        if (expr instanceof UnaryOpNode unary) {
            Type valueType = evaluate(unary.getExpression());
            Type resultType = switch (unary.getOp()) {
                case "!" -> valueType == Type.BOOL ? Type.BOOL : Type.ERROR;
                case "-" -> valueType.isNumeric() ? valueType : Type.ERROR;
                default -> Type.ERROR;
            };
            if (resultType == Type.ERROR) {
                errors.add(new SemanticError(unary.getLine(), unary.getColumn(),
                        "Invalid unary operation " + unary.getOp() + " on " + valueType));
            }
            unary.setType(resultType);
            return resultType;
        }
        if (expr instanceof BinaryOpNode binary) {
            Type left = evaluate(binary.getLeft());
            Type right = evaluate(binary.getRight());
            String op = binary.getOp();
            Type result = Type.ERROR;

            if (op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/") || op.equals("%") || op.equals("^")) {
                if (left.isNumeric() && right.isNumeric()) {
                    result = (left == Type.FLOAT || right == Type.FLOAT) ? Type.FLOAT : Type.INT;
                }
            } else if (op.equals("&&") || op.equals("||")) {
                if (left == Type.BOOL && right == Type.BOOL) {
                    result = Type.BOOL;
                }
            } else if (op.equals("==") || op.equals("!=")) {
                if ((left.isNumeric() && right.isNumeric()) || left == right) {
                    result = Type.BOOL;
                }
            } else if (op.equals("<") || op.equals(">") || op.equals("<=") || op.equals(">=")) {
                if (left.isNumeric() && right.isNumeric()) {
                    result = Type.BOOL;
                }
            }

            if (result == Type.ERROR) {
                errors.add(new SemanticError(binary.getLine(), binary.getColumn(),
                        "Invalid binary operation " + op + " between " + left + " and " + right));
            }
            binary.setType(result);
            return result;
        }
        expr.setType(Type.ERROR);
        return Type.ERROR;
    }

    private boolean isAssignable(Type target, Type value) {
        if (target == Type.ERROR || value == Type.ERROR) {
            return true;
        }
        if (target == value) {
            return true;
        }
        return target == Type.FLOAT && value == Type.INT;
    }
}

