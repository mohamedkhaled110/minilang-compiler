package tiny.ast;

public class RepeatNode extends ASTNode {
    private final BlockNode body;
    private final ExpressionNode condition;

    public RepeatNode(int line, int column, BlockNode body, ExpressionNode condition) {
        super(line, column);
        this.body = body;
        this.condition = condition;
    }

    public BlockNode getBody() {
        return body;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitRepeat(this);
    }
}

