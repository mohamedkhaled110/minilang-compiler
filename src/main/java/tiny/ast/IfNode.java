package tiny.ast;

import java.util.List;

public class IfNode extends ASTNode {
    private final ExpressionNode condition;
    private final BlockNode thenBlock;
    private final List<ElseIfNode> elseIfs;
    private final BlockNode elseBlock;

    public IfNode(int line, int column, ExpressionNode condition, BlockNode thenBlock,
                  List<ElseIfNode> elseIfs, BlockNode elseBlock) {
        super(line, column);
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseIfs = elseIfs;
        this.elseBlock = elseBlock;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public BlockNode getThenBlock() {
        return thenBlock;
    }

    public List<ElseIfNode> getElseIfs() {
        return elseIfs;
    }

    public BlockNode getElseBlock() {
        return elseBlock;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitIf(this);
    }
}

