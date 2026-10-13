package tree.Interface;

/**
 * Базовый интерфейс для всех нод абстрактного синтаксического дерева
 */
public interface Node {
    /**
     * Метод для поддержки паттерна Visitor
     * Будет использоваться для обхода дерева
     */
    void accept(Visitor visitor);
}