package tiny;

import tiny.ast.Type;
import tiny.ast.TypeRef;

import java.util.List;

public class SymbolInfo {
    private final String name;
    private final TypeRef typeRef;
    private final boolean function;
    private final List<TypeRef> paramTypes;
    private final Type returnType;

    public SymbolInfo(String name, TypeRef typeRef) {
        this.name = name;
        this.typeRef = typeRef;
        this.function = false;
        this.paramTypes = null;
        this.returnType = null;
    }

    public SymbolInfo(String name, Type returnType, List<TypeRef> paramTypes) {
        this.name = name;
        this.typeRef = null;
        this.function = true;
        this.paramTypes = paramTypes;
        this.returnType = returnType;
    }

    public String getName() {
        return name;
    }

    public TypeRef getTypeRef() {
        return typeRef;
    }

    public boolean isFunction() {
        return function;
    }

    public List<TypeRef> getParamTypes() {
        return paramTypes;
    }

    public Type getReturnType() {
        return returnType;
    }
}

