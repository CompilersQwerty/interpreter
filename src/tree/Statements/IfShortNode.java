package tree.Statements;

import tree.BlockNode;
import tree.Interface.ExpressionNode;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

/**
 * Короткий условный оператор: if ... => ... end
 */
public class IfShortNode implements StatementNode {
    private final ExpressionNode condition;
    private final BlockNode body;

    public IfShortNode(ExpressionNode condition, BlockNode body) {
        this.condition = condition;
        this.body = body;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public BlockNode getBody() {
        return body;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "IfShortNode{condition=" + condition + "}";
    }
}