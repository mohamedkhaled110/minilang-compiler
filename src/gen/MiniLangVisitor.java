// Generated from /home/mohamed/Downloads/comp_project_120220081/minilang-compiler/src/main/antlr4/MiniLang.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MiniLangParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MiniLangVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#declarationList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarationList(MiniLangParser.DeclarationListContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(MiniLangParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleVarDecl}
	 * labeled alternative in {@link MiniLangParser#varDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleVarDecl(MiniLangParser.SimpleVarDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayVarDecl}
	 * labeled alternative in {@link MiniLangParser#varDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayVarDecl(MiniLangParser.ArrayVarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#typeSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeSpecifier(MiniLangParser.TypeSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#funDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunDeclaration(MiniLangParser.FunDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(MiniLangParser.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#paramList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(MiniLangParser.ParamListContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam(MiniLangParser.ParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#statementList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatementList(MiniLangParser.StatementListContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(MiniLangParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(MiniLangParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(MiniLangParser.ExpressionStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleAssign(MiniLangParser.SimpleAssignContext ctx);
	/**
	 * Visit a parse tree produced by the {@code compoundAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompoundAssign(MiniLangParser.CompoundAssignContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayAssign(MiniLangParser.ArrayAssignContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#assignOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignOp(MiniLangParser.AssignOpContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(MiniLangParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#elseIfClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseIfClause(MiniLangParser.ElseIfClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#elseClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseClause(MiniLangParser.ElseClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#repeatStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRepeatStatement(MiniLangParser.RepeatStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(MiniLangParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#readStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadStatement(MiniLangParser.ReadStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#writeStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWriteStatement(MiniLangParser.WriteStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(MiniLangParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code andExprPassthrough}
	 * labeled alternative in {@link MiniLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExprPassthrough(MiniLangParser.AndExprPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code orExpr}
	 * labeled alternative in {@link MiniLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(MiniLangParser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code andExpression}
	 * labeled alternative in {@link MiniLangParser#andExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpression(MiniLangParser.AndExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code equalityPassthrough}
	 * labeled alternative in {@link MiniLangParser#andExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityPassthrough(MiniLangParser.EqualityPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code relationalPassthrough}
	 * labeled alternative in {@link MiniLangParser#equalityExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalPassthrough(MiniLangParser.RelationalPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code equalityExpression}
	 * labeled alternative in {@link MiniLangParser#equalityExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityExpression(MiniLangParser.EqualityExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addPassthrough}
	 * labeled alternative in {@link MiniLangParser#relationalExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddPassthrough(MiniLangParser.AddPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code relationalExpression}
	 * labeled alternative in {@link MiniLangParser#relationalExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpression(MiniLangParser.RelationalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addExpression}
	 * labeled alternative in {@link MiniLangParser#addExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddExpression(MiniLangParser.AddExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mulPassthrough}
	 * labeled alternative in {@link MiniLangParser#addExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulPassthrough(MiniLangParser.MulPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unaryPassthrough}
	 * labeled alternative in {@link MiniLangParser#mulExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryPassthrough(MiniLangParser.UnaryPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mulExpression}
	 * labeled alternative in {@link MiniLangParser#mulExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulExpression(MiniLangParser.MulExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotExpr(MiniLangParser.NotExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code negExpr}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegExpr(MiniLangParser.NegExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code powerPassthrough}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowerPassthrough(MiniLangParser.PowerPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code powerExpression}
	 * labeled alternative in {@link MiniLangParser#powerExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowerExpression(MiniLangParser.PowerExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code primaryPassthrough}
	 * labeled alternative in {@link MiniLangParser#powerExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryPassthrough(MiniLangParser.PrimaryPassthroughContext ctx);
	/**
	 * Visit a parse tree produced by the {@code intLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntLit(MiniLangParser.IntLitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code floatLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatLit(MiniLangParser.FloatLitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stringLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLit(MiniLangParser.StringLitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code charLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCharLit(MiniLangParser.CharLitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code trueLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTrueLit(MiniLangParser.TrueLitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code falseLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFalseLit(MiniLangParser.FalseLitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varRef}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarRef(MiniLangParser.VarRefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayRef}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayRef(MiniLangParser.ArrayRefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code funcCall}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncCall(MiniLangParser.FuncCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(MiniLangParser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(MiniLangParser.ArgListContext ctx);
}