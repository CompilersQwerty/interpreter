package lexer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Lexer {
    private final String source;
    private final List<Token> tokens = new ArrayList<>();

    private int start = 0;   // Начало текущей лексемы
    private int current = 0; // Текущая позиция чтения
    private int line = 1;    // Номер текущей строки

    // Словарь ключевых слов для быстрого поиска
    private static final Map<String, TokenType> KEYWORDS = Map.ofEntries(
            Map.entry("var", TokenType.VAR), Map.entry("func", TokenType.FUNC),
            Map.entry("if", TokenType.IF), Map.entry("then", TokenType.THEN),
            Map.entry("else", TokenType.ELSE), Map.entry("end", TokenType.END),
            Map.entry("loop", TokenType.LOOP), Map.entry("while", TokenType.WHILE),
            Map.entry("for", TokenType.FOR), Map.entry("in", TokenType.IN),
            Map.entry("exit", TokenType.EXIT), Map.entry("return", TokenType.RETURN),
            Map.entry("print", TokenType.PRINT), Map.entry("is", TokenType.IS),
            Map.entry("and", TokenType.AND), Map.entry("or", TokenType.OR),
            Map.entry("xor", TokenType.XOR), Map.entry("not", TokenType.NOT),
            Map.entry("true", TokenType.TRUE), Map.entry("false", TokenType.FALSE),
            Map.entry("none", TokenType.NONE),

            Map.entry("int", TokenType.TYPE_INT), Map.entry("real", TokenType.TYPE_REAL),
            Map.entry("bool", TokenType.TYPE_BOOL), Map.entry("string", TokenType.TYPE_STRING),
            Map.entry("array", TokenType.TYPE_ARRAY), Map.entry("tuple", TokenType.TYPE_TUPLE)
    );

    public Lexer(String source) {
        this.source = source;
    }

    public List<Token> scanTokens() {
        while (!isAtEnd()) {
            start = current;
            scanToken();
        }
        // Добавляем токен конца файла
        tokens.add(new Token(TokenType.EOF, "", null, line));
        return tokens;
    }

    private void scanToken() {
        char c = advance();
        switch (c) {
            // Скобки
            case '(': addToken(TokenType.LPAREN); break;
            case ')': addToken(TokenType.RPAREN); break;
            case '[': addToken(TokenType.LBRACK); break;
            case ']': addToken(TokenType.RBRACK); break;
            case '{': addToken(TokenType.LBRACE); break;
            case '}': addToken(TokenType.RBRACE); break;

            // Операторы из 1-2 символов
            case ':':
                if (match('=')) addToken(TokenType.ASSIGN);
                else throw new LexerException(line, "Expected '=' after ':'");
                break;
            case '=':
                if (match('>')) addToken(TokenType.ARROW);
                else addToken(TokenType.EQ);
                break;
            case '/':
                if (match('/')) {
                    // Это однострочный комментарий "//"
                    // Пропускаем все символы, пока не встретим перенос строки или конец файла
                    while (peek() != '\n' && !isAtEnd()) {
                        advance();
                    }
                    break;
                }
                if (match('=')) addToken(TokenType.NEQ);
                else addToken(TokenType.SLASH);
                break;
            case '.':
                if (match('.')) addToken(TokenType.DDOT); // ..
                else addToken(TokenType.DOT);             // .
                break;
            case '+': addToken(TokenType.PLUS); break;
            case '-': addToken(TokenType.MINUS); break;
            case '*': addToken(TokenType.STAR); break;
            case '<': addToken(match('=') ? TokenType.LE : TokenType.LT); break;
            case '>': addToken(match('=') ? TokenType.GE : TokenType.GT); break;
            case ',': addToken(TokenType.COMMA); break;

            // Пробельные символы
            case ' ': case '\r': case '\t':
                break; // Игнорируем

            case '\n':
                handleNewline();
                break;
            case ';': addToken(TokenType.SEMICOLON); break;
            // Строки
            case '"': case '\'':
                scanString(c);
                break;

            default:
                if (isDigit(c)) {
                    scanNumber();
                } else if (isAlpha(c)) {
                    scanIdentifier();
                } else {
                    throw new LexerException(line, "Unexpected character: '" + c + "'");
                }
                break;
        }
    }

    // ==================== Специфичные сканеры ====================

    private void scanIdentifier() {
        while (isAlphaNumeric(peek())) {
            advance();
        }
        String text = source.substring(start, current);

        // для func отдельно проверяем, тк есть неоднозначность
        if (text.equals("func")) {
            if (isFunctionLiteral()) {
                addToken(TokenType.FUNC, text);
            } else {
                addToken(TokenType.TYPE_FUNC, text);
            }
            return;
        }

        TokenType type = KEYWORDS.getOrDefault(text, TokenType.IDENT);
        addToken(type, text);
    }

  // Непосредственно проверяет это объявление функции или тип func
    private boolean isFunctionLiteral() {
        int lookahead = current;

        while (lookahead < source.length()) {
            char c = source.charAt(lookahead);
            if (c == ' ' || c == '\t' || c == '\r') {
                lookahead++;
            } else {
                break;
            }
        }

        if (lookahead >= source.length() || source.charAt(lookahead) == '\n') {
            return false;
        }

        char nextChar = source.charAt(lookahead);

        if (nextChar == '(') {
            return true;
        }

        if (nextChar == '=') {
            return true;
        }

        // 3. Если дальше идет слово "is", это func is ... end
        if (source.startsWith("is", lookahead)) {
            // Проверяем что это правда is, а не iso (например)
            int afterIs = lookahead + 2;
            if (afterIs >= source.length() || !isAlpha(source.charAt(afterIs))) {
                return true;
            }
        }

        return false;
    }
    private void scanNumber() {
        while (isDigit(peek())) {
            advance();
        }

        if (peek() == '.' && isDigit(peekNext())) {
            advance(); // съедаем точку
            while (isDigit(peek())) {
                advance();
            }
        }

        char nextChar = peek();
        if (isAlpha(nextChar)) {
            throw new LexerException(line, "Invalid character '" + nextChar + "' after number");
        }

        String text = source.substring(start, current);
        if (text.contains(".")) {
            addToken(TokenType.REAL_LIT, Double.parseDouble(text));
        } else {
            addToken(TokenType.INT_LIT, Integer.parseInt(text));
        }
    }
    private void scanString(char quote) {
        while (peek() != quote && !isAtEnd()) {
            if (peek() == '\n') line++;
            advance();
        }
        if (isAtEnd()) {
            throw new LexerException(line, "Unterminated string");
        }
        advance();

        // Извлекаем значение без кавычек
        String value = source.substring(start + 1, current - 1);
        addToken(TokenType.STRING_LIT, value);
    }


    private void handleNewline() {
        // Добавляем ; если его нет в конце строки (выражения)
        if (!tokens.isEmpty()) {
            TokenType lastType = tokens.get(tokens.size() - 1).getType();

            if (lastType == TokenType.SEMICOLON) {
                return;
            }
            // Если предыдущий токен может завершать выражение, вставляем SEMICOLON
            if (lastType == TokenType.IDENT || lastType == TokenType.INT_LIT ||
                    lastType == TokenType.REAL_LIT || lastType == TokenType.STRING_LIT ||
                    lastType == TokenType.TRUE || lastType == TokenType.FALSE || lastType == TokenType.NONE ||
                    lastType == TokenType.RPAREN || lastType == TokenType.RBRACK || lastType == TokenType.RBRACE ||
                    lastType == TokenType.RETURN || lastType == TokenType.EXIT || lastType == TokenType.PRINT) {
                addToken(TokenType.SEMICOLON, ";", null);
            }
        }
        line++;
    }

    private void addToken(TokenType type) {
        addToken(type, null);
    }

    private void addToken(TokenType type, Object value) {
        String text = source.substring(start, current);
        tokens.add(new Token(type, text, value, line));
    }
    // Если нужно вручную задать текст лексемы
    private void addToken(TokenType type, String lexeme, Object value) {
        tokens.add(new Token(type, lexeme, value, line));
    }
    private char advance() {
        current++;
        return source.charAt(current - 1);
    }

    private boolean match(char expected) {
        if (isAtEnd()) return false;
        if (source.charAt(current) != expected) return false;
        current++;
        return true;
    }

    private char peek() {
        if (isAtEnd()) return '\0';
        return source.charAt(current);
    }

    private char peekNext() {
        if (current + 1 >= source.length()) return '\0';
        return source.charAt(current + 1);
    }

    private boolean isAtEnd() {
        return current >= source.length();
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean isAlpha(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_';
    }

    private boolean isAlphaNumeric(char c) {
        return isAlpha(c) || isDigit(c);
    }
}