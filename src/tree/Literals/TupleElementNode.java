package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.Node;
import tree.Interface.Visitor;

/**
 * Элемент кортежа.
 * Примеры: a := 5 (именованный), 12.34 (безымянный)
 */
public class TupleElementNode implements Node {
    private final String name; // Может быть null для безымянного элемента
    private final ExpressionNode value;

    public TupleElementNode(String name, ExpressionNode value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public ExpressionNode getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "TupleElementNode{name=" + name + ", value=" + value + "}";
    }
}