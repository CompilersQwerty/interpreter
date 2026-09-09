
import lexer.Token;
import lexer.TokenType;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование класса Token ===\n");

        // Создаем несколько токенов вручную
        Token token1 = new Token(TokenType.VAR, "var", null, 1, 1);
        Token token2 = new Token(TokenType.IDENT, "x", null, 1, 5);
        Token token3 = new Token(TokenType.ASSIGN, ":=", null, 1, 7);
        Token token4 = new Token(TokenType.INT_LIT, "42", 42, 1, 10);

        // Создаем "копию" token1 для проверки equals
        Token token1Copy = new Token(TokenType.VAR, "var", null, 1, 1);

        // Создаем токен, который отличается только позицией
        Token token1DifferentPos = new Token(TokenType.VAR, "var", null, 2, 1);

        // Выводим токены (проверяем toString)
        System.out.println("Созданные токены:");
        System.out.println(token1);
        System.out.println(token2);
        System.out.println(token3);
        System.out.println(token4);
        System.out.println();

        // Тестируем equals
        System.out.println("=== Проверка equals() ===");
        System.out.println("token1.equals(token1Copy): " + token1.equals(token1Copy));
        // Ожидается: true (все поля совпадают)

        System.out.println("token1.equals(token1DifferentPos): " + token1.equals(token1DifferentPos));
        // Ожидается: false (отличается line)

        System.out.println("token1.equals(token2): " + token1.equals(token2));
        // Ожидается: false (разные типы)

        System.out.println("token1.equals(null): " + token1.equals(null));
        // Ожидается: false

        System.out.println("token1.equals(\"строка\"): " + token1.equals("строка"));
        // Ожидается: false (разные классы)
        System.out.println();

        // Тестируем hashCode
        System.out.println("=== Проверка hashCode() ===");
        System.out.println("token1.hashCode(): " + token1.hashCode());
        System.out.println("token1Copy.hashCode(): " + token1Copy.hashCode());
        System.out.println("Равны ли хеш-коды равных объектов? " +
                (token1.hashCode() == token1Copy.hashCode()));
        // Ожидается: true (важное свойство: если equals=true, то hashCode тоже должен быть равен)
        System.out.println();

        // Тестируем геттеры
        System.out.println("=== Проверка геттеров ===");
        System.out.println("token4.getType(): " + token4.getType());
        System.out.println("token4.getId(): " + token4.getId());
        System.out.println("token4.getLexeme(): " + token4.getLexeme());
        System.out.println("token4.getValue(): " + token4.getValue());
        System.out.println("token4.getLine(): " + token4.getLine());
        System.out.println();

        // Демонстрация работы с ID (для будущего парсера)
        System.out.println("=== Демонстрация ID токенов ===");
        System.out.println("ID токена VAR: " + token1.getId() + " (должно быть 1)");
        System.out.println("ID токена INT_LIT: " + token4.getId() + " (должно быть 20)");
        System.out.println("ID токена ASSIGN: " + token3.getId() + " (должно быть 34)");
    }
}