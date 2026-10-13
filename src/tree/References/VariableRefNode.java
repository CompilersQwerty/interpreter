package tree.References;

import tree.Interface.ReferenceNode;
import tree.Interface.Visitor;

/**
 * Ссылка на переменную по имени - по сути просто переменная
 * Пример: x, myVar
 */
public class VariableRefNode implements ReferenceNode {
    private final String name;

    public VariableRefNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "VariableRefNode{name='" + name + "'}";
    }
}