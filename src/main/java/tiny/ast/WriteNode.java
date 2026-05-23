package tiny.ast;

public class WriteNode extends ASTNode {
    private final ExpressionNode expression;

    public WriteNode(int line, int column, ExpressionNode expression) {
        super(line, column);
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitWrite(this);
    }
}

