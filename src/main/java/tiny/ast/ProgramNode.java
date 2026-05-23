package tiny.ast;

import java.util.List;

public class ProgramNode extends ASTNode {
    private final List<ASTNode> declarations;

    public ProgramNode(int line, int column, List<ASTNode> declarations) {
        super(line, column);
        this.declarations = declarations;
    }

    public List<ASTNode> getDeclarations() {
        return declarations;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitProgram(this);
    }
}

