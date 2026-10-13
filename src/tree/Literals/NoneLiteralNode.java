package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.Visitor;

/**
 * Литерал для None
 */
public class NoneLiteralNode implements ExpressionNode {

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "NoneLiteralNode{}";
    }
}