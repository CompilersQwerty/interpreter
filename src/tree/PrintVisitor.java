package tree;

import tree.Expressions.*;
import tree.Interface.Visitor;
import tree.Literals.*;
import tree.References.*;
import tree.Statements.*;

public class PrintVisitor implements Visitor {
    private int indentLevel = 0;
    private static final String INDENT = "  "; // Два пробела на уровень

    private void printIndent() {
        for (int i = 0; i < indentLevel; i++) {
            System.out.print(INDENT);
        }
    }

    private void printNode(String label) {
        printIndent();
        System.out.println(label);
    }

    // === PROGRAM ===
    @Override
    public void visit(ProgramNode node) {
        printNode("[Program] Операторов: " + node.getStatements().size());
        indentLevel++;
        for (var stmt : node.getStatements()) {
            stmt.accept(this);
        }
        indentLevel--;
    }

    // === STATEMENTS ===
    @Override
    public void visit(DeclarationNode node) {
        printNode("[Declaration] Переменных: " + node.getVariables().size());
        indentLevel++;
        for (var varDef : node.getVariables()) {
            varDef.accept(this);
        }
        indentLevel--;
    }

    @Override
    public void visit(VarDefNode node) {
        printNode("[VarDef] Имя: '" + node.getName() + "'");
        if (node.getInitialValue() != null) {
            indentLevel++;
            node.getInitialValue().accept(this);
            indentLevel--;
        } else {
            printIndent();
            System.out.println("  (без начального значения)");
        }
    }

