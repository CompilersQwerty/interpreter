package semantic;

import tree.Interface.Node;

/**
 * Ошибка семантического анализа.
 * Хранит сообщение и узел AST, к которому относится ошибка.
 */
public class SemanticError {
    private final String message;
    private final Node node;

    public SemanticError(String message, Node node) {
        this.message = message;
        this.node = node;
    }

    public String getMessage() {
        return message;
    }

    public Node getNode() {
        return node;
    }

    @Override
    public String toString() {
        return "[SemanticError] " + message + "  (в узле: " + node + ")";
    }
}