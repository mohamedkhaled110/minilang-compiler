package tiny.ast;

public class ParamNode extends ASTNode {
    private final TypeRef typeRef;
    private final String name;

    public ParamNode(int line, int column, TypeRef typeRef, String name) {
        super(line, column);
        this.typeRef = typeRef;
        this.name = name;
    }

    public TypeRef getTypeRef() {
        return typeRef;
    }

    public String getName() {
        return name;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitParam(this);
    }
}

