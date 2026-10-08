package tree.Literals;

import tree.Interface.ExpressionNode;
import tree.Interface.FuncBodyNode;
import tree.Interface.Visitor;

import java.util.List;

/**
 * Литерал функции.
 * Примеры: func(x, y) is ... end, func => x + y
 */
public class FuncLiteralNode implements ExpressionNode {
    private final List<String> parameters; // Имена параметров (может быть пустым)
    private final FuncBodyNode body;

    public FuncLiteralNode(List<String> parameters, FuncBodyNode body) {
        this.parameters = parameters;
        this.body = body;
    }

    public List<String> getParameters() {
        return parameters;
    }

    public FuncBodyNode getBody() {
        return body;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "FuncLiteralNode{params=" + parameters.size() + ", body=" + body + "}";
    }
}