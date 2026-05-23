package tiny.ast;

public class ArrayAccessNode extends ExpressionNode implements LValueNode {
    private final String name;
    private final ExpressionNode index;

    public ArrayAccessNode(int line, int column, String name, ExpressionNode index) {
        super(line, column);
        this.name = name;
        this.index = index;
    }

    @Override
    public String getName() {
        return name;
    }

    public ExpressionNode getIndex() {
        return index;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitArrayAccess(this);
    }
}

