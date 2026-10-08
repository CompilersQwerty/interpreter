package tree.Statements;

import tree.BlockNode;
import tree.Interface.ExpressionNode;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

/**
 * Цикл while: while Expression loop ... end
 */
public class WhileLoopNode implements StatementNode {
    private final ExpressionNode condition;
    private final BlockNode body;

    public WhileLoopNode(ExpressionNode condition, BlockNode body) {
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
        return "WhileLoopNode{condition=" + condition + "}";
    }
}