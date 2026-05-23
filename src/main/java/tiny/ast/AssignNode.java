package tiny.ast;

public class AssignNode extends ASTNode {
    private final ASTNode target;
    private final String op;
    private final ExpressionNode expression;

    public AssignNode(int line, int column, ASTNode target, String op, ExpressionNode expression) {
        super(line, column);
        this.target = target;
        this.op = op;
        this.expression = expression;
    }

    public ASTNode getTarget() {
        return target;
    }

    public String getOp() {
        return op;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitAssign(this);
    }
}

