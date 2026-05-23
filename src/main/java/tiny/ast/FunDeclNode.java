package tiny.ast;

import java.util.List;

public class FunDeclNode extends ASTNode {
    private final Type returnType;
    private final String name;
    private final List<ParamNode> params;
    private final BlockNode body;

    public FunDeclNode(int line, int column, Type returnType, String name, List<ParamNode> params, BlockNode body) {
        super(line, column);
        this.returnType = returnType;
        this.name = name;
        this.params = params;
        this.body = body;
    }

    public Type getReturnType() {
        return returnType;
    }

    public String getName() {
        return name;
    }

    public List<ParamNode> getParams() {
        return params;
    }

    public BlockNode getBody() {
        return body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitFunDecl(this);
    }
}

