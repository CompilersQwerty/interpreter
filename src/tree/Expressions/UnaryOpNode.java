package tree.Expressions;

import tree.Interface.ExpressionNode;
import tree.Interface.Visitor;

/**
 * Нода для унарных операций
 * Примеры: -x, not flag
 */
public class UnaryOpNode implements ExpressionNode {
    private final String operator;
    private final ExpressionNode operand;

    public UnaryOpNode(String operator, ExpressionNode operand) {
        this.operator = operator;
        this.operand = operand;
    }

    public String getOperator() {
        return operator;
    }

    public ExpressionNode getOperand() {
        return operand;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "UnaryOpNode{op='" + operator + "', operand=" + operand + "}";
    }
}