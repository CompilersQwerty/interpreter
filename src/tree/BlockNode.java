package tree;

import tree.Interface.Node;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

import java.util.List;

/**
 * Блок кода (тело if, loop, func и т.д.).
 * Содержит последовательность операторов.
 */
public class BlockNode implements Node {
    private final List<StatementNode> statements;

    public BlockNode(List<StatementNode> statements) {
        this.statements = statements;
    }

    public List<StatementNode> getStatements() {
        return statements;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "BlockNode{statements=" + statements.size() + "}";
    }
}