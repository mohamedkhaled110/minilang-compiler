package tiny.ast;

public class ElseIfNode extends ASTNode {
    private final ExpressionNode condition;
    private final BlockNode block;

    public ElseIfNode(int line, int column, ExpressionNode condition, BlockNode block) {
        super(line, column);
        this.condition = condition;
        this.block = block;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public BlockNode getBlock() {
        return block;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitElseIf(this);
    }
}

