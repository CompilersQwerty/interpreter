package tree.Expressions;

import tree.Interface.ExpressionNode;
import tree.Interface.ReferenceNode;
import tree.Interface.Visitor;
import tree.TypeIndicator;

/**
 * Нода для проверки типа
 * Пример: x is int, arr is []
 */
public class IsTypeNode implements ExpressionNode {
    private final ReferenceNode reference;
    private final TypeIndicator typeIndicator;

    public IsTypeNode(ReferenceNode reference, TypeIndicator typeIndicator) {
        this.reference = reference;
        this.typeIndicator = typeIndicator;
    }

    public ReferenceNode getReference() {
        return reference;
    }

    public TypeIndicator getTypeIndicator() {
        return typeIndicator;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "IsTypeNode{ref=" + reference + ", type=" + typeIndicator + "}";
    }
}