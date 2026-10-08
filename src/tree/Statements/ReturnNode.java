package tree.Statements;

import tree.Interface.ExpressionNode;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

/**
 * Оператор возврата из функции: return [Expression]
 */
public class ReturnNode implements StatementNode {
    private final ExpressionNode value; // Может быть null

    public ReturnNode(ExpressionNode value) {
        this.value = value;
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
        return "ReturnNode{value=" + value + "}";
    }
}