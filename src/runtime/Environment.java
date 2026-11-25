package runtime;

import java.util.HashMap;
import java.util.Map;

/** Лексическая область видимости. Замыкания хранят ссылку на нее, а не копию значений. */
final class Environment {
    private static final class Cell {
        Object value;
        Cell(Object value) { this.value = value; }
    }

    private final Environment parent;
    private final Map<String, Cell> values = new HashMap<>();

    Environment(Environment parent) {
        this.parent = parent;
    }

    void declare(String name, Object value) {
        if (values.containsKey(name)) {
            throw new RuntimeError("Повторное объявление переменной '" + name + "'");
        }
        values.put(name, new Cell(value));
    }

    Object get(String name) {
        return find(name).value;
    }

    void assign(String name, Object value) {
        find(name).value = value;
    }

    private Cell find(String name) {
        for (Environment current = this; current != null; current = current.parent) {
            Cell cell = current.values.get(name);
            if (cell != null) return cell;
        }
        throw new RuntimeError("Необъявленная переменная '" + name + "'");
    }
}
