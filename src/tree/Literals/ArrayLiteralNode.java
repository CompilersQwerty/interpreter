package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.Node;
import tree.Interface.Visitor;

import java.util.List;

/**
 * Литерал массива.
 * Примеры: [1, 2, 3], []
 */
public class ArrayLiteralNode implements ExpressionNode {
    private final List<ExpressionNode> elements;

    public ArrayLiteralNode(List<ExpressionNode> elements) {
        this.elements = elements;
    }

    public List<ExpressionNode> getElements() {
        return elements;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "ArrayLiteralNode{elements=" + elements.size() + "}";
    }
}