package tree.Expressions;

import tree.Interface.ExpressionNode;
import tree.Interface.Visitor;

/**
 * Нода для бинарной операции
 * Примеры: a + b, x < 10, flag and true
 */
public class BinaryOpNode implements ExpressionNode {
    private final String operator;
    private final ExpressionNode left;
    private final ExpressionNode right;

    public BinaryOpNode(String operator, ExpressionNode left, ExpressionNode right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    public String getOperator() {
        return operator;
    }

    public ExpressionNode getLeft() {
        return left;
    }

    public ExpressionNode getRight() {
        return right;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "BinaryOpNode{op='" + operator + "', left=" + left + ", right=" + right + "}";
    }
}