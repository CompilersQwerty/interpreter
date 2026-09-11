package lexer;

public class LexerException extends RuntimeException {
    public LexerException(int line, String message) {
        super("Lexical error at line " + line + ": " + message);
    }
}