package tiny.ast;

import java.util.List;

public class CallNode extends ExpressionNode {
    private final String name;
    private final List<ExpressionNode> args;

    public CallNode(int line, int column, String name, List<ExpressionNode> args) {
        super(line, column);
        this.name = name;
        this.args = args;
    }

    public String getName() {
        return name;
    }

    public List<ExpressionNode> getArgs() {
        return args;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitCall(this);
    }
}

