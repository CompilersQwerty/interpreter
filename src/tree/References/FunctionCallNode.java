package tree.References;

import tree.Interface.ExpressionNode;
import tree.Interface.ReferenceNode;
import tree.Interface.Visitor;

import java.util.List;

/**
 * Вызов функции.
 * Пример: f(), math.max(a, b)
 */
public class FunctionCallNode implements ReferenceNode {
    private final ReferenceNode funcRef;
    private final List<ExpressionNode> arguments;

    public FunctionCallNode(ReferenceNode funcRef, List<ExpressionNode> arguments) {
        this.funcRef = funcRef;
        this.arguments = arguments;
    }

    public ReferenceNode getFuncRef() {
        return funcRef;
    }

    public List<ExpressionNode> getArguments() {
        return arguments;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "FunctionCallNode{func=" + funcRef + ", args=" + arguments + "}";
    }
}