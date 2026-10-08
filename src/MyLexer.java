/*
import lexer.Lexer;
import lexer.Token;
import java.util.List;

public class MyLexer implements Parser.Lexer {
    private List<Token> tokens;
    private int tokenIndex = 0;
    private Object currentLVal;
    public Object parseResult;
    public MyLexer(Lexer lexer) {
        this.tokens = lexer.scanTokens();
    }

    @Override
    public int yylex() {
        if (tokenIndex >= tokens.size()) {
            return 0;
        }

        Token t = tokens.get(tokenIndex++);

        currentLVal = t.getValue();
        return t.getId();
    }

    @Override
    public Object getLVal() {
        return currentLVal;
    }

    @Override
    public void yyerror(String msg) {
        System.err.println("\n!!! СИНТАКСИЧЕСКАЯ ОШИБКА: " + msg);
        if (tokenIndex > 0 && tokenIndex <= tokens.size()) {
            System.err.println("!!! На токене: " + tokens.get(tokenIndex - 1));
        } else {
            System.err.println("!!! В самом начале или конце файла");
        }
    }
}

 */