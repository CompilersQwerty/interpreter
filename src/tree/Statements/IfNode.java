package tree.Statements;

import tree.BlockNode;
import tree.Interface.ExpressionNode;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

/**
 * Полный условный оператор: if ... then ... else ... end
 */
public class IfNode implements StatementNode {
    private final ExpressionNode condition;
    private final BlockNode thenBody;
    private final BlockNode elseBody; // Может быть null

    public IfNode(ExpressionNode condition, BlockNode thenBody, BlockNode elseBody) {
        this.condition = condition;
        this.thenBody = thenBody;
        this.elseBody = elseBody;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public BlockNode getThenBody() {
        return thenBody;
    }

    public BlockNode getElseBody() {
        return elseBody;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "IfNode{condition=" + condition + "}";
    }
}