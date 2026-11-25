package semantic;

import tree.*;
import tree.Expressions.*;
import tree.Interface.*;
import tree.Literals.*;
import tree.References.*;
import tree.Statements.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Оптимизации AST. Возвращает НОВОЕ дерево (исходное не модифицируется).
 * Реализовано:
 *  1. Constant folding: +, -, *, /, and, or, xor, not, <, <=, >, >=, =, /=,
 *     унарные + и -, конкатенация строк +.
 *  2. Dead code elimination: код после return/exit в блоке отбрасывается.
 *  3. Схлопывание if (literal) с сохранением области видимости выбранного блока.
 *  4. Удаление неиспользуемых переменных: VarDefNode, имя которого не встречается
 *     в usedVariables, выкидывается — но только если инициализатор безопасен
 *     (null или литерал). Если инициализатор — вызов функции, переменная остаётся,
 *     чтобы не потерять побочный эффект.
 */
public class OptimizeVisitor implements NodeVisitor {

    private final Set<String> usedVariables;

    public OptimizeVisitor(Set<String> usedVariables) {
        this.usedVariables = usedVariables;
    }

    /** Program / Block */
    @Override
    public Node visit(ProgramNode node) {
        List<StatementNode> out = new ArrayList<>();
        for (StatementNode s : node.getStatements()) {
            appendStatements(out, s);
        }
        return new ProgramNode(out);
    }

    @Override
    public Node visit(BlockNode node) {
        List<StatementNode> out = new ArrayList<>();
        boolean terminated = false;
        for (StatementNode s : node.getStatements()) {
            if (terminated) break; // Оптимизация 2
            int before = out.size();
            appendStatements(out, s);
            /** Проверяем, что последний добавленный statement  терминатор */
            for (int i = before; i < out.size(); i++) {
                StatementNode optimized = out.get(i);
                if (optimized instanceof ReturnNode || optimized instanceof ExitNode) {
                    terminated = true;
                    break;
                }
            }
        }
        return new BlockNode(out);
    }

    /** Оптимизирует оператор. Непустой блок нельзя вклеивать в родительский scope. */
    private void appendStatements(List<StatementNode> out, StatementNode s) {
        Node optimized = NodeDispatcher.dispatch(s, this);
        if (optimized instanceof BlockNode block) {
            if (!block.getStatements().isEmpty()) {
                throw new IllegalStateException("Оптимизатор не может раскрыть непустой блок");
            }
        } else {
            out.add((StatementNode) optimized);
        }
    }

    /** Declarations */
    @Override
    public Node visit(DeclarationNode node) {
        /** Для оставшихся переменных после чистки */
        List<VarDefNode> defs = new ArrayList<>();
        for (VarDefNode d : node.getVariables()) {
            /** Оптимизация 4: удаление неиспользуемых переменных */
            boolean isUsed = usedVariables.contains(d.getName());

            /** Безлпасно удалять только если литералы или отсутствует нинциализатор */
            boolean hasSafeInit = d.getInitialValue() == null
                    || d.getInitialValue() instanceof IntLiteralNode
                    || d.getInitialValue() instanceof RealLiteralNode
                    || d.getInitialValue() instanceof StringLiteralNode
                    || d.getInitialValue() instanceof BoolLiteralNode
                    || d.getInitialValue() instanceof NoneLiteralNode;
            /** Неиспользуемую переменную не добавляем */
            if (!isUsed && hasSafeInit) {
                continue;
            }
            defs.add((VarDefNode) NodeDispatcher.dispatch(d, this));
        }

        if (defs.isEmpty()) {
            return new BlockNode(new ArrayList<>());
        }
        return new DeclarationNode(defs);
    }

    @Override
    public Node visit(VarDefNode node) {
        ExpressionNode init = node.getInitialValue() == null
                ? null
                : (ExpressionNode) NodeDispatcher.dispatch(node.getInitialValue(), this);
        return new VarDefNode(node.getName(), init);
    }

