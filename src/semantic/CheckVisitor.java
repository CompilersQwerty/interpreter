package semantic;

import tree.*;
import tree.Expressions.*;
import tree.Interface.*;
import tree.Literals.*;
import tree.References.*;
import tree.Statements.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Семантические проверки. AST не модифицирует.
 *
 * Реализованные проверки:
 *  1. 'exit' вне цикла — ошибка.
 *  2. 'return' вне функции — ошибка.
 *  3. Declaration-before-use (переменные и функции).
 *  4. Дубликат объявления в одной области видимости.
 */
public class CheckVisitor implements Visitor {

    private final Scope scope = new Scope();
    private final List<SemanticError> errors = new ArrayList<>();
    private int loopDepth = 0;
    private int funcDepth = 0;

    public List<SemanticError> analyze(ProgramNode program) {
        program.accept(this);
        return errors;
    }

    private void error(String msg, Node node) {
        errors.add(new SemanticError(msg, node));
    }

    // ====== Program / Block ======
    @Override
    public void visit(ProgramNode node) {
        for (StatementNode s : node.getStatements()) {
            s.accept(this);
        }
    }

    @Override
    public void visit(BlockNode node) {
        scope.push();
        for (StatementNode s : node.getStatements()) {
            s.accept(this);
        }
        scope.pop();
    }

    // ====== Declarations ======
    @Override
    public void visit(DeclarationNode node) {
        for (VarDefNode def : node.getVariables()) {
            def.accept(this);
        }
    }

    @Override
    public void visit(VarDefNode node) {
        if (scope.isDeclaredLocally(node.getName())) {
            error("Повторное объявление переменной '" + node.getName() + "' в этой области видимости", node);
        } else {
            scope.declare(Symbol.variable(node.getName(), node));
        }
        if (node.getInitialValue() != null) {
            node.getInitialValue().accept(this);
        }
    }

    // ====== Assignment ======
    @Override
    public void visit(AssignmentNode node) {
        node.getTarget().accept(this);
        node.getValue().accept(this);
    }

    // ====== Return: Проверка 2 ======
    @Override
    public void visit(ReturnNode node) {
        if (funcDepth == 0) {
            error("'return' вне тела функции", node);
        }
        if (node.getValue() != null) {
            node.getValue().accept(this);
        }
    }

    // ====== Exit: Проверка 1 ======
    @Override
    public void visit(ExitNode node) {
        if (loopDepth == 0) {
            error("'exit' вне цикла", node);
        }
    }

    // ====== Print ======
    @Override
    public void visit(PrintNode node) {
        for (ExpressionNode e : node.getExpressions()) {
            e.accept(this);
        }
    }

    // ====== Conditions ======
    @Override
    public void visit(IfNode node) {
        node.getCondition().accept(this);
        node.getThenBody().accept(this);
        if (node.getElseBody() != null) {
            node.getElseBody().accept(this);
        }
    }

    @Override
    public void visit(IfShortNode node) {
        node.getCondition().accept(this);
        node.getBody().accept(this);
    }

    // ====== Loops ======
    @Override
    public void visit(WhileLoopNode node) {
        node.getCondition().accept(this);
        loopDepth++;
        node.getBody().accept(this);
        loopDepth--;
    }

    @Override
    public void visit(ForLoopNode node) {
        scope.push();
        if (node.getHeader() != null) {
            node.getHeader().accept(this);
        }
        loopDepth++;
        node.getBody().accept(this);
        loopDepth--;
        scope.pop();
    }

    @Override
    public void visit(ForHeaderNode node) {
        if (node.getVarName() != null) {
            if (scope.isDeclaredLocally(node.getVarName())) {
                error("Повторное объявление переменной цикла '" + node.getVarName() + "'", node);
            } else {
                scope.declare(Symbol.loopVariable(node.getVarName(), node));
            }
        }
        if (node.getCollectionOrStart() != null) {
            node.getCollectionOrStart().accept(this);
        }
        if (node.getRangeEnd() != null) {
            node.getRangeEnd().accept(this);
        }
    }

    // ====== References: Проверка 3 ======
    @Override
    public void visit(VariableRefNode node) {
        if (scope.lookup(node.getName()) == null) {
            error("Использование необъявленной переменной '" + node.getName() + "'", node);
        }
    }

    @Override
    public void visit(FunctionCallNode node) {
        node.getFuncRef().accept(this);
        for (ExpressionNode arg : node.getArguments()) {
            arg.accept(this);
        }
        if (node.getFuncRef() instanceof VariableRefNode ref) {
            Symbol s = scope.lookup(ref.getName());
            if (s != null && s.getKind() == Symbol.Kind.FUNCTION
                    && s.getParamCount() >= 0
                    && s.getParamCount() != node.getArguments().size()) {
                error("Функция '" + ref.getName() + "' ожидает " + s.getParamCount()
                        + " аргумент(ов), передано " + node.getArguments().size(), node);
            }
        }
    }

    @Override
    public void visit(ArrayAccessNode node) {
        node.getArrayRef().accept(this);
        node.getIndex().accept(this);
    }

    @Override
    public void visit(DotNameAccessNode node) {
        node.getTupleRef().accept(this);
    }

    @Override
    public void visit(DotIndexAccessNode node) {
        node.getTupleRef().accept(this);
    }

    // ====== Expressions ======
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
        for (ExpressionNode e : node.getElements()) {
            e.accept(this);
        }
    }

    @Override
    public void visit(TupleLiteralNode node) {
        for (TupleElementNode e : node.getElements()) {
            e.accept(this);
        }
    }

    @Override
    public void visit(TupleElementNode node) {
        node.getValue().accept(this);
    }

    // ====== Functions ======
    @Override
    public void visit(FuncLiteralNode node) {
        scope.push();
        for (String p : node.getParameters()) {
            if (scope.isDeclaredLocally(p)) {
                error("Повторяющийся параметр функции '" + p + "'", node);
            } else {
                scope.declare(Symbol.variable(p, node));
            }
        }
        funcDepth++;
        node.getBody().accept(this);
        funcDepth--;
        scope.pop();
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