package runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/** Разреженный массив с индексами от 1. */
final class ArrayValue {
    private final TreeMap<Integer, Object> elements = new TreeMap<>();

    void set(Object index, Object value) {
        elements.put(index(index), value);
    }

    Object get(Object index) {
        return elements.get(index(index));
    }

    List<Object> snapshot() {
        return new ArrayList<>(elements.values());
    }

    private static int index(Object value) {
        if (!(value instanceof Integer number) || number < 1) {
            throw new RuntimeError("Индекс массива должен быть положительным целым числом");
        }
        return number;
    }
}
