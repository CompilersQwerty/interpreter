package runtime;

import tree.*;
import tree.Expressions.*;
import tree.Interface.*;
import tree.Literals.*;
import tree.References.*;
import tree.Statements.*;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Выполняет AST, созданное Parser. Значение последнего выражения хранится в result. */
public class Interpreter implements Visitor {
    private static final class ReturnFlow extends RuntimeException {
        final Object value;
        ReturnFlow(Object value) { this.value = value; }
    }

    private static final class ExitFlow extends RuntimeException {}

    private final PrintStream output;
    private Environment environment = new Environment(null);
    private Object result;
    private int functionDepth;
    private int loopDepth;

    public Interpreter(PrintStream output) {
        this.output = Objects.requireNonNull(output);
    }

    public void run(ProgramNode program) {
        environment = new Environment(null);
        functionDepth = 0;
        loopDepth = 0;
        program.accept(this);
    }

    private Object evaluate(ExpressionNode expression) {
        expression.accept(this);
        return result;
    }

    private void execute(BlockNode block) {
        Environment previous = environment;
        environment = new Environment(previous);
        try {
            block.accept(this);
        } finally {
            environment = previous;
        }
    }

    private static boolean booleanValue(Object value) {
        if (!(value instanceof Boolean flag)) {
            throw new RuntimeError("Ожидалось логическое значение, получено " + typeName(value));
        }
        return flag;
    }

    private static Number number(Object value) {
        if (!(value instanceof Integer) && !(value instanceof Double)) {
            throw new RuntimeError("Ожидалось число, получено " + typeName(value));
        }
        return (Number) value;
    }

    private static String typeName(Object value) {
        if (value == null) return "none";
        if (value instanceof Integer) return "int";
        if (value instanceof Double) return "real";
        if (value instanceof String) return "string";
        if (value instanceof Boolean) return "bool";
        if (value instanceof ArrayValue) return "array";
        if (value instanceof TupleValue) return "tuple";
        if (value instanceof FunctionValue) return "func";
        throw new RuntimeError("Неизвестное значение " + value.getClass().getName());
    }

    private static String display(Object value) {
        if (value == null) return "none";
        if (value instanceof Boolean flag) return flag ? "true" : "false";
        if (value instanceof FunctionValue) return "<func>";
        if (value instanceof ArrayValue array) {
            List<String> parts = new ArrayList<>();
            for (Object element : array.snapshot()) parts.add(display(element));
            return "[" + String.join(", ", parts) + "]";
        }
        if (value instanceof TupleValue tuple) {
            List<String> parts = new ArrayList<>();
            for (Object element : tuple.snapshot()) parts.add(display(element));
            return "{" + String.join(", ", parts) + "}";
        }
        return value.toString();
    }

    private static Object arithmetic(String operator, Object left, Object right) {
        if (operator.equals("+") && left instanceof String a && right instanceof String b) return a + b;
        if (operator.equals("+") && left instanceof TupleValue a && right instanceof TupleValue b) return a.merge(b);
        Number a = number(left);
        Number b = number(right);
        boolean integers = a instanceof Integer && b instanceof Integer;
        if (operator.equals("/") && b.doubleValue() == 0.0) throw new RuntimeError("Деление на ноль");
        if (integers) {
            int x = a.intValue(), y = b.intValue();
            return switch (operator) {
                case "+" -> x + y;
                case "-" -> x - y;
                case "*" -> x * y;
                case "/" -> Math.floorDiv(x, y);
                default -> throw new RuntimeError("Неизвестная операция '" + operator + "'");
            };
        }
        double x = a.doubleValue(), y = b.doubleValue();
        return switch (operator) {
            case "+" -> x + y;
            case "-" -> x - y;
            case "*" -> x * y;
            case "/" -> x / y;
            default -> throw new RuntimeError("Неизвестная операция '" + operator + "'");
        };
    }

    private static boolean compare(String operator, Object left, Object right) {
        if (operator.equals("=") || operator.equals("/=") || operator.equals("!=")) {
            boolean equal;
            if (left instanceof Number && right instanceof Number) {
                equal = number(left).doubleValue() == number(right).doubleValue();
            } else {
                equal = Objects.equals(left, right);
            }
            return operator.equals("=") ? equal : !equal;
        }
        double a = number(left).doubleValue(), b = number(right).doubleValue();
        return switch (operator) {
            case "<" -> a < b;
            case "<=" -> a <= b;
            case ">" -> a > b;
            case ">=" -> a >= b;
            default -> throw new RuntimeError("Неизвестное сравнение '" + operator + "'");
        };
    }

