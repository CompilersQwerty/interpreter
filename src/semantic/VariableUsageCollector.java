package semantic;

import tree.*;
import tree.Expressions.*;
import tree.Interface.*;
import tree.Literals.*;
import tree.References.*;
import tree.Statements.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Собирает имена всех переменных, которые где-либо используются (VariableRefNode).
 * Нужен для оптимизации removing unused variables: если имени нет в этом
 * множестве то переменная объявлена, но никогда не читается/не пишется.
 */
public class VariableUsageCollector implements Visitor {

    private final Set<String> usedNames = new HashSet<>();

    public Set<String> collect(ProgramNode program) {
        program.accept(this);
        return usedNames;
    }

    /** Program / Block */
    @Override
    public void visit(ProgramNode node) {
        for (StatementNode s : node.getStatements()) s.accept(this);
    }

    @Override
    public void visit(BlockNode node) {
        for (StatementNode s : node.getStatements()) s.accept(this);
    }

    /** Declarations */
    @Override
    public void visit(DeclarationNode node) {
        for (VarDefNode d : node.getVariables()) d.accept(this);
    }

    @Override
    public void visit(VarDefNode node) {
        /** Имя самого VarDef не добаввляется, добавляются только имена из инициализатора*/
        if (node.getInitialValue() != null) node.getInitialValue().accept(this);
    }

    /** Assignment / Return / Print */
    @Override
    public void visit(AssignmentNode node) {
        node.getTarget().accept(this);
        node.getValue().accept(this);
    }

    @Override
    public void visit(ReturnNode node) {
        if (node.getValue() != null) node.getValue().accept(this);
    }

    @Override
    public void visit(PrintNode node) {
        for (ExpressionNode e : node.getExpressions()) e.accept(this);
    }

    /** Conditions / Loops */
    @Override
    public void visit(IfNode node) {
        node.getCondition().accept(this);
        node.getThenBody().accept(this);
        if (node.getElseBody() != null) node.getElseBody().accept(this);
    }

    @Override
    public void visit(IfShortNode node) {
        node.getCondition().accept(this);
        node.getBody().accept(this);
    }

    @Override
    public void visit(WhileLoopNode node) {
        node.getCondition().accept(this);
        node.getBody().accept(this);
    }

    @Override
    public void visit(ForLoopNode node) {
        if (node.getHeader() != null) node.getHeader().accept(this);
        node.getBody().accept(this);
    }

    @Override
    public void visit(ForHeaderNode node) {
        if (node.getCollectionOrStart() != null) node.getCollectionOrStart().accept(this);
        if (node.getRangeEnd() != null) node.getRangeEnd().accept(this);
    }

    @Override
    public void visit(ExitNode node) {}

    /** References */
    /** Когда обход доходит до использования какой либо переменной (не объявления), её имя добавляется в usedNames */
    @Override
    public void visit(VariableRefNode node) {
        usedNames.add(node.getName());
    }

    @Override
    public void visit(ArrayAccessNode node) {
        node.getArrayRef().accept(this);
        node.getIndex().accept(this);
    }

    @Override
    public void visit(FunctionCallNode node) {
        node.getFuncRef().accept(this);
        for (ExpressionNode a : node.getArguments()) a.accept(this);
    }

    @Override
    public void visit(DotNameAccessNode node) {
        node.getTupleRef().accept(this);
    }

    @Override
    public void visit(DotIndexAccessNode node) {
        node.getTupleRef().accept(this);
    }

    /** Expressions */
    @Override
    public void visit(BinaryOpNode node) {
        node.getLeft().accept(this);
        node.getRight().accept(this);
    }

    @Override
    public void visit(UnaryOpNode node) {
        node.getOperand().accept(this);
    }

    @Override
    public void visit(IsTypeNode node) {
        node.getReference().accept(this);
    }

    // ====== Literals ======
    @Override public void visit(IntLiteralNode node) {}
    @Override public void visit(RealLiteralNode node) {}
    @Override public void visit(StringLiteralNode node) {}
    @Override public void visit(BoolLiteralNode node) {}
    @Override public void visit(NoneLiteralNode node) {}

    @Override
    public void visit(ArrayLiteralNode node) {
        for (ExpressionNode e : node.getElements()) e.accept(this);
    }

    @Override
    public void visit(TupleLiteralNode node) {
        for (TupleElementNode e : node.getElements()) e.accept(this);
    }

    @Override
    public void visit(TupleElementNode node) {
        node.getValue().accept(this);
    }

    // ====== Functions ======
    /** Functions */
    @Override
    public void visit(FuncLiteralNode node) {
        node.getBody().accept(this);
    }

    @Override
    public void visit(FuncBodyBlockNode node) {
        node.getBody().accept(this);
    }

    @Override
    public void visit(FuncBodyExprNode node) {
        node.getExpression().accept(this);
    }
}