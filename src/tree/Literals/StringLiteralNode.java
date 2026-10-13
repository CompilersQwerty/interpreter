package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.Visitor;

/**
 * Литерал строки
 * Примеры: "Privet", "086-smth"
 */
public class StringLiteralNode implements ExpressionNode {
    private final String value;

    public StringLiteralNode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "StringLiteralNode{value=\"" + value + "\"}";
    }
}