    private void assign(ReferenceNode target, Object value) {
        if (target instanceof VariableRefNode variable) {
            environment.assign(variable.getName(), value);
        } else if (target instanceof ArrayAccessNode access) {
            Object array = evaluate(access.getArrayRef());
            if (!(array instanceof ArrayValue values)) throw new RuntimeError("Присваивание по индексу требует массив");
            values.set(evaluate(access.getIndex()), value);
        } else if (target instanceof DotNameAccessNode access) {
            Object tuple = evaluate(access.getTupleRef());
            if (!(tuple instanceof TupleValue values)) throw new RuntimeError("Присваивание поля требует кортеж");
            values.set(access.getFieldName(), value);
        } else if (target instanceof DotIndexAccessNode access) {
            Object tuple = evaluate(access.getTupleRef());
            if (!(tuple instanceof TupleValue values)) throw new RuntimeError("Присваивание поля требует кортеж");
            values.set(access.getFieldIndex(), value);
        } else {
            throw new RuntimeError("Недопустимая цель присваивания");
        }
    }

    @Override public void visit(ProgramNode node) {
        for (StatementNode statement : node.getStatements()) statement.accept(this);
    }

    @Override public void visit(BlockNode node) {
        for (StatementNode statement : node.getStatements()) statement.accept(this);
    }

    @Override public void visit(DeclarationNode node) {
        for (VarDefNode variable : node.getVariables()) variable.accept(this);
    }

    @Override public void visit(VarDefNode node) {
        // Ячейка создается до вычисления инициализатора: рекурсивная функция видит себя.
        environment.declare(node.getName(), null);
        if (node.getInitialValue() != null) {
            environment.assign(node.getName(), evaluate(node.getInitialValue()));
        }
    }

    @Override public void visit(AssignmentNode node) {
        assign(node.getTarget(), evaluate(node.getValue()));
    }

    @Override public void visit(PrintNode node) {
        List<String> values = new ArrayList<>();
        for (ExpressionNode expression : node.getExpressions()) values.add(display(evaluate(expression)));
        output.println(String.join(" ", values));
    }

    @Override public void visit(IfNode node) {
        if (booleanValue(evaluate(node.getCondition()))) execute(node.getThenBody());
        else if (node.getElseBody() != null) execute(node.getElseBody());
    }

    @Override public void visit(IfShortNode node) {
        if (booleanValue(evaluate(node.getCondition()))) execute(node.getBody());
    }

    @Override public void visit(WhileLoopNode node) {
        loopDepth++;
        try {
            while (booleanValue(evaluate(node.getCondition()))) {
                try { execute(node.getBody()); }
                catch (ExitFlow exit) { break; }
            }
        } finally {
            loopDepth--;
        }
    }

    @Override public void visit(ForLoopNode node) {
        loopDepth++;
        try {
            ForHeaderNode header = node.getHeader();
            if (header == null) {
                while (true) {
                    try { execute(node.getBody()); }
                    catch (ExitFlow exit) { break; }
                }
                return;
            }
            Object start = evaluate(header.getCollectionOrStart());
            if (header.getRangeEnd() != null) {
                Object end = evaluate(header.getRangeEnd());
                if (!(start instanceof Integer first) || !(end instanceof Integer last)) {
                    throw new RuntimeError("Границы диапазона должны быть целыми числами");
                }
                int step = first <= last ? 1 : -1;
                for (int value = first; ; value += step) {
                    if (!forItem(header.getVarName(), value, node.getBody())) break;
                    if (value == last) break;
                }
            } else {
                List<Object> items;
                if (start instanceof ArrayValue array) items = array.snapshot();
                else if (start instanceof TupleValue tuple) items = tuple.snapshot();
                else throw new RuntimeError("Цикл for ожидает массив, кортеж или диапазон");
                for (Object item : items) {
                    if (!forItem(header.getVarName(), item, node.getBody())) break;
                }
            }
        } finally {
            loopDepth--;
        }
    }

    private boolean forItem(String variable, Object value, BlockNode body) {
        Environment previous = environment;
        environment = new Environment(previous);
        try {
            if (variable != null) environment.declare(variable, value);
            try {
                execute(body);
                return true;
            } catch (ExitFlow exit) {
                return false;
            }
        } finally {
            environment = previous;
        }
    }

    @Override public void visit(ForHeaderNode node) {
        throw new RuntimeError("Заголовок for не выполняется отдельно от цикла");
    }

    @Override public void visit(ReturnNode node) {
        if (functionDepth == 0) throw new RuntimeError("return вне функции");
        throw new ReturnFlow(node.getValue() == null ? null : evaluate(node.getValue()));
    }

    @Override public void visit(ExitNode node) {
        if (loopDepth == 0) throw new RuntimeError("exit вне цикла");
        throw new ExitFlow();
    }

    @Override public void visit(IntLiteralNode node) { result = node.getValue(); }
    @Override public void visit(RealLiteralNode node) { result = node.getValue(); }
    @Override public void visit(StringLiteralNode node) { result = node.getValue(); }
    @Override public void visit(BoolLiteralNode node) { result = node.getValue(); }
    @Override public void visit(NoneLiteralNode node) { result = null; }

