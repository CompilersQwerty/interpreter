package lexer;

import java.util.Objects;

// Класс токена
public final class Token {

    // Тип токена
    private final TokenType type;

    // Числовой ID токена
    private final int id;

    // Сырой текст из исходника
    private final String lexeme;

    // Распарсенное значение
    private final Object value;

    // Номер строки (для вывода ошибок)
    private final int line;

    public Token(TokenType type, String lexeme, Object value, int line) {
        this.type = type;
        this.id = type.getId();
        this.lexeme = lexeme;
        this.value = value;
        this.line = line;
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

    @Override
    public String toString() {
        String valStr = (value == null) ? "null" : value.toString();
        return String.format("[%s (%d)] %-10s | val: %-20s | at line %d",
                type, id, "'" + lexeme + "'", valStr, line);
    }

    // Для тестов в основном
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Token token = (Token) o;
        return id == token.id &&
                line == token.line &&
                type == token.type &&
                Objects.equals(lexeme, token.lexeme) &&
                Objects.equals(value, token.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, id, lexeme, value, line);
    }
}