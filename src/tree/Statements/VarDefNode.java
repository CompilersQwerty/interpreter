package tree.Statements;

import tree.Interface.ExpressionNode;
import tree.Interface.Node;
import tree.Interface.Visitor;

/**
 * Определение переменной.
 * Примеры: x, x := 5
 */
public class VarDefNode implements Node {
    private final String name;
    private final ExpressionNode initialValue; // Может быть null, если значение не задано

    public VarDefNode(String name, ExpressionNode initialValue) {
        this.name = name;
        this.initialValue = initialValue;
    }

    public String getName() {
        return name;
    }

    public ExpressionNode getInitialValue() {
        return initialValue;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "VarDefNode{name='" + name + "', init=" + initialValue + "}";
    }
}