package tree.References;

import tree.Interface.ReferenceNode;
import tree.Interface.Visitor;

/**
 * Доступ к именованному полю кортежа.
 * Пример: person.name, config.timeout
 */
public class DotNameAccessNode implements ReferenceNode {
    private final ReferenceNode tupleRef;
    private final String fieldName;

    public DotNameAccessNode(ReferenceNode tupleRef, String fieldName) {
        this.tupleRef = tupleRef;
        this.fieldName = fieldName;
    }

    public ReferenceNode getTupleRef() {
        return tupleRef;
    }

    public String getFieldName() {
        return fieldName;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "DotNameAccessNode{ref=" + tupleRef + ", field='" + fieldName + "'}";
    }
}