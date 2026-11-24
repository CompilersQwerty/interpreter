package runtime;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Кортеж: индекс обозначает позицию элемента, имя — ту же позицию по имени. */
final class TupleValue {
    private final List<Object> elements = new ArrayList<>();
    private final Map<String, Integer> names = new LinkedHashMap<>();

    void add(String name, Object value) {
        if (name != null && names.containsKey(name)) {
            throw new RuntimeError("Повторное поле кортежа '" + name + "'");
        }
        elements.add(value);
        if (name != null) names.put(name, elements.size() - 1);
    }

    Object get(int index) {
        if (index < 1 || index > elements.size()) {
            throw new RuntimeError("Несуществующая позиция кортежа " + index);
        }
        return elements.get(index - 1);
    }

    Object get(String name) {
        Integer index = names.get(name);
        if (index == null) throw new RuntimeError("Несуществующее поле кортежа '" + name + "'");
        return elements.get(index);
    }

    void set(int index, Object value) {
        get(index);
        elements.set(index - 1, value);
    }

    void set(String name, Object value) {
        Integer index = names.get(name);
        if (index == null) throw new RuntimeError("Несуществующее поле кортежа '" + name + "'");
        elements.set(index, value);
    }

    List<Object> snapshot() {
        return new ArrayList<>(elements);
    }

    TupleValue merge(TupleValue right) {
        TupleValue merged = new TupleValue();
        copyInto(merged);
        for (int i = 0; i < right.elements.size(); i++) {
            String name = right.nameAt(i);
            if (name != null && merged.names.containsKey(name)) {
                merged.set(name, right.elements.get(i));
            } else {
                merged.add(name, right.elements.get(i));
            }
        }
        return merged;
    }

    private void copyInto(TupleValue target) {
        for (int i = 0; i < elements.size(); i++) target.add(nameAt(i), elements.get(i));
    }

    private String nameAt(int index) {
        for (Map.Entry<String, Integer> entry : names.entrySet()) {
            if (entry.getValue() == index) return entry.getKey();
        }
        return null;
    }
}
