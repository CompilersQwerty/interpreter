package semantic;

import tree.Interface.Node;

/**
 * Диспетчеризация Node -> NodeVisitor.
 *
 * Нужна, потому что tree.Interface.Visitor возвращает void, а для оптимизаций
 * нужно возвращать новый узел (дерево иммутабельное — поля final, сеттеров нет).
 *
 * Использование:
 *   Node optimized = NodeDispatcher.dispatch(someNode, optimizeVisitor);
 */
public final class NodeDispatcher {
    private NodeDispatcher() {}

    public static Node dispatch(Node n, NodeVisitor v) {
        if (n instanceof tree.ProgramNode x)                   return v.visit(x);
        if (n instanceof tree.BlockNode x)                     return v.visit(x);

        if (n instanceof tree.Statements.DeclarationNode x)    return v.visit(x);
        if (n instanceof tree.Statements.VarDefNode x)         return v.visit(x);
        if (n instanceof tree.Statements.AssignmentNode x)     return v.visit(x);
        if (n instanceof tree.Statements.ReturnNode x)         return v.visit(x);
        if (n instanceof tree.Statements.ExitNode x)           return v.visit(x);
        if (n instanceof tree.Statements.PrintNode x)          return v.visit(x);
        if (n instanceof tree.Statements.IfNode x)             return v.visit(x);
        if (n instanceof tree.Statements.IfShortNode x)        return v.visit(x);
        if (n instanceof tree.Statements.WhileLoopNode x)      return v.visit(x);
        if (n instanceof tree.Statements.ForLoopNode x)        return v.visit(x);
        if (n instanceof tree.Statements.ForHeaderNode x)      return v.visit(x);

        if (n instanceof tree.Expressions.BinaryOpNode x)      return v.visit(x);
        if (n instanceof tree.Expressions.UnaryOpNode x)       return v.visit(x);
        if (n instanceof tree.Expressions.IsTypeNode x)        return v.visit(x);
        if (n instanceof tree.Expressions.FuncBodyBlockNode x) return v.visit(x);
        if (n instanceof tree.Expressions.FuncBodyExprNode x)  return v.visit(x);

        if (n instanceof tree.References.VariableRefNode x)    return v.visit(x);
        if (n instanceof tree.References.ArrayAccessNode x)    return v.visit(x);
        if (n instanceof tree.References.FunctionCallNode x)   return v.visit(x);
        if (n instanceof tree.References.DotNameAccessNode x)  return v.visit(x);
        if (n instanceof tree.References.DotIndexAccessNode x) return v.visit(x);

        if (n instanceof tree.Literals.IntLiteralNode x)       return v.visit(x);
        if (n instanceof tree.Literals.RealLiteralNode x)      return v.visit(x);
        if (n instanceof tree.Literals.StringLiteralNode x)    return v.visit(x);
        if (n instanceof tree.Literals.BoolLiteralNode x)      return v.visit(x);
        if (n instanceof tree.Literals.NoneLiteralNode x)      return v.visit(x);
        if (n instanceof tree.Literals.ArrayLiteralNode x)     return v.visit(x);
        if (n instanceof tree.Literals.TupleLiteralNode x)     return v.visit(x);
        if (n instanceof tree.Literals.TupleElementNode x)     return v.visit(x);
        if (n instanceof tree.Literals.FuncLiteralNode x)      return v.visit(x);

        throw new IllegalArgumentException("Неизвестный тип узла: " + n.getClass().getName());
    }
}