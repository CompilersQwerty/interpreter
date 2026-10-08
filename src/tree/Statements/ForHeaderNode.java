package tree.Statements;

import tree.Interface.ExpressionNode;
import tree.Interface.Node;
import tree.Interface.StatementNode;
import tree.Interface.Visitor;

/**
 * Заголовок цикла for.
 * Варианты:
 * - for loop (бесконечный)
 * - for Expression loop (итерация по коллекции/диапазону без переменной)
 * - for Expression..Expression loop (диапазон)
 * - for IDENT in Expression loop (итерация по коллекции с переменной)
 * - for IDENT in Expression..Expression loop (диапазон с переменной)
 */
public class ForHeaderNode implements Node {
    private final String varName; // null если нет IDENT in
    private final ExpressionNode collectionOrStart; // Выражение после in или начало диапазона
    private final ExpressionNode rangeEnd; // null если это не диапазон

    public ForHeaderNode(String varName, ExpressionNode collectionOrStart, ExpressionNode rangeEnd) {
        this.varName = varName;
        this.collectionOrStart = collectionOrStart;
        this.rangeEnd = rangeEnd;
    }

    public String getVarName() {
        return varName;
    }

    public ExpressionNode getCollectionOrStart() {
        return collectionOrStart;
    }

    public ExpressionNode getRangeEnd() {
        return rangeEnd;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "ForHeaderNode{var='" + varName + "', hasRange=" + (rangeEnd != null) + "}";
    }
}