package lexer;

import java.util.Objects;

// Токена класс
public final class Token {

    // Тип токена
    private final TokenType type;

    // Числовой ID токена
    private final int id;

    // Сырой текст из исходника
    private final String lexeme;

    // Распарсенное значение
    private final Object value;

    private final int line;
    private final int column;

    public Token(TokenType type, int id, String lexeme, Object value, int line, int column) {
        this.type = type;
        this.id = id;
        this.lexeme = lexeme;
        this.value = value;
        this.line = line;
        this.column = column;
    }

    public Token(TokenType type, String lexeme, Object value, int line, int column) {
        this(type, type.getId(), lexeme, value, line, column);
    }

    public TokenType getType() {
        return type;
    }

    public int getId() {
        return id;
    }

    public String getLexeme() {
        return lexeme;
    }

    public Object getValue() {
        return value;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    @Override
    public String toString() {
        String valStr = (value == null) ? "null" : value.toString();
        return String.format("[%s (%d)] %-10s | val: %-20s | at %d:%d",
                type, id, "'" + lexeme + "'", valStr, line, column);
    }

// Для тестов в основном
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Token token = (Token) o;
        return id == token.id &&
                line == token.line &&
                column == token.column &&
                type == token.type &&
                Objects.equals(lexeme, token.lexeme) &&
                Objects.equals(value, token.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, id, lexeme, value, line, column);
    }
}