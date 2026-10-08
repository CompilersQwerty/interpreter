package tree.Interface;

/**
 * Базовый интерфейс для всех узлов абстрактного синтаксического дерева (AST).
 */
public interface Node {
    /**
     * Метод для принятия посетителя (Visitor pattern).
     * Будет использоваться для обхода дерева (интерпретация, генерация кода и т.д.)
     */
    void accept(Visitor visitor);
}