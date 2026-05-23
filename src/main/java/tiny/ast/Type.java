package tiny.ast;

public enum Type {
    INT,
    FLOAT,
    BOOL,
    STRING,
    VOID,
    CHAR,
    ERROR;

    public boolean isNumeric() {
        return this == INT || this == FLOAT;
    }
}

