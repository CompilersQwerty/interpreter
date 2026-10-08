package tree.Statements;

import tree.Interface.StatementNode;
import tree.Interface.Visitor;

/**
 * Оператор выхода из цикла: exit
 */
public class ExitNode implements StatementNode {

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "ExitNode{}";
    }
}