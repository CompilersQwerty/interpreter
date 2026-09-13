import lexer.Lexer;
import lexer.Token;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Ошибка: Не указан файл с исходным кодом.");
            System.err.println("Использование: java projectd.Main <путь_к_файлу.dyn>");
            System.exit(1);
        }

        String filePath = args[0];
        Path path = Paths.get(filePath);

        String sourceCode;
        try {
            sourceCode = Files.readString(path);
        } catch (Exception e) {
            System.err.println("Ошибка при чтении файла '" + filePath + "': " + e.getMessage());
            System.exit(1);
            return;
        }

        System.out.println("Лексический анализ начался" + filePath);

        Lexer lexer = new Lexer(sourceCode);
        List<Token> tokens = lexer.scanTokens();

        for (Token token : tokens) {
            System.out.println(token);
        }

        System.out.println("Лексический анализ завершен");
    }
}