    @Override public void visit(ArrayLiteralNode node) {
        ArrayValue array = new ArrayValue();
        int index = 1;
        for (ExpressionNode element : node.getElements()) array.set(index++, evaluate(element));
        result = array;
    }

    @Override public void visit(TupleLiteralNode node) {
        TupleValue tuple = new TupleValue();
        for (TupleElementNode element : node.getElements()) {
            tuple.add(element.getName(), evaluate(element.getValue()));
        }
        result = tuple;
    }

    @Override public void visit(TupleElementNode node) { result = evaluate(node.getValue()); }
    @Override public void visit(FuncLiteralNode node) { result = new FunctionValue(node, environment); }

    @Override public void visit(FuncBodyExprNode node) { result = evaluate(node.getExpression()); }
    @Override public void visit(FuncBodyBlockNode node) { execute(node.getBody()); result = null; }

    @Override public void visit(VariableRefNode node) { result = environment.get(node.getName()); }

    @Override public void visit(ArrayAccessNode node) {
        Object array = evaluate(node.getArrayRef());
        if (!(array instanceof ArrayValue values)) throw new RuntimeError("Индексация требует массив");
        result = values.get(evaluate(node.getIndex()));
    }

    @Override public void visit(DotNameAccessNode node) {
        Object tuple = evaluate(node.getTupleRef());
        if (!(tuple instanceof TupleValue values)) throw new RuntimeError("Доступ к полю требует кортеж");
        result = values.get(node.getFieldName());
    }

    @Override public void visit(DotIndexAccessNode node) {
        Object tuple = evaluate(node.getTupleRef());
        if (!(tuple instanceof TupleValue values)) throw new RuntimeError("Доступ к полю требует кортеж");
        result = values.get(node.getFieldIndex());
    }

    @Override public void visit(FunctionCallNode node) {
        Object callee = evaluate(node.getFuncRef());
        if (!(callee instanceof FunctionValue function)) throw new RuntimeError("Вызвать можно только функцию");
        List<String> parameters = function.literal.getParameters();
        if (parameters.size() != node.getArguments().size()) {
            throw new RuntimeError("Функция ожидает " + parameters.size() + " аргументов, получено " + node.getArguments().size());
        }
        List<Object> arguments = new ArrayList<>();
        for (ExpressionNode argument : node.getArguments()) arguments.add(evaluate(argument));
        Environment previous = environment;
        int previousLoopDepth = loopDepth;
        environment = new Environment(function.closure);
        loopDepth = 0;
        functionDepth++;
        try {
            for (int i = 0; i < parameters.size(); i++) environment.declare(parameters.get(i), arguments.get(i));
            try {
                function.literal.getBody().accept(this);
                if (!(function.literal.getBody() instanceof FuncBodyExprNode)) result = null;
            } catch (ReturnFlow flow) {
                result = flow.value;
            }
        } finally {
            functionDepth--;
            loopDepth = previousLoopDepth;
            environment = previous;
        }
    }

    @Override public void visit(IsTypeNode node) {
        Object value = evaluate(node.getReference());
        result = switch (node.getTypeIndicator()) {
            case INT -> value instanceof Integer;
            case REAL -> value instanceof Double;
            case STRING -> value instanceof String;
            case BOOL -> value instanceof Boolean;
            case NONE -> value == null;
            case ARRAY -> value instanceof ArrayValue;
            case TUPLE -> value instanceof TupleValue;
            case FUNC -> value instanceof FunctionValue;
        };
    }

    @Override public void visit(UnaryOpNode node) {
        Object value = evaluate(node.getOperand());
        result = switch (node.getOperator()) {
            case "not" -> !booleanValue(value);
            case "+" -> number(value);
            case "-" -> value instanceof Integer integer ? -integer : -number(value).doubleValue();
            default -> throw new RuntimeError("Неизвестная унарная операция '" + node.getOperator() + "'");
        };
    }

    @Override public void visit(BinaryOpNode node) {
        String operator = node.getOperator();
        Object left = evaluate(node.getLeft());
        if (operator.equals("and") && !booleanValue(left)) { result = false; return; }
        if (operator.equals("or") && booleanValue(left)) { result = true; return; }
        Object right = evaluate(node.getRight());
        result = switch (operator) {
            case "and" -> booleanValue(right);
            case "or" -> booleanValue(right);
            case "xor" -> booleanValue(left) ^ booleanValue(right);
            case "+", "-", "*", "/" -> arithmetic(operator, left, right);
            case "=", "/=", "!=", "<", "<=", ">", ">=" -> compare(operator, left, right);
            default -> throw new RuntimeError("Неизвестная бинарная операция '" + operator + "'");
        };
    }
}
