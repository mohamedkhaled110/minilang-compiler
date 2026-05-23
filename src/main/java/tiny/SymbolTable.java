package tiny;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class SymbolTable {
    private final Deque<Map<String, SymbolInfo>> scopes = new ArrayDeque<>();

    public void enterScope() {
        scopes.push(new HashMap<>());
    }

    public void exitScope() {
        scopes.pop();
    }

    public boolean declare(String name, SymbolInfo info) {
        if (scopes.isEmpty()) {
            enterScope();
        }
        Map<String, SymbolInfo> current = scopes.peek();
        if (current.containsKey(name)) {
            return false;
        }
        current.put(name, info);
        return true;
    }

    public SymbolInfo lookup(String name) {
        for (Map<String, SymbolInfo> scope : scopes) {
            SymbolInfo info = scope.get(name);
            if (info != null) {
                return info;
            }
        }
        return null;
    }

    public boolean isDeclaredInCurrentScope(String name) {
        if (scopes.isEmpty()) {
            return false;
        }
        return scopes.peek().containsKey(name);
    }
}

