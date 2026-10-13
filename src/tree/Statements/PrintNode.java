package tree.Statements;

import tree.Interface.ExpressionNode;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

import java.util.List;

/**
 * Statement для вывода в консоль
 * Пример: print x, "text", 42
 */
public class PrintNode implements StatementNode {
    private final List<ExpressionNode> expressions;

    public PrintNode(List<ExpressionNode> expressions) {
        this.expressions = expressions;
    }

    public List<ExpressionNode> getExpressions() {
        return expressions;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "PrintNode{expressions=" + expressions + "}";
    }
}