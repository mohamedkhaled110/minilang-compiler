package tiny.ast;

public abstract class ASTNode {
    private final int line;
    private final int column;
    private Type type;

    protected ASTNode(int line, int column) {
        this.line = line;
        this.column = column;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public abstract <T> T accept(ASTVisitor<T> visitor);
}

