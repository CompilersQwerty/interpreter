package tree.References;

import tree.Interface.ReferenceNode;
import tree.Interface.Visitor;

/**
 * Доступ к полю кортежа по индексу
 * Пример: t.1, someTuple.2
 */
public class DotIndexAccessNode implements ReferenceNode {
    private final ReferenceNode tupleRef;
    private final int fieldIndex;

    public DotIndexAccessNode(ReferenceNode tupleRef, int fieldIndex) {
        this.tupleRef = tupleRef;
        this.fieldIndex = fieldIndex;
    }

    public ReferenceNode getTupleRef() {
        return tupleRef;
    }

    public int getFieldIndex() {
        return fieldIndex;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "DotIndexAccessNode{ref=" + tupleRef + ", index=" + fieldIndex + "}";
    }
}