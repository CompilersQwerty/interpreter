package tree;

public class IntLiteral implements Expr {
    public final int value;

    public IntLiteral(int value) {
        this.value = value;
    }

    @Override
    public void print(int indent) {
        System.out.println(" ".repeat(indent) + "IntLiteral: " + value);
    }
}