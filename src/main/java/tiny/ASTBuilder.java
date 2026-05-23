package tiny;

import org.antlr.v4.runtime.Token;
import tiny.ast.*;
import tiny.gen.MiniLangBaseVisitor;
import tiny.gen.MiniLangParser;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilder extends MiniLangBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitProgram(MiniLangParser.ProgramContext ctx) {
        List<ASTNode> decls = new ArrayList<>();
        for (MiniLangParser.DeclarationContext decl : ctx.declarationList().declaration()) {
            ASTNode node = visit(decl);
            if (node != null) {
                decls.add(node);
            }
        }
        Token start = ctx.getStart();
        return new ProgramNode(start.getLine(), start.getCharPositionInLine(), decls);
    }

    @Override
    public ASTNode visitDeclaration(MiniLangParser.DeclarationContext ctx) {
        if (ctx.varDeclaration() != null) {
            return visit(ctx.varDeclaration());
        }
        if (ctx.funDeclaration() != null) {
            return visit(ctx.funDeclaration());
        }
        return visit(ctx.statement());
    }

    @Override
    public ASTNode visitSimpleVarDecl(MiniLangParser.SimpleVarDeclContext ctx) {
        TypeRef typeRef = TypeRef.of(mapType(ctx.typeSpecifier()));
        String name = ctx.ID().getText();
        ExpressionNode init = null;
        if (ctx.expression() != null) {
            init = (ExpressionNode) visit(ctx.expression());
        }
        Token start = ctx.getStart();
        return new VarDeclNode(start.getLine(), start.getCharPositionInLine(), typeRef, name, init, null);
    }

    @Override
    public ASTNode visitArrayVarDecl(MiniLangParser.ArrayVarDeclContext ctx) {
        TypeRef typeRef = TypeRef.arrayOf(mapType(ctx.typeSpecifier()));
        String name = ctx.ID().getText();
        int size = Integer.parseInt(ctx.INT_LITERAL().getText());
        Token start = ctx.getStart();
        return new VarDeclNode(start.getLine(), start.getCharPositionInLine(), typeRef, name, null, size);
    }

    @Override
    public ASTNode visitFunDeclaration(MiniLangParser.FunDeclarationContext ctx) {
        Type returnType = mapType(ctx.typeSpecifier());
        String name = ctx.ID().getText();
        List<ParamNode> params = new ArrayList<>();
        if (ctx.params().paramList() != null) {
            for (MiniLangParser.ParamContext p : ctx.params().paramList().param()) {
                params.add((ParamNode) visit(p));
            }
        }
        BlockNode body = buildBlockFromStatementList(ctx.statementList());
        Token start = ctx.getStart();
        return new FunDeclNode(start.getLine(), start.getCharPositionInLine(), returnType, name, params, body);
    }

    @Override
    public ASTNode visitParam(MiniLangParser.ParamContext ctx) {
        Type base = mapType(ctx.typeSpecifier());
        TypeRef typeRef = ctx.LBRACKET() != null ? TypeRef.arrayOf(base) : TypeRef.of(base);
        String name = ctx.ID().getText();
        Token start = ctx.getStart();
        return new ParamNode(start.getLine(), start.getCharPositionInLine(), typeRef, name);
    }

    @Override
    public ASTNode visitBlock(MiniLangParser.BlockContext ctx) {
        Token start = ctx.getStart();
        return new BlockNode(start.getLine(), start.getCharPositionInLine(),
                buildStatementList(ctx.statementList()));
    }

    @Override
    public ASTNode visitExpressionStatement(MiniLangParser.ExpressionStatementContext ctx) {
        ExpressionNode expr = (ExpressionNode) visit(ctx.expression());
        Token start = ctx.getStart();
        return new ExpressionStatementNode(start.getLine(), start.getCharPositionInLine(), expr);
    }

    @Override
    public ASTNode visitSimpleAssign(MiniLangParser.SimpleAssignContext ctx) {
        IdentifierNode target = new IdentifierNode(ctx.ID().getSymbol().getLine(),
                ctx.ID().getSymbol().getCharPositionInLine(), ctx.ID().getText());
        ExpressionNode expr = (ExpressionNode) visit(ctx.expression());
        Token start = ctx.getStart();
        return new AssignNode(start.getLine(), start.getCharPositionInLine(), target, null, expr);
    }

    @Override
    public ASTNode visitCompoundAssign(MiniLangParser.CompoundAssignContext ctx) {
        IdentifierNode target = new IdentifierNode(ctx.ID().getSymbol().getLine(),
                ctx.ID().getSymbol().getCharPositionInLine(), ctx.ID().getText());
        ExpressionNode expr = (ExpressionNode) visit(ctx.expression());
        String op = ctx.assignOp().getText();
        Token start = ctx.getStart();
        return new AssignNode(start.getLine(), start.getCharPositionInLine(), target, op, expr);
    }

    @Override
    public ASTNode visitArrayAssign(MiniLangParser.ArrayAssignContext ctx) {
        ExpressionNode index = (ExpressionNode) visit(ctx.expression(0));
        ExpressionNode value = (ExpressionNode) visit(ctx.expression(1));
        ArrayAccessNode target = new ArrayAccessNode(ctx.ID().getSymbol().getLine(),
                ctx.ID().getSymbol().getCharPositionInLine(), ctx.ID().getText(), index);
        Token start = ctx.getStart();
        return new AssignNode(start.getLine(), start.getCharPositionInLine(), target, null, value);
    }

    @Override
    public ASTNode visitIfStatement(MiniLangParser.IfStatementContext ctx) {
        ExpressionNode condition = (ExpressionNode) visit(ctx.expression());
        BlockNode thenBlock = buildBlockFromStatementList(ctx.statementList());
        List<ElseIfNode> elseIfs = new ArrayList<>();
        for (MiniLangParser.ElseIfClauseContext elseIfCtx : ctx.elseIfClause()) {
            elseIfs.add((ElseIfNode) visit(elseIfCtx));
        }
        BlockNode elseBlock = null;
        if (ctx.elseClause() != null) {
            elseBlock = buildBlockFromStatementList(ctx.elseClause().statementList());
        }
        Token start = ctx.getStart();
        return new IfNode(start.getLine(), start.getCharPositionInLine(), condition, thenBlock, elseIfs, elseBlock);
    }

    @Override
    public ASTNode visitElseIfClause(MiniLangParser.ElseIfClauseContext ctx) {
        ExpressionNode condition = (ExpressionNode) visit(ctx.expression());
        BlockNode block = buildBlockFromStatementList(ctx.statementList());
        Token start = ctx.getStart();
        return new ElseIfNode(start.getLine(), start.getCharPositionInLine(), condition, block);
    }

    @Override
    public ASTNode visitRepeatStatement(MiniLangParser.RepeatStatementContext ctx) {
        BlockNode body = buildBlockFromStatementList(ctx.statementList());
        ExpressionNode condition = (ExpressionNode) visit(ctx.expression());
        Token start = ctx.getStart();
        return new RepeatNode(start.getLine(), start.getCharPositionInLine(), body, condition);
    }

    @Override
    public ASTNode visitWhileStatement(MiniLangParser.WhileStatementContext ctx) {
        ExpressionNode condition = (ExpressionNode) visit(ctx.expression());
        BlockNode body = buildBlockFromStatementList(ctx.statementList());
        Token start = ctx.getStart();
        return new WhileNode(start.getLine(), start.getCharPositionInLine(), condition, body);
    }

    @Override
    public ASTNode visitReadStatement(MiniLangParser.ReadStatementContext ctx) {
        Token start = ctx.getStart();
        return new ReadNode(start.getLine(), start.getCharPositionInLine(), ctx.ID().getText());
    }

    @Override
    public ASTNode visitWriteStatement(MiniLangParser.WriteStatementContext ctx) {
        ExpressionNode expr = (ExpressionNode) visit(ctx.expression());
        Token start = ctx.getStart();
        return new WriteNode(start.getLine(), start.getCharPositionInLine(), expr);
    }

    @Override
    public ASTNode visitReturnStatement(MiniLangParser.ReturnStatementContext ctx) {
        ExpressionNode expr = null;
        if (ctx.expression() != null) {
            expr = (ExpressionNode) visit(ctx.expression());
        }
        Token start = ctx.getStart();
        return new ReturnNode(start.getLine(), start.getCharPositionInLine(), expr);
    }

    @Override
    public ASTNode visitOrExpr(MiniLangParser.OrExprContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.expression());
        ExpressionNode right = (ExpressionNode) visit(ctx.andExpr());
        Token start = ctx.getStart();
        return new BinaryOpNode(start.getLine(), start.getCharPositionInLine(), "||", left, right);
    }

    @Override
    public ASTNode visitAndExpression(MiniLangParser.AndExpressionContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.andExpr());
        ExpressionNode right = (ExpressionNode) visit(ctx.equalityExpr());
        Token start = ctx.getStart();
        return new BinaryOpNode(start.getLine(), start.getCharPositionInLine(), "&&", left, right);
    }

    @Override
    public ASTNode visitEqualityExpression(MiniLangParser.EqualityExpressionContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.equalityExpr());
        ExpressionNode right = (ExpressionNode) visit(ctx.relationalExpr());
        Token start = ctx.getStart();
        return new BinaryOpNode(start.getLine(), start.getCharPositionInLine(), ctx.getChild(1).getText(), left, right);
    }

    @Override
    public ASTNode visitRelationalExpression(MiniLangParser.RelationalExpressionContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.relationalExpr());
        ExpressionNode right = (ExpressionNode) visit(ctx.addExpr());
        Token start = ctx.getStart();
        return new BinaryOpNode(start.getLine(), start.getCharPositionInLine(), ctx.getChild(1).getText(), left, right);
    }

    @Override
    public ASTNode visitAddExpression(MiniLangParser.AddExpressionContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.addExpr());
        ExpressionNode right = (ExpressionNode) visit(ctx.mulExpr());
        Token start = ctx.getStart();
        return new BinaryOpNode(start.getLine(), start.getCharPositionInLine(), ctx.getChild(1).getText(), left, right);
    }

    @Override
    public ASTNode visitMulExpression(MiniLangParser.MulExpressionContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.mulExpr());
        ExpressionNode right = (ExpressionNode) visit(ctx.unaryExpr());
        Token start = ctx.getStart();
        return new BinaryOpNode(start.getLine(), start.getCharPositionInLine(), ctx.getChild(1).getText(), left, right);
    }

    @Override
    public ASTNode visitNotExpr(MiniLangParser.NotExprContext ctx) {
        ExpressionNode expr = (ExpressionNode) visit(ctx.unaryExpr());
        Token start = ctx.getStart();
        return new UnaryOpNode(start.getLine(), start.getCharPositionInLine(), "!", expr);
    }

    @Override
    public ASTNode visitNegExpr(MiniLangParser.NegExprContext ctx) {
        ExpressionNode expr = (ExpressionNode) visit(ctx.unaryExpr());
        Token start = ctx.getStart();
        return new UnaryOpNode(start.getLine(), start.getCharPositionInLine(), "-", expr);
    }

    @Override
    public ASTNode visitPowerExpression(MiniLangParser.PowerExpressionContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.primaryExpr());
        ExpressionNode right = (ExpressionNode) visit(ctx.powerExpr());
        Token start = ctx.getStart();
        return new BinaryOpNode(start.getLine(), start.getCharPositionInLine(), "^", left, right);
    }

    @Override
    public ASTNode visitIntLit(MiniLangParser.IntLitContext ctx) {
        Token start = ctx.getStart();
        return new LiteralNode(start.getLine(), start.getCharPositionInLine(), ctx.INT_LITERAL().getText(), Type.INT);
    }

    @Override
    public ASTNode visitFloatLit(MiniLangParser.FloatLitContext ctx) {
        Token start = ctx.getStart();
        return new LiteralNode(start.getLine(), start.getCharPositionInLine(), ctx.FLOAT_LITERAL().getText(), Type.FLOAT);
    }

    @Override
    public ASTNode visitStringLit(MiniLangParser.StringLitContext ctx) {
        Token start = ctx.getStart();
        return new LiteralNode(start.getLine(), start.getCharPositionInLine(), ctx.STRING_LITERAL().getText(), Type.STRING);
    }

    @Override
    public ASTNode visitCharLit(MiniLangParser.CharLitContext ctx) {
        Token start = ctx.getStart();
        return new LiteralNode(start.getLine(), start.getCharPositionInLine(), ctx.CHAR_LITERAL().getText(), Type.CHAR);
    }

    @Override
    public ASTNode visitTrueLit(MiniLangParser.TrueLitContext ctx) {
        Token start = ctx.getStart();
        return new LiteralNode(start.getLine(), start.getCharPositionInLine(), ctx.TRUE().getText(), Type.BOOL);
    }

    @Override
    public ASTNode visitFalseLit(MiniLangParser.FalseLitContext ctx) {
        Token start = ctx.getStart();
        return new LiteralNode(start.getLine(), start.getCharPositionInLine(), ctx.FALSE().getText(), Type.BOOL);
    }

    @Override
    public ASTNode visitVarRef(MiniLangParser.VarRefContext ctx) {
        Token start = ctx.getStart();
        return new IdentifierNode(start.getLine(), start.getCharPositionInLine(), ctx.ID().getText());
    }

    @Override
    public ASTNode visitArrayRef(MiniLangParser.ArrayRefContext ctx) {
        ExpressionNode index = (ExpressionNode) visit(ctx.expression());
        Token start = ctx.getStart();
        return new ArrayAccessNode(start.getLine(), start.getCharPositionInLine(), ctx.ID().getText(), index);
    }

    @Override
    public ASTNode visitFuncCall(MiniLangParser.FuncCallContext ctx) {
        List<ExpressionNode> args = new ArrayList<>();
        if (ctx.argList() != null) {
            for (MiniLangParser.ExpressionContext expr : ctx.argList().expression()) {
                args.add((ExpressionNode) visit(expr));
            }
        }
        Token start = ctx.getStart();
        return new CallNode(start.getLine(), start.getCharPositionInLine(), ctx.ID().getText(), args);
    }

    @Override
    public ASTNode visitParenExpr(MiniLangParser.ParenExprContext ctx) {
        return visit(ctx.expression());
    }

    @Override
    public ASTNode visitAndExprPassthrough(MiniLangParser.AndExprPassthroughContext ctx) {
        return visit(ctx.andExpr());
    }

    @Override
    public ASTNode visitEqualityPassthrough(MiniLangParser.EqualityPassthroughContext ctx) {
        return visit(ctx.equalityExpr());
    }

    @Override
    public ASTNode visitRelationalPassthrough(MiniLangParser.RelationalPassthroughContext ctx) {
        return visit(ctx.relationalExpr());
    }

    @Override
    public ASTNode visitAddPassthrough(MiniLangParser.AddPassthroughContext ctx) {
        return visit(ctx.addExpr());
    }

    @Override
    public ASTNode visitMulPassthrough(MiniLangParser.MulPassthroughContext ctx) {
        return visit(ctx.mulExpr());
    }

    @Override
    public ASTNode visitUnaryPassthrough(MiniLangParser.UnaryPassthroughContext ctx) {
        return visit(ctx.unaryExpr());
    }

    @Override
    public ASTNode visitPowerPassthrough(MiniLangParser.PowerPassthroughContext ctx) {
        return visit(ctx.powerExpr());
    }

    @Override
    public ASTNode visitPrimaryPassthrough(MiniLangParser.PrimaryPassthroughContext ctx) {
        return visit(ctx.primaryExpr());
    }

    private Type mapType(MiniLangParser.TypeSpecifierContext ctx) {
        String text = ctx.getText();
        return switch (text) {
            case "int" -> Type.INT;
            case "float" -> Type.FLOAT;
            case "bool" -> Type.BOOL;
            case "string" -> Type.STRING;
            case "void" -> Type.VOID;
            default -> Type.ERROR;
        };
    }

    private BlockNode buildBlockFromStatementList(MiniLangParser.StatementListContext ctx) {
        Token start = ctx.getStart();
        return new BlockNode(start.getLine(), start.getCharPositionInLine(), buildStatementList(ctx));
    }

    private List<ASTNode> buildStatementList(MiniLangParser.StatementListContext ctx) {
        List<ASTNode> statements = new ArrayList<>();
        for (MiniLangParser.StatementContext stmt : ctx.statement()) {
            ASTNode node = visit(stmt);
            if (node != null) {
                statements.add(node);
            }
        }
        return statements;
    }
}

