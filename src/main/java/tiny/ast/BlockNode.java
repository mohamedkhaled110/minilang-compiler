package tiny.ast;

import java.util.List;

public class BlockNode extends ASTNode {
    private final List<ASTNode> statements;

    public BlockNode(int line, int column, List<ASTNode> statements) {
        super(line, column);
        this.statements = statements;
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitBlock(this);
    }
}