    @Override
    public void visit(AssignmentNode node) {
        printNode("[Assignment]");
        indentLevel++;
        printIndent();
        System.out.println("Цель:");
        indentLevel++;
        node.getTarget().accept(this);
        indentLevel--;
        printIndent();
        System.out.println("Значение:");
        indentLevel++;
        node.getValue().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(PrintNode node) {
        printNode("[Print] Выражений: " + node.getExpressions().size());
        indentLevel++;
        for (var expr : node.getExpressions()) {
            expr.accept(this);
        }
        indentLevel--;
    }

    // === REFERENCES ===
    @Override
    public void visit(VariableRefNode node) {
        printNode("[VariableRef] '" + node.getName() + "'");
    }

    @Override
    public void visit(ArrayAccessNode node) {
        printNode("[ArrayAccess]");
        indentLevel++;
        printIndent();
        System.out.println("Массив:");
        indentLevel++;
        node.getArrayRef().accept(this);
        indentLevel--;
        printIndent();
        System.out.println("Индекс:");
        indentLevel++;
        node.getIndex().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(FunctionCallNode node) {
        printNode("[FunctionCall] Аргументов: " + node.getArguments().size());
        indentLevel++;
        printIndent();
        System.out.println("Функция:");
        indentLevel++;
        node.getFuncRef().accept(this);
        indentLevel--;
        for (var arg : node.getArguments()) {
            printIndent();
            System.out.println("Аргумент:");
            indentLevel++;
            arg.accept(this);
            indentLevel--;
        }
        indentLevel--;
    }

    @Override
    public void visit(DotNameAccessNode node) {
        printNode("[DotNameAccess] Поле: '" + node.getFieldName() + "'");
        indentLevel++;
        printIndent();
        System.out.println("Объект:");
        indentLevel++;
        node.getTupleRef().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(DotIndexAccessNode node) {
        printNode("[DotIndexAccess] Индекс: " + node.getFieldIndex());
        indentLevel++;
        printIndent();
        System.out.println("Объект:");
        indentLevel++;
        node.getTupleRef().accept(this);
        indentLevel--;
        indentLevel--;
    }

    // === EXPRESSIONS ===
    @Override
    public void visit(BinaryOpNode node) {
        printNode("[BinaryOp] Оператор: '" + node.getOperator() + "'");
        indentLevel++;
        printIndent();
        System.out.println("Левый операнд:");
        indentLevel++;
        node.getLeft().accept(this);
        indentLevel--;
        printIndent();
        System.out.println("Правый операнд:");
        indentLevel++;
        node.getRight().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(UnaryOpNode node) {
        printNode("[UnaryOp] Оператор: '" + node.getOperator() + "'");
        indentLevel++;
        printIndent();
        System.out.println("Операнд:");
        indentLevel++;
        node.getOperand().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(IsTypeNode node) {
        printNode("[IsType] Тип: " + node.getTypeIndicator());
        indentLevel++;
        printIndent();
        System.out.println("Ссылка:");
        indentLevel++;
        node.getReference().accept(this);
        indentLevel--;
        indentLevel--;
    }

    // === LITERALS ===
    @Override
    public void visit(IntLiteralNode node) {
        printNode("[IntLiteral] " + node.getValue());
    }

    @Override
    public void visit(RealLiteralNode node) {
        printNode("[RealLiteral] " + node.getValue());
    }

    @Override
    public void visit(StringLiteralNode node) {
        printNode("[StringLiteral] \"" + node.getValue() + "\"");
    }

    @Override
    public void visit(BoolLiteralNode node) {
        printNode("[BoolLiteral] " + node.getValue());
    }

    @Override
    public void visit(NoneLiteralNode node) {
        printNode("[NoneLiteral] none");
    }
    @Override
    public void visit(BlockNode node) {
        printNode("[Block] Операторов: " + node.getStatements().size());
        indentLevel++;
        for (var stmt : node.getStatements()) {
            stmt.accept(this);
        }
        indentLevel--;
    }

    @Override
    public void visit(IfNode node) {
        printNode("[If]");
        indentLevel++;
        printIndent();
        System.out.println("Условие:");
        indentLevel++;
        node.getCondition().accept(this);
        indentLevel--;
        printIndent();
        System.out.println("Then:");
        indentLevel++;
        node.getThenBody().accept(this);
        indentLevel--;
        if (node.getElseBody() != null) {
            printIndent();
            System.out.println("Else:");
            indentLevel++;
            node.getElseBody().accept(this);
            indentLevel--;
        }
        indentLevel--;
    }

    @Override
    public void visit(IfShortNode node) {
        printNode("[IfShort]");
        indentLevel++;
        printIndent();
        System.out.println("Условие:");
        indentLevel++;
        node.getCondition().accept(this);
        indentLevel--;
        printIndent();
        System.out.println("Тело:");
        indentLevel++;
        node.getBody().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(WhileLoopNode node) {
        printNode("[WhileLoop]");
        indentLevel++;
        printIndent();
        System.out.println("Условие:");
        indentLevel++;
        node.getCondition().accept(this);
        indentLevel--;
        printIndent();
        System.out.println("Тело:");
        indentLevel++;
        node.getBody().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(ForLoopNode node) {
        printNode("[ForLoop]");
        indentLevel++;
        if (node.getHeader() != null) {
            printIndent();
            System.out.println("Заголовок:");
            indentLevel++;
            node.getHeader().accept(this);
            indentLevel--;
        } else {
            printIndent();
            System.out.println("(бесконечный цикл)");
        }
        printIndent();
        System.out.println("Тело:");
        indentLevel++;
        node.getBody().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(ForHeaderNode node) {
        printNode("[ForHeader] Переменная: " + (node.getVarName() != null ? "'" + node.getVarName() + "'" : "null"));
        indentLevel++;
        printIndent();
        System.out.println("Коллекция/Начало:");
        indentLevel++;
        node.getCollectionOrStart().accept(this);
        indentLevel--;
        if (node.getRangeEnd() != null) {
            printIndent();
            System.out.println("Конец диапазона:");
            indentLevel++;
            node.getRangeEnd().accept(this);
            indentLevel--;
        }
        indentLevel--;
    }

    @Override
    public void visit(ExitNode node) {
        printNode("[Exit]");
    }

    @Override
    public void visit(ReturnNode node) {
        printNode("[Return]");
        if (node.getValue() != null) {
            indentLevel++;
            node.getValue().accept(this);
            indentLevel--;
        }
    }
    @Override
    public void visit(ArrayLiteralNode node) {
        printNode("[ArrayLiteral] Элементов: " + node.getElements().size());
        indentLevel++;
        for (var elem : node.getElements()) {
            printIndent();
            System.out.println("Элемент:");
            indentLevel++;
            elem.accept(this);
            indentLevel--;
        }
        indentLevel--;
    }

    @Override
    public void visit(TupleLiteralNode node) {
        printNode("[TupleLiteral] Элементов: " + node.getElements().size());
        indentLevel++;
        for (var elem : node.getElements()) {
            elem.accept(this);
        }
        indentLevel--;
    }

    @Override
    public void visit(TupleElementNode node) {
        if (node.getName() != null) {
            printNode("[TupleElement] Имя: '" + node.getName() + "'");
        } else {
            printNode("[TupleElement] (безымянный)");
        }
        indentLevel++;
        node.getValue().accept(this);
        indentLevel--;
    }

    @Override
    public void visit(FuncLiteralNode node) {
        printNode("[FuncLiteral] Параметров: " + node.getParameters().size());
        indentLevel++;
        printIndent();
        System.out.println("Тело:");
        indentLevel++;
        node.getBody().accept(this);
        indentLevel--;
        indentLevel--;
    }

    @Override
    public void visit(FuncBodyBlockNode node) {
        printNode("[FuncBodyBlock]");
        indentLevel++;
        node.getBody().accept(this);
        indentLevel--;
    }

    @Override
    public void visit(FuncBodyExprNode node) {
        printNode("[FuncBodyExpr]");
        indentLevel++;
        node.getExpression().accept(this);
        indentLevel--;
    }
}