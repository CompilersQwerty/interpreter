package semantic;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Стек областей видимости.
 * lookup ищет имя от текущей (внутренней) области к глобальной.
 * declare кладёт символ в текущую (внутреннюю) область.
 */
public class Scope {
    private static class Layer {
        final Map<String, Symbol> symbols = new HashMap<>();
    }

    private final Deque<Layer> stack = new ArrayDeque<>();

    public Scope() {
        push(); // глобальная область
    }

    public void push() {
        stack.push(new Layer());
    }

    public void pop() {
        if (stack.size() > 1) {
            stack.pop();
        }
    }

    /** true, если имя уже объявлено в текущей (внутренней) области. */
    public boolean isDeclaredLocally(String name) {
        return stack.peek().symbols.containsKey(name);
    }

    /** Кладёт символ в текущую область. */
    public void declare(Symbol symbol) {
        stack.peek().symbols.put(symbol.getName(), symbol);
    }

    /** Ищет символ от внутренней области к внешним. null, если не найден. */
    public Symbol lookup(String name) {
        for (Layer layer : stack) {
            Symbol s = layer.symbols.get(name);
            if (s != null) {
                return s;
            }
        }
        return null;
    }

    /** Текущая глубина (для отладки). */
    public int depth() {
        return stack.size();
    }
}