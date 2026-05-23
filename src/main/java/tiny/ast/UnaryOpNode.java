package tiny.ast;

public class UnaryOpNode extends ExpressionNode {
    private final String op;
    private final ExpressionNode expression;

    public UnaryOpNode(int line, int column, String op, ExpressionNode expression) {
        super(line, column);
        this.op = op;
        this.expression = expression;
    }

    public String getOp() {
        return op;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitUnaryOp(this);
    }
}

