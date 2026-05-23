package tiny.ast;

public interface ASTVisitor<T> {
    T visitProgram(ProgramNode node);
    T visitBlock(BlockNode node);
    T visitVarDecl(VarDeclNode node);
    T visitFunDecl(FunDeclNode node);
    T visitParam(ParamNode node);
    T visitAssign(AssignNode node);
    T visitIf(IfNode node);
    T visitElseIf(ElseIfNode node);
    T visitWhile(WhileNode node);
    T visitRepeat(RepeatNode node);
    T visitRead(ReadNode node);
    T visitWrite(WriteNode node);
    T visitReturn(ReturnNode node);
    T visitExpressionStatement(ExpressionStatementNode node);
    T visitBinaryOp(BinaryOpNode node);
    T visitUnaryOp(UnaryOpNode node);
    T visitLiteral(LiteralNode node);
    T visitIdentifier(IdentifierNode node);
    T visitArrayAccess(ArrayAccessNode node);
    T visitCall(CallNode node);
}

