package semantic;

import tree.Interface.Node;
import tree.TypeIndicator;

/**
 * Запись в таблице символов.
 * kind — что это: переменная, функция или переменная цикла.
 */
public class Symbol {
    public enum Kind { VARIABLE, FUNCTION, LOOP_VARIABLE }

    private final String name;
    private final Kind kind;
    private final Node declarationNode;
    private final int paramCount;         // только для функций иначе -1
    private final TypeIndicator loopIter; // только для переменных циклов

    private Symbol(String name, Kind kind, Node declarationNode, int paramCount, TypeIndicator loopIter) {
        this.name = name;
        this.kind = kind;
        this.declarationNode = declarationNode;
        this.paramCount = paramCount;
        this.loopIter = loopIter;
    }

    public static Symbol variable(String name, Node declarationNode) {
        return new Symbol(name, Kind.VARIABLE, declarationNode, -1, null);
    }

    public static Symbol function(String name, Node declarationNode, int paramCount) {
        return new Symbol(name, Kind.FUNCTION, declarationNode, paramCount, null);
    }

    public static Symbol loopVariable(String name, Node declarationNode) {
        return new Symbol(name, Kind.LOOP_VARIABLE, declarationNode, -1, null);
    }

    public String getName() { return name; }
    public Kind getKind() { return kind; }
    public Node getDeclarationNode() { return declarationNode; }
    public int getParamCount() { return paramCount; }
    public TypeIndicator getLoopIter() { return loopIter; }

    @Override
    public String toString() {
        return kind + "('" + name + "')";
    }
}