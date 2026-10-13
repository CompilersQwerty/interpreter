package tree;

import tree.Interface.Node;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

import java.util.List;
import java.util.ArrayList;

/**
 * Основная (корневая) нода программы
 * Содержит последовательность statement
 */
public class ProgramNode implements Node {
    private final List<StatementNode> statements;

    public ProgramNode(List<StatementNode> statements) {
        this.statements = statements != null ? statements : new ArrayList<>();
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
        return "ProgramNode{statements=" + statements.size() + "}";
    }
}