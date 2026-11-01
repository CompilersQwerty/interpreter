package semantic;

import tree.Interface.Node;
import tree.Interface.StatementNode;

/**
 * Visitor для оптимизаций: возвращает НОВЫЙ узел (или тот же, если менять нечего).
 * Отдельный от tree.Interface.Visitor, потому что тот возвращает void и не позволяет
 * переписывать иммутабельное дерево.
 */
public interface NodeVisitor {
    Node visit(tree.ProgramNode node);
    Node visit(tree.BlockNode node);

    // Statements
    Node visit(tree.Statements.DeclarationNode node);
    Node visit(tree.Statements.VarDefNode node);
    Node visit(tree.Statements.AssignmentNode node);
    Node visit(tree.Statements.ReturnNode node);
    Node visit(tree.Statements.ExitNode node);
    Node visit(tree.Statements.PrintNode node);
    Node visit(tree.Statements.IfNode node);
    Node visit(tree.Statements.IfShortNode node);
    Node visit(tree.Statements.WhileLoopNode node);
    Node visit(tree.Statements.ForLoopNode node);
    Node visit(tree.Statements.ForHeaderNode node);

    // Expressions
    Node visit(tree.Expressions.BinaryOpNode node);
    Node visit(tree.Expressions.UnaryOpNode node);
    Node visit(tree.Expressions.IsTypeNode node);
    Node visit(tree.Expressions.FuncBodyBlockNode node);
    Node visit(tree.Expressions.FuncBodyExprNode node);

    // References
    Node visit(tree.References.VariableRefNode node);
    Node visit(tree.References.ArrayAccessNode node);
    Node visit(tree.References.FunctionCallNode node);
    Node visit(tree.References.DotNameAccessNode node);
    Node visit(tree.References.DotIndexAccessNode node);

    // Literals
    Node visit(tree.Literals.IntLiteralNode node);
    Node visit(tree.Literals.RealLiteralNode node);
    Node visit(tree.Literals.StringLiteralNode node);
    Node visit(tree.Literals.BoolLiteralNode node);
    Node visit(tree.Literals.NoneLiteralNode node);
    Node visit(tree.Literals.ArrayLiteralNode node);
    Node visit(tree.Literals.TupleLiteralNode node);
    Node visit(tree.Literals.TupleElementNode node);
    Node visit(tree.Literals.FuncLiteralNode node);
}