package tree.Expressions;

import tree.BlockNode;
import tree.Interface.FuncBodyNode;
import tree.Interface.Visitor;

/**
 * Нода для тела функции в формате: is Body end
 */
public class FuncBodyBlockNode implements FuncBodyNode {
    private final BlockNode body;

    public FuncBodyBlockNode(BlockNode body) {
        this.body = body;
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
        return "FuncBodyBlockNode{body=" + body + "}";
    }
}