    @Override
    public Node visit(AssignmentNode node) {
        ReferenceNode target = (ReferenceNode) NodeDispatcher.dispatch(node.getTarget(), this);
        ExpressionNode value  = (ExpressionNode) NodeDispatcher.dispatch(node.getValue(), this);
        return new AssignmentNode(target, value);
    }

    @Override
    public Node visit(ReturnNode node) {
        ExpressionNode value = node.getValue() == null
                ? null
                : (ExpressionNode) NodeDispatcher.dispatch(node.getValue(), this);
        return new ReturnNode(value);
    }

    @Override
    public Node visit(ExitNode node) {
        return node;
    }

    @Override
    public Node visit(PrintNode node) {
        List<ExpressionNode> out = new ArrayList<>();
        for (ExpressionNode e : node.getExpressions()) {
            out.add((ExpressionNode) NodeDispatcher.dispatch(e, this));
        }
        return new PrintNode(out);
    }

    /** If: Оптимизация 3 */
    @Override
    public Node visit(IfNode node) {
        ExpressionNode cond = (ExpressionNode) NodeDispatcher.dispatch(node.getCondition(), this);
        if (cond instanceof BoolLiteralNode b) {
            if (b.getValue()) {
                BlockNode chosen = (BlockNode) NodeDispatcher.dispatch(node.getThenBody(), this);
                return new IfNode(cond, chosen, null);
            } else if (node.getElseBody() != null) {
                BlockNode chosen = (BlockNode) NodeDispatcher.dispatch(node.getElseBody(), this);
                return new IfNode(new BoolLiteralNode(true), chosen, null);
            } else {
                return new BlockNode(new ArrayList<>());
            }
        }
        BlockNode thenBody = (BlockNode) NodeDispatcher.dispatch(node.getThenBody(), this);
        BlockNode elseBody = node.getElseBody() == null
                ? null
                : (BlockNode) NodeDispatcher.dispatch(node.getElseBody(), this);
        return new IfNode(cond, thenBody, elseBody);
    }

    @Override
    public Node visit(IfShortNode node) {
        ExpressionNode cond = (ExpressionNode) NodeDispatcher.dispatch(node.getCondition(), this);
        if (cond instanceof BoolLiteralNode b && !b.getValue()) {
            return new BlockNode(new ArrayList<>());
        }
        BlockNode body = (BlockNode) NodeDispatcher.dispatch(node.getBody(), this);
        return new IfShortNode(cond, body);
    }

    /** Loops */
    @Override
    public Node visit(WhileLoopNode node) {
        ExpressionNode cond = (ExpressionNode) NodeDispatcher.dispatch(node.getCondition(), this);
        BlockNode body = (BlockNode) NodeDispatcher.dispatch(node.getBody(), this);
        return new WhileLoopNode(cond, body);
    }

    @Override
    public Node visit(ForLoopNode node) {
        ForHeaderNode header = node.getHeader() == null
                ? null
                : (ForHeaderNode) NodeDispatcher.dispatch(node.getHeader(), this);
        BlockNode body = (BlockNode) NodeDispatcher.dispatch(node.getBody(), this);
        return new ForLoopNode(header, body);
    }

    @Override
    public Node visit(ForHeaderNode node) {
        ExpressionNode start = node.getCollectionOrStart() == null
                ? null
                : (ExpressionNode) NodeDispatcher.dispatch(node.getCollectionOrStart(), this);
        ExpressionNode end = node.getRangeEnd() == null
                ? null
                : (ExpressionNode) NodeDispatcher.dispatch(node.getRangeEnd(), this);
        return new ForHeaderNode(node.getVarName(), start, end);
    }

    /** Expressions: Оптимизация 1 */
    @Override
    public Node visit(BinaryOpNode node) {
        ExpressionNode l = (ExpressionNode) NodeDispatcher.dispatch(node.getLeft(), this);
        ExpressionNode r = (ExpressionNode) NodeDispatcher.dispatch(node.getRight(), this);
        String op = node.getOperator();

        if (l instanceof IntLiteralNode li && r instanceof IntLiteralNode ri) {
            Integer folded = foldInt(op, li.getValue(), ri.getValue());
            if (folded != null) return new IntLiteralNode(folded);
            Boolean cmp = foldIntCmp(op, li.getValue(), ri.getValue());
            if (cmp != null) return new BoolLiteralNode(cmp);
        }
        if (l instanceof BoolLiteralNode lb && r instanceof BoolLiteralNode rb) {
            Boolean folded = foldBool(op, lb.getValue(), rb.getValue());
            if (folded != null) return new BoolLiteralNode(folded);
        }
        if ("+".equals(op) && l instanceof StringLiteralNode ls && r instanceof StringLiteralNode rs) {
            return new StringLiteralNode(ls.getValue() + rs.getValue());
        }
        if (l instanceof RealLiteralNode lr && r instanceof RealLiteralNode rr) {
            Double folded = foldReal(op, lr.getValue(), rr.getValue());
            if (folded != null) return new RealLiteralNode(folded);
            Boolean cmp = foldRealCmp(op, lr.getValue(), rr.getValue());
            if (cmp != null) return new BoolLiteralNode(cmp);
        }
        if (l instanceof IntLiteralNode li2 && r instanceof RealLiteralNode rr2) {
            Double folded = foldReal(op, li2.getValue(), rr2.getValue());
            if (folded != null) return new RealLiteralNode(folded);
            Boolean cmp = foldRealCmp(op, li2.getValue(), rr2.getValue());
            if (cmp != null) return new BoolLiteralNode(cmp);
        }
        if (l instanceof RealLiteralNode lr2 && r instanceof IntLiteralNode ri2) {
            Double folded = foldReal(op, lr2.getValue(), ri2.getValue());
            if (folded != null) return new RealLiteralNode(folded);
            Boolean cmp = foldRealCmp(op, lr2.getValue(), ri2.getValue());
            if (cmp != null) return new BoolLiteralNode(cmp);
        }
        return new BinaryOpNode(op, l, r);
    }

    @Override
    public Node visit(UnaryOpNode node) {
        ExpressionNode e = (ExpressionNode) NodeDispatcher.dispatch(node.getOperand(), this);
        String op = node.getOperator();
        if (e instanceof IntLiteralNode li) {
            if ("-".equals(op)) return new IntLiteralNode(-li.getValue());
            if ("+".equals(op)) return li;
        }
        if (e instanceof RealLiteralNode rl) {
            if ("-".equals(op)) return new RealLiteralNode(-rl.getValue());
            if ("+".equals(op)) return rl;
        }
        if (e instanceof BoolLiteralNode b && "not".equals(op)) {
            return new BoolLiteralNode(!b.getValue());
        }
        return new UnaryOpNode(op, e);
    }

