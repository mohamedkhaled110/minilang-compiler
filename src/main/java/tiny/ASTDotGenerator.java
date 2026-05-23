package tiny;

import tiny.ast.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ASTDotGenerator {
    private final StringBuilder builder = new StringBuilder();
    private int nextId = 0;

    public void writeDot(ASTNode root, Path outputPath) throws IOException {
        builder.setLength(0);
        nextId = 0;
        builder.append("digraph AST {\n");
        int rootId = emitNode(root);
        emitEdges(rootId, root);
        builder.append("}\n");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, builder.toString());
    }

    private int emitNode(ASTNode node) {
        int id = nextId++;
        builder.append("  node").append(id)
                .append(" [label=\"").append(labelFor(node)).append("\"];\n");
        return id;
    }

    private void emitEdges(int parentId, ASTNode node) {
        for (ASTNode child : childrenOf(node)) {
            int childId = emitNode(child);
            builder.append("  node").append(parentId).append(" -> node").append(childId).append(";\n");
            emitEdges(childId, child);
        }
    }

    private List<ASTNode> childrenOf(ASTNode node) {
        List<ASTNode> children = new ArrayList<>();
        if (node instanceof ProgramNode program) {
            children.addAll(program.getDeclarations());
        } else if (node instanceof BlockNode block) {
            children.addAll(block.getStatements());
        } else if (node instanceof VarDeclNode varDecl) {
            if (varDecl.getInitializer() != null) {
                children.add(varDecl.getInitializer());
            }
        } else if (node instanceof FunDeclNode funDecl) {
            children.addAll(funDecl.getParams());
            children.add(funDecl.getBody());
        } else if (node instanceof ParamNode) {
            // no children
        } else if (node instanceof AssignNode assign) {
            children.add((ASTNode) assign.getTarget());
            children.add(assign.getExpression());
        } else if (node instanceof IfNode ifNode) {
            children.add(ifNode.getCondition());
            children.add(ifNode.getThenBlock());
            children.addAll(ifNode.getElseIfs());
            if (ifNode.getElseBlock() != null) {
                children.add(ifNode.getElseBlock());
            }
        } else if (node instanceof ElseIfNode elseIf) {
            children.add(elseIf.getCondition());
            children.add(elseIf.getBlock());
        } else if (node instanceof WhileNode whileNode) {
            children.add(whileNode.getCondition());
            children.add(whileNode.getBody());
        } else if (node instanceof RepeatNode repeatNode) {
            children.add(repeatNode.getBody());
            children.add(repeatNode.getCondition());
        } else if (node instanceof ReadNode) {
            // no children
        } else if (node instanceof WriteNode writeNode) {
            children.add(writeNode.getExpression());
        } else if (node instanceof ReturnNode returnNode) {
            if (returnNode.getExpression() != null) {
                children.add(returnNode.getExpression());
            }
        } else if (node instanceof ExpressionStatementNode exprStmt) {
            children.add(exprStmt.getExpression());
        } else if (node instanceof BinaryOpNode binary) {
            children.add(binary.getLeft());
            children.add(binary.getRight());
        } else if (node instanceof UnaryOpNode unary) {
            children.add(unary.getExpression());
        } else if (node instanceof ArrayAccessNode arrayAccess) {
            children.add(arrayAccess.getIndex());
        } else if (node instanceof CallNode call) {
            children.addAll(call.getArgs());
        }
        return children;
    }

    private String labelFor(ASTNode node) {
        if (node instanceof ProgramNode) {
            return "Program";
        }
        if (node instanceof BlockNode) {
            return "Block";
        }
        if (node instanceof VarDeclNode varDecl) {
            return "VarDecl: " + varDecl.getName();
        }
        if (node instanceof FunDeclNode funDecl) {
            return "FunDecl: " + funDecl.getName();
        }
        if (node instanceof ParamNode param) {
            return "Param: " + param.getName();
        }
        if (node instanceof AssignNode assign) {
            return assign.getOp() == null ? "Assign" : "Assign(" + assign.getOp() + ")";
        }
        if (node instanceof IfNode) {
            return "If";
        }
        if (node instanceof ElseIfNode) {
            return "ElseIf";
        }
        if (node instanceof WhileNode) {
            return "While";
        }
        if (node instanceof RepeatNode) {
            return "Repeat";
        }
        if (node instanceof ReadNode read) {
            return "Read: " + read.getName();
        }
        if (node instanceof WriteNode) {
            return "Write";
        }
        if (node instanceof ReturnNode) {
            return "Return";
        }
        if (node instanceof ExpressionStatementNode) {
            return "ExprStmt";
        }
        if (node instanceof BinaryOpNode binary) {
            return "BinOp: " + binary.getOp();
        }
        if (node instanceof UnaryOpNode unary) {
            return "UnaryOp: " + unary.getOp();
        }
        if (node instanceof LiteralNode literal) {
            return "Literal: " + literal.getValue();
        }
        if (node instanceof IdentifierNode id) {
            return "Identifier: " + id.getName();
        }
        if (node instanceof ArrayAccessNode access) {
            return "ArrayAccess: " + access.getName();
        }
        if (node instanceof CallNode call) {
            return "Call: " + call.getName();
        }
        return node.getClass().getSimpleName();
    }
}

