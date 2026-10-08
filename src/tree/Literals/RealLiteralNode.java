package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.Visitor;

/**
 * Литерал вещественного числа.
 * Примеры: 5.6, 3.14, 0.001
 */
public class RealLiteralNode implements ExpressionNode {
    private final double value;

    public RealLiteralNode(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "RealLiteralNode{value=" + value + "}";
    }
}