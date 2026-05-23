package tiny.ast;

public final class TypeRef {
    private final Type base;
    private final boolean array;

    private TypeRef(Type base, boolean array) {
        this.base = base;
        this.array = array;
    }

    public static TypeRef of(Type base) {
        return new TypeRef(base, false);
    }

    public static TypeRef arrayOf(Type base) {
        return new TypeRef(base, true);
    }

    public Type getBase() {
        return base;
    }

    public boolean isArray() {
        return array;
    }

    @Override
    public String toString() {
        return array ? base + "[]" : base.toString();
    }
}

