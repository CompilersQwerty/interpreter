package tree;

public class BinaryExpr implements Expr {
    public final Expr left;
    public final String operator; // "+", "-"
    public final Expr right;

    public BinaryExpr(Expr left, String operator, Expr right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public void print(int indent) {
        System.out.println(" ".repeat(indent) + "BinaryExpr: " + operator);
        left.print(indent + 2);
        right.print(indent + 2);
    }
}