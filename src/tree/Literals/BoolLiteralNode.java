package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.Visitor;

/**
 * Литерал булевого значения.
 * Примеры: true, false
 */
public class BoolLiteralNode implements ExpressionNode {
    private final boolean value;

    public BoolLiteralNode(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "BoolLiteralNode{value=" + value + "}";
    }
}