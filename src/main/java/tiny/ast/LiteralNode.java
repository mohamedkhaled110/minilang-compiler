package tiny.ast;

public class LiteralNode extends ExpressionNode {
    private final String value;
    private final Type literalType;

    public LiteralNode(int line, int column, String value, Type literalType) {
        super(line, column);
        this.value = value;
        this.literalType = literalType;
        setType(literalType);
    }

    public String getValue() {
        return value;
    }

    public Type getLiteralType() {
        return literalType;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitLiteral(this);
    }
}

