package tree.Statements;

import tree.Interface.StatementNode;
import tree.Interface.Visitor;

import java.util.List;

/**
 * Оператор объявления переменных.
 * Пример: var x := 5, y, z := 10
 */
public class DeclarationNode implements StatementNode {
    private final List<VarDefNode> variables;

    public DeclarationNode(List<VarDefNode> variables) {
        this.variables = variables;
    }

    public List<VarDefNode> getVariables() {
        return variables;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "DeclarationNode{vars=" + variables + "}";
    }
}