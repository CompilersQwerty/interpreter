
import java.util.List;
import lexer.Lexer;
import lexer.Token;
public class Main {
    public static void main(String[] args) {
        String code = """
            //asdfgh
            var x := 42 //asda
            var y := 3.14;
            if x > 10 =>
                print "Hello"
            end
            var arr := [1, 2, 3]
            for i in 1..10 loop
                print i
            end
            """;

        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.scanTokens();

        for (Token token : tokens) {
            System.out.println(token);
        }
    }
}