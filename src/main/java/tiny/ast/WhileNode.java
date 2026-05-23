package tiny.ast;

public class WhileNode extends ASTNode {
    private final ExpressionNode condition;
    private final BlockNode body;

    public WhileNode(int line, int column, ExpressionNode condition, BlockNode body) {
        super(line, column);
        this.condition = condition;
        this.body = body;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public BlockNode getBody() {
        return body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitWhile(this);
    }
}

