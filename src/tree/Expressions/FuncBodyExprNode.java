package tree.Expressions;

import tree.Interface.ExpressionNode;
import tree.Interface.FuncBodyNode;
import tree.Interface.Visitor;

/**
 * Нода для тела функции в формате: => Expression
 */
public class FuncBodyExprNode implements FuncBodyNode {
    private final ExpressionNode expression;

    public FuncBodyExprNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "FuncBodyExprNode{expr=" + expression + "}";
    }
}