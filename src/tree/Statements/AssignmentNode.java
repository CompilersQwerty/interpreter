package tree.Statements;

import tree.Interface.ExpressionNode;
import tree.Interface.ReferenceNode;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

/**
 * Оператор присваивания.
 * Пример: x := 10, arr[1] := "hello"
 */
public class AssignmentNode implements StatementNode {
    private final ReferenceNode target;
    private final ExpressionNode value;

    public AssignmentNode(ReferenceNode target, ExpressionNode value) {
        this.target = target;
        this.value = value;
    }

    public ReferenceNode getTarget() {
        return target;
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
        return "AssignmentNode{target=" + target + ", value=" + value + "}";
    }
}