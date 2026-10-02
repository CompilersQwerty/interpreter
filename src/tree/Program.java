package tree;

import java.util.ArrayList;
import java.util.List;

public class Program {
    private final List<Expr> expressions;

    public Program() {
        this.expressions = new ArrayList<>();
    }

    public void addExpression(Expr expr) {
        expressions.add(expr);
    }

    public List<Expr> getExpressions() {
        return expressions;
    }

    public void print(int indent) {
        System.out.println(" ".repeat(indent) + "Program:");
        for (Expr expr : expressions) {
            expr.print(indent + 2);
        }
    }
}