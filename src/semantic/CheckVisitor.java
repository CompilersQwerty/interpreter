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
 * Проверяет семантику, копит ощибки, AST не модифицирует.
 * Реализованные проверки:
 *  1. exit вне цикла
 *  2. return вне функции
 *  3. Declaration-before-use (переменные и функции)
 *  4. Дубликат объявления в одной области видимости.
 */
public class CheckVisitor implements Visitor {

    /**Стек областей видимости*/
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

    /** обход всех statements верхнего уровня */
    @Override
    public void visit(ProgramNode node) {
        for (StatementNode s : node.getStatements()) {
            s.accept(this);
        }
    }

    /**Вход в новую область видимости. При входе в создается новая область видимости, при выходе она закрывается*/
    @Override
    public void visit(BlockNode node) {
        scope.push();
        for (StatementNode s : node.getStatements()) {
            s.accept(this);
        }
        scope.pop();
    }

    /** Обработка объявлений */

    /**Прохождение по всем переменным в пачке объявлений*/
    @Override
    public void visit(DeclarationNode node) {
        for (VarDefNode def : node.getVariables()) {
            def.accept(this);
        }
    }

    /**Провекрка одной переменной*/
    @Override
    public void visit(VarDefNode node) {

        /** Проверка на то что переменная еще не объявлена */
        if (scope.isDeclaredLocally(node.getName())) {
            error("Повторное объявление переменной '" + node.getName() + "' в этой области видимости", node);
        } else {
            /**Регистрируем переменную в таблице символов текущей области*/
            scope.declare(Symbol.variable(node.getName(), node));
        }
        /**Проверяем  инициализатор переменной*/
        if (node.getInitialValue() != null) {
            node.getInitialValue().accept(this);
        }
    }

    /**Assignment: проверка обеих сторон*/
    @Override
    public void visit(AssignmentNode node) {
        node.getTarget().accept(this);
        node.getValue().accept(this);
    }

    /** Проверка Return */
    @Override
    public void visit(ReturnNode node) {
        if (funcDepth == 0) {
            error("'return' вне тела функции", node);
        }
        if (node.getValue() != null) {
            node.getValue().accept(this);
        }
    }

    /** Проверка Exit */
    @Override
    public void visit(ExitNode node) {
        if (loopDepth == 0) {
            error("exit вне цикла", node);
        }
    }

    /** Проверка Print */
    @Override
    public void visit(PrintNode node) {
        for (ExpressionNode e : node.getExpressions()) {
            e.accept(this);
        }
    }

    /** Проверка Conditions */
    @Override
    public void visit(IfNode node) {
        node.getCondition().accept(this);
        node.getThenBody().accept(this);
        if (node.getElseBody() != null) {
            node.getElseBody().accept(this);
        }
    }
    /** Проверка IfShortNode*/
    @Override
    public void visit(IfShortNode node) {
        node.getCondition().accept(this);
        node.getBody().accept(this);
    }

    /** Проверка Loop */
    @Override
    public void visit(WhileLoopNode node) {
        /** Проверка условия */
        node.getCondition().accept(this);
        /** Заходим в тело цикла, увеличиваем глубину*/
        loopDepth++;
        /** Проверяем тело цикла */
        node.getBody().accept(this);
        /**При выходе из цикла уменьшаем глубину*/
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

    /** Проверка References */
    @Override
    public void visit(VariableRefNode node) {
        if (scope.lookup(node.getName()) == null) {
            error("Использование необъявленной переменной '" + node.getName() + "'", node);
        }
    }
    /**Проверка на то что функция объявлена, в нее передано правильное количество аргументов*/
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

    /**Проверка функции для получения элемента из массива по индексу */
    @Override
    public void visit(ArrayAccessNode node) {
        node.getArrayRef().accept(this);
        node.getIndex().accept(this);
    }

    /**Проверка именнованого поля кортежа*/
    @Override
    public void visit(DotNameAccessNode node) {
        node.getTupleRef().accept(this);
    }
    /** Проверка доступа к безымянному полю кортежа по номеру*/
    @Override
    public void visit(DotIndexAccessNode node) {
        node.getTupleRef().accept(this);
    }

    /** Проверка Expression*/

    /** Проверка бинарных выражений*/
    @Override
    public void visit(BinaryOpNode node) {
        node.getLeft().accept(this);
        node.getRight().accept(this);
    }
    /** Проверка унарных выражений */
    @Override
    public void visit(UnaryOpNode node) {
        node.getOperand().accept(this);
    }
    /** Проверка is type */
    @Override
    public void visit(IsTypeNode node) {
        node.getReference().accept(this);
    }

    /** Проверка Literals*/
    @Override public void visit(IntLiteralNode node) {}
    @Override public void visit(RealLiteralNode node) {}
    @Override public void visit(StringLiteralNode node) {}
    @Override public void visit(BoolLiteralNode node) {}
    @Override public void visit(NoneLiteralNode node) {}
    /** Проверяет все элементы массива */
    @Override
    public void visit(ArrayLiteralNode node) {
        for (ExpressionNode e : node.getElements()) {
            e.accept(this);
        }
    }

    /** Проверяет все элементы кортежа */
    @Override
    public void visit(TupleLiteralNode node) {
        for (TupleElementNode e : node.getElements()) {
            e.accept(this);
        }
    }
    /** Проверка одного элемента кортежа */
    @Override
    public void visit(TupleElementNode node) {
        node.getValue().accept(this);
    }

    /** Проверка Functions */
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
        int enclosingLoopDepth = loopDepth;
        loopDepth = 0; // exit внутри функции не может завершить цикл вызывающего кода
        funcDepth++;
        try {
            node.getBody().accept(this);
        } finally {
            funcDepth--;
            loopDepth = enclosingLoopDepth;
            scope.pop();
        }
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