    @Override
    public Node visit(IsTypeNode node) {
        ReferenceNode ref = (ReferenceNode) NodeDispatcher.dispatch(node.getReference(), this);
        if (ref instanceof IntLiteralNode)    return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.INT);
        if (ref instanceof RealLiteralNode)   return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.REAL);
        if (ref instanceof StringLiteralNode) return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.STRING);
        if (ref instanceof BoolLiteralNode)   return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.BOOL);
        if (ref instanceof NoneLiteralNode)   return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.NONE);
        if (ref instanceof ArrayLiteralNode)  return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.ARRAY);
        if (ref instanceof TupleLiteralNode)  return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.TUPLE);
        if (ref instanceof FuncLiteralNode)   return new BoolLiteralNode(node.getTypeIndicator() == TypeIndicator.FUNC);
        return new IsTypeNode(ref, node.getTypeIndicator());
    }

    @Override
    public Node visit(FuncBodyBlockNode node) {
        BlockNode body = (BlockNode) NodeDispatcher.dispatch(node.getBody(), this);
        return new FuncBodyBlockNode(body);
    }

    @Override
    public Node visit(FuncBodyExprNode node) {
        ExpressionNode expr = (ExpressionNode) NodeDispatcher.dispatch(node.getExpression(), this);
        return new FuncBodyExprNode(expr);
    }

    // ====== References ======
    @Override
    public Node visit(VariableRefNode node) {
        return node;
    }

    @Override
    public Node visit(ArrayAccessNode node) {
        ReferenceNode arr = (ReferenceNode) NodeDispatcher.dispatch(node.getArrayRef(), this);
        ExpressionNode idx = (ExpressionNode) NodeDispatcher.dispatch(node.getIndex(), this);
        return new ArrayAccessNode(arr, idx);
    }

    @Override
    public Node visit(FunctionCallNode node) {
        ReferenceNode f = (ReferenceNode) NodeDispatcher.dispatch(node.getFuncRef(), this);
        List<ExpressionNode> args = new ArrayList<>();
        for (ExpressionNode a : node.getArguments()) {
            args.add((ExpressionNode) NodeDispatcher.dispatch(a, this));
        }
        return new FunctionCallNode(f, args);
    }

    @Override
    public Node visit(DotNameAccessNode node) {
        ReferenceNode t = (ReferenceNode) NodeDispatcher.dispatch(node.getTupleRef(), this);
        return new DotNameAccessNode(t, node.getFieldName());
    }

    @Override
    public Node visit(DotIndexAccessNode node) {
        ReferenceNode t = (ReferenceNode) NodeDispatcher.dispatch(node.getTupleRef(), this);
        return new DotIndexAccessNode(t, node.getFieldIndex());
    }

    /** Literals */
    @Override public Node visit(IntLiteralNode node)    { return node; }
    @Override public Node visit(RealLiteralNode node)   { return node; }
    @Override public Node visit(StringLiteralNode node) { return node; }
    @Override public Node visit(BoolLiteralNode node)   { return node; }
    @Override public Node visit(NoneLiteralNode node)   { return node; }

    @Override
    public Node visit(ArrayLiteralNode node) {
        List<ExpressionNode> out = new ArrayList<>();
        for (ExpressionNode e : node.getElements()) {
            out.add((ExpressionNode) NodeDispatcher.dispatch(e, this));
        }
        return new ArrayLiteralNode(out);
    }

    @Override
    public Node visit(TupleLiteralNode node) {
        List<TupleElementNode> out = new ArrayList<>();
        for (TupleElementNode e : node.getElements()) {
            out.add((TupleElementNode) NodeDispatcher.dispatch(e, this));
        }
        return new TupleLiteralNode(out);
    }

    @Override
    public Node visit(TupleElementNode node) {
        ExpressionNode v = (ExpressionNode) NodeDispatcher.dispatch(node.getValue(), this);
        return new TupleElementNode(node.getName(), v);
    }

    @Override
    public Node visit(FuncLiteralNode node) {
        FuncBodyNode body = (FuncBodyNode) NodeDispatcher.dispatch(node.getBody(), this);
        return new FuncLiteralNode(node.getParameters(), body);
    }

    /** Вспомогательные свёртки */
    private static Integer foldInt(String op, int a, int b) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b == 0 ? null : Math.floorDiv(a, b);
            default:  return null;
        }
    }

    private static Boolean foldIntCmp(String op, int a, int b) {
        switch (op) {
            case "<":  return a < b;
            case "<=": return a <= b;
            case ">":  return a > b;
            case ">=": return a >= b;
            case "=":  return a == b;
            case "/=": return a != b;
            default:   return null;
        }
    }

    private static Double foldReal(String op, double a, double b) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b == 0 ? null : a / b;
            default:  return null;
        }
    }

    private static Boolean foldRealCmp(String op, double a, double b) {
        switch (op) {
            case "<":  return a < b;
            case "<=": return a <= b;
            case ">":  return a > b;
            case ">=": return a >= b;
            case "=":  return a == b;
            case "/=": return a != b;
            default:   return null;
        }
    }

    private static Boolean foldBool(String op, boolean a, boolean b) {
        switch (op) {
            case "and": return a && b;
            case "or":  return a || b;
            case "xor": return a ^ b;
            default:    return null;
        }
    }
}
