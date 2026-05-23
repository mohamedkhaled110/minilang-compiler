package tiny.ast;

public class ReadNode extends ASTNode {
    private final String name;

    public ReadNode(int line, int column, String name) {
        super(line, column);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitRead(this);
    }
}

