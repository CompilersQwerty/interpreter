package tree.Interface;

import tree.*;
import tree.Expressions.*;
import tree.Literals.*;
import tree.References.*;
import tree.Statements.*;

/**
 * Интерфейс посетителя для обхода дерева.
 */
public interface Visitor {
    void visit(ProgramNode node);

    // Литералы
    void visit(IntLiteralNode node);
    void visit(RealLiteralNode node);
    void visit(StringLiteralNode node);
    void visit(BoolLiteralNode node);
    void visit(NoneLiteralNode node);
    // Ссылки
    void visit(VariableRefNode node);
    void visit(ArrayAccessNode node);
    void visit(FunctionCallNode node);
    void visit(DotNameAccessNode node);
    void visit(DotIndexAccessNode node);
    // Операции
    void visit(BinaryOpNode node);
    void visit(UnaryOpNode node);
    void visit(IsTypeNode node);
    // Операторы (Statements)
    void visit(VarDefNode node);
    void visit(DeclarationNode node);
    void visit(AssignmentNode node);
    void visit(PrintNode node);
    // Блоки
    void visit(BlockNode node);

    // Условия
    void visit(IfNode node);
    void visit(IfShortNode node);

    // Циклы
    void visit(WhileLoopNode node);
    void visit(ForLoopNode node);
    void visit(ForHeaderNode node);

    // Управление потоком
    void visit(ExitNode node);
    void visit(ReturnNode node);
    // Составные литералы
    void visit(ArrayLiteralNode node);
    void visit(TupleLiteralNode node);
    void visit(TupleElementNode node);

    // Функции
    void visit(FuncLiteralNode node);
    void visit(FuncBodyBlockNode node);
    void visit(FuncBodyExprNode node);
}