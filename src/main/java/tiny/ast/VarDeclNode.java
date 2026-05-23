package tiny.ast;

public class VarDeclNode extends ASTNode {
    private final TypeRef typeRef;
    private final String name;
    private final ExpressionNode initializer;
    private final Integer arraySize;

    public VarDeclNode(int line, int column, TypeRef typeRef, String name, ExpressionNode initializer, Integer arraySize) {
        super(line, column);
        this.typeRef = typeRef;
        this.name = name;
        this.initializer = initializer;
        this.arraySize = arraySize;
    }

    public TypeRef getTypeRef() {
        return typeRef;
    }

    public String getName() {
        return name;
    }

    public ExpressionNode getInitializer() {
        return initializer;
    }

    public Integer getArraySize() {
        return arraySize;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitVarDecl(this);
    }
}

