package tree.Interface;

/**
 * Базовый интерфейс для всех ссылок (references).
 * Ссылки могут быть как операндами (R-value), так и получателями значений (L-value).
 */
public interface ReferenceNode extends ExpressionNode {
    // Reference наследуется от Expression, так как может использоваться в выражениях
}