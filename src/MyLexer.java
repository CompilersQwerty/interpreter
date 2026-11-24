import lexer.Lexer;
import lexer.Token;
import lexer.TokenType;
import java.util.List;

public class MyLexer implements Parser.Lexer {
    private List<Token> tokens;
    private int tokenIndex = 0;
    private int currentLine = -1;
    private int arrowsOnLine = 0;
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
        if (t.getLine() != currentLine) {
            currentLine = t.getLine();
            arrowsOnLine = 0;
        }
        if (t.getType() == TokenType.ARROW) arrowsOnLine++;
        // В образцах короткий if и функция-выражение иногда завершаются end
        // на той же строке. Отличаем этот end от end внешнего блока.
        if (t.getType() == TokenType.END && arrowsOnLine > 0) {
            arrowsOnLine--;
            return Parser.Lexer.END_ARROW;
        }
        return t.getId();
    }

    @Override
    public Object getLVal() {
        return currentLVal;
    }

    @Override
    public void yyerror(String msg) {
        System.err.println("\nСИНТАКСИЧЕСКАЯ ОШИБКА: " + msg);
        if (tokenIndex > 0 && tokenIndex <= tokens.size()) {
            System.err.println("На токене: " + tokens.get(tokenIndex - 1));
        } else {
            System.err.println("В самом начале или конце файла");
        }
    }
}
