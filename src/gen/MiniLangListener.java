// Generated from /home/mohamed/Downloads/comp_project_120220081/minilang-compiler/src/main/antlr4/MiniLang.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MiniLangParser}.
 */
public interface MiniLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#declarationList}.
	 * @param ctx the parse tree
	 */
	void enterDeclarationList(MiniLangParser.DeclarationListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#declarationList}.
	 * @param ctx the parse tree
	 */
	void exitDeclarationList(MiniLangParser.DeclarationListContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(MiniLangParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(MiniLangParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleVarDecl}
	 * labeled alternative in {@link MiniLangParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterSimpleVarDecl(MiniLangParser.SimpleVarDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleVarDecl}
	 * labeled alternative in {@link MiniLangParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitSimpleVarDecl(MiniLangParser.SimpleVarDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayVarDecl}
	 * labeled alternative in {@link MiniLangParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterArrayVarDecl(MiniLangParser.ArrayVarDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayVarDecl}
	 * labeled alternative in {@link MiniLangParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitArrayVarDecl(MiniLangParser.ArrayVarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#typeSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterTypeSpecifier(MiniLangParser.TypeSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#typeSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitTypeSpecifier(MiniLangParser.TypeSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#funDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunDeclaration(MiniLangParser.FunDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#funDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunDeclaration(MiniLangParser.FunDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#params}.
	 * @param ctx the parse tree
	 */
	void enterParams(MiniLangParser.ParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#params}.
	 * @param ctx the parse tree
	 */
	void exitParams(MiniLangParser.ParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#paramList}.
	 * @param ctx the parse tree
	 */
	void enterParamList(MiniLangParser.ParamListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#paramList}.
	 * @param ctx the parse tree
	 */
	void exitParamList(MiniLangParser.ParamListContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#param}.
	 * @param ctx the parse tree
	 */
	void enterParam(MiniLangParser.ParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#param}.
	 * @param ctx the parse tree
	 */
	void exitParam(MiniLangParser.ParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#statementList}.
	 * @param ctx the parse tree
	 */
	void enterStatementList(MiniLangParser.StatementListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#statementList}.
	 * @param ctx the parse tree
	 */
	void exitStatementList(MiniLangParser.StatementListContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(MiniLangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(MiniLangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(MiniLangParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(MiniLangParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(MiniLangParser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatement(MiniLangParser.ExpressionStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void enterSimpleAssign(MiniLangParser.SimpleAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void exitSimpleAssign(MiniLangParser.SimpleAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code compoundAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void enterCompoundAssign(MiniLangParser.CompoundAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code compoundAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void exitCompoundAssign(MiniLangParser.CompoundAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void enterArrayAssign(MiniLangParser.ArrayAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayAssign}
	 * labeled alternative in {@link MiniLangParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void exitArrayAssign(MiniLangParser.ArrayAssignContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#assignOp}.
	 * @param ctx the parse tree
	 */
	void enterAssignOp(MiniLangParser.AssignOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#assignOp}.
	 * @param ctx the parse tree
	 */
	void exitAssignOp(MiniLangParser.AssignOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(MiniLangParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(MiniLangParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#elseIfClause}.
	 * @param ctx the parse tree
	 */
	void enterElseIfClause(MiniLangParser.ElseIfClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#elseIfClause}.
	 * @param ctx the parse tree
	 */
	void exitElseIfClause(MiniLangParser.ElseIfClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#elseClause}.
	 * @param ctx the parse tree
	 */
	void enterElseClause(MiniLangParser.ElseClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#elseClause}.
	 * @param ctx the parse tree
	 */
	void exitElseClause(MiniLangParser.ElseClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#repeatStatement}.
	 * @param ctx the parse tree
	 */
	void enterRepeatStatement(MiniLangParser.RepeatStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#repeatStatement}.
	 * @param ctx the parse tree
	 */
	void exitRepeatStatement(MiniLangParser.RepeatStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(MiniLangParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(MiniLangParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#readStatement}.
	 * @param ctx the parse tree
	 */
	void enterReadStatement(MiniLangParser.ReadStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#readStatement}.
	 * @param ctx the parse tree
	 */
	void exitReadStatement(MiniLangParser.ReadStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#writeStatement}.
	 * @param ctx the parse tree
	 */
	void enterWriteStatement(MiniLangParser.WriteStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#writeStatement}.
	 * @param ctx the parse tree
	 */
	void exitWriteStatement(MiniLangParser.WriteStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(MiniLangParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(MiniLangParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code andExprPassthrough}
	 * labeled alternative in {@link MiniLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAndExprPassthrough(MiniLangParser.AndExprPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code andExprPassthrough}
	 * labeled alternative in {@link MiniLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAndExprPassthrough(MiniLangParser.AndExprPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code orExpr}
	 * labeled alternative in {@link MiniLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(MiniLangParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code orExpr}
	 * labeled alternative in {@link MiniLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(MiniLangParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code andExpression}
	 * labeled alternative in {@link MiniLangParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void enterAndExpression(MiniLangParser.AndExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code andExpression}
	 * labeled alternative in {@link MiniLangParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void exitAndExpression(MiniLangParser.AndExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code equalityPassthrough}
	 * labeled alternative in {@link MiniLangParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void enterEqualityPassthrough(MiniLangParser.EqualityPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code equalityPassthrough}
	 * labeled alternative in {@link MiniLangParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void exitEqualityPassthrough(MiniLangParser.EqualityPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code relationalPassthrough}
	 * labeled alternative in {@link MiniLangParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void enterRelationalPassthrough(MiniLangParser.RelationalPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code relationalPassthrough}
	 * labeled alternative in {@link MiniLangParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void exitRelationalPassthrough(MiniLangParser.RelationalPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code equalityExpression}
	 * labeled alternative in {@link MiniLangParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void enterEqualityExpression(MiniLangParser.EqualityExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code equalityExpression}
	 * labeled alternative in {@link MiniLangParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void exitEqualityExpression(MiniLangParser.EqualityExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addPassthrough}
	 * labeled alternative in {@link MiniLangParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void enterAddPassthrough(MiniLangParser.AddPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addPassthrough}
	 * labeled alternative in {@link MiniLangParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void exitAddPassthrough(MiniLangParser.AddPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code relationalExpression}
	 * labeled alternative in {@link MiniLangParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void enterRelationalExpression(MiniLangParser.RelationalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code relationalExpression}
	 * labeled alternative in {@link MiniLangParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void exitRelationalExpression(MiniLangParser.RelationalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addExpression}
	 * labeled alternative in {@link MiniLangParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void enterAddExpression(MiniLangParser.AddExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addExpression}
	 * labeled alternative in {@link MiniLangParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void exitAddExpression(MiniLangParser.AddExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mulPassthrough}
	 * labeled alternative in {@link MiniLangParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void enterMulPassthrough(MiniLangParser.MulPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mulPassthrough}
	 * labeled alternative in {@link MiniLangParser#addExpr}.
	 * @param ctx the parse tree
	 */
	void exitMulPassthrough(MiniLangParser.MulPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code unaryPassthrough}
	 * labeled alternative in {@link MiniLangParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void enterUnaryPassthrough(MiniLangParser.UnaryPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code unaryPassthrough}
	 * labeled alternative in {@link MiniLangParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void exitUnaryPassthrough(MiniLangParser.UnaryPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mulExpression}
	 * labeled alternative in {@link MiniLangParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void enterMulExpression(MiniLangParser.MulExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mulExpression}
	 * labeled alternative in {@link MiniLangParser#mulExpr}.
	 * @param ctx the parse tree
	 */
	void exitMulExpression(MiniLangParser.MulExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterNotExpr(MiniLangParser.NotExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitNotExpr(MiniLangParser.NotExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code negExpr}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterNegExpr(MiniLangParser.NegExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code negExpr}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitNegExpr(MiniLangParser.NegExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code powerPassthrough}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterPowerPassthrough(MiniLangParser.PowerPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code powerPassthrough}
	 * labeled alternative in {@link MiniLangParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitPowerPassthrough(MiniLangParser.PowerPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code powerExpression}
	 * labeled alternative in {@link MiniLangParser#powerExpr}.
	 * @param ctx the parse tree
	 */
	void enterPowerExpression(MiniLangParser.PowerExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code powerExpression}
	 * labeled alternative in {@link MiniLangParser#powerExpr}.
	 * @param ctx the parse tree
	 */
	void exitPowerExpression(MiniLangParser.PowerExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code primaryPassthrough}
	 * labeled alternative in {@link MiniLangParser#powerExpr}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryPassthrough(MiniLangParser.PrimaryPassthroughContext ctx);
	/**
	 * Exit a parse tree produced by the {@code primaryPassthrough}
	 * labeled alternative in {@link MiniLangParser#powerExpr}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryPassthrough(MiniLangParser.PrimaryPassthroughContext ctx);
	/**
	 * Enter a parse tree produced by the {@code intLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterIntLit(MiniLangParser.IntLitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code intLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitIntLit(MiniLangParser.IntLitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code floatLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterFloatLit(MiniLangParser.FloatLitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code floatLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitFloatLit(MiniLangParser.FloatLitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code stringLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterStringLit(MiniLangParser.StringLitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitStringLit(MiniLangParser.StringLitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code charLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterCharLit(MiniLangParser.CharLitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code charLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitCharLit(MiniLangParser.CharLitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code trueLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterTrueLit(MiniLangParser.TrueLitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code trueLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitTrueLit(MiniLangParser.TrueLitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code falseLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterFalseLit(MiniLangParser.FalseLitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code falseLit}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitFalseLit(MiniLangParser.FalseLitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varRef}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterVarRef(MiniLangParser.VarRefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varRef}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitVarRef(MiniLangParser.VarRefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrayRef}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterArrayRef(MiniLangParser.ArrayRefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrayRef}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitArrayRef(MiniLangParser.ArrayRefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code funcCall}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterFuncCall(MiniLangParser.FuncCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code funcCall}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitFuncCall(MiniLangParser.FuncCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(MiniLangParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link MiniLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(MiniLangParser.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(MiniLangParser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(MiniLangParser.ArgListContext ctx);
}