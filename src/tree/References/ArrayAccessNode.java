package tree.References;

import tree.Interface.ExpressionNode;
import tree.Interface.ReferenceNode;
import tree.Interface.Visitor;

/**
 * Доступ к элементу массива.
 * Пример: arr[1], matrix[i + 1]
 */
public class ArrayAccessNode implements ReferenceNode {
    private final ReferenceNode arrayRef;
    private final ExpressionNode index;

    public ArrayAccessNode(ReferenceNode arrayRef, ExpressionNode index) {
        this.arrayRef = arrayRef;
        this.index = index;
    }

    public ReferenceNode getArrayRef() {
        return arrayRef;
    }

    public ExpressionNode getIndex() {
        return index;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "ArrayAccessNode{ref=" + arrayRef + ", index=" + index + "}";
    }
}