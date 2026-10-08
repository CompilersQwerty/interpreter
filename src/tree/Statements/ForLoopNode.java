package tree.Statements;

import tree.BlockNode;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;
import tree.Statements.ForHeaderNode;

/**
 * Цикл for: [ForHeader] loop ... end
 */
public class ForLoopNode implements StatementNode {
    private final ForHeaderNode header; // Может быть null для бесконечного цикла
    private final BlockNode body;

    public ForLoopNode(ForHeaderNode header, BlockNode body) {
        this.header = header;
        this.body = body;
    }

    public ForHeaderNode getHeader() {
        return header;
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
        return "ForLoopNode{header=" + header + "}";
    }
}