
import lexer.Lexer;
import tree.Program;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    private static final String INPUT_FILE = "test.dyn";

    public static void main(String[] args) {
        // Читаем файл
        Path path = Paths.get(INPUT_FILE);
        String code;
        try {
            code = Files.readString(path);
        } catch (java.io.IOException e) {
            System.err.println("Ошибка чтения файла '" + INPUT_FILE + "': " + e.getMessage());
            System.err.println("Убедись, что файл лежит в корне проекта (рядом с папкой src).");
            return;
        }

        System.out.println("Исходный код из " + INPUT_FILE);
        System.out.println(code);
        System.out.println("Начало парсинга\n");

        // Создаём Лексер и читаем токены
        Lexer lexer = new Lexer(code);
        // Cоздаём адаптер-лексер для парсера
        MyLexer myLexer = new MyLexer(lexer);


        // Создаём сгенерированный Bison парсер
        Parser parser = new Parser(myLexer);

        boolean success;
        try {
            success = parser.parse();
        } catch (java.io.IOException e) {
            System.err.println("Ошибка при парсинге: " + e.getMessage());
            return;
        }
        // Получаем непосредственно дерево
        if (success && myLexer.parseResult instanceof Program) {
            Program astRoot = (Program) myLexer.parseResult;
            System.out.println("Распарсили успешно, дерево:");
            astRoot.print(0);
        } else {
            System.out.println("Ошибка парсинга");
        }

    }
}