package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.Node;
import tree.Interface.Visitor;

import java.util.List;

/**
 * Литерал кортежа.
 * Примеры: {a:=1, b:=2, 12.34}, {}
 */
public class TupleLiteralNode implements ExpressionNode {
    private final List<TupleElementNode> elements;

    public TupleLiteralNode(List<TupleElementNode> elements) {
        this.elements = elements;
    }

    public List<TupleElementNode> getElements() {
        return elements;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "TupleLiteralNode{elements=" + elements.size() + "}";
    }
}