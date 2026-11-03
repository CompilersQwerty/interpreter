import lexer.Lexer;
import tree.ProgramNode;
import tree.PrintVisitor;
import semantic.Analyzer;
import semantic.SemanticAnalysisException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    private static final String INPUT_FILE = "tests/test10.dyn";

    public static void main(String[] args) {
        Path path = Paths.get(INPUT_FILE);
        String code;
        try {
            code = Files.readString(path);
        } catch (java.io.IOException e) {
            System.err.println("Ошибка чтения файла '" + INPUT_FILE + "': " + e.getMessage());
            System.err.println("Убедись, что файл лежит в корне проекта (рядом с папкой src).");
            return;
        }

        System.out.println("=== Исходный код из " + INPUT_FILE + " ===");
        System.out.println(code);
        System.out.println("=== Начало парсинга ===");

        Lexer lexer = new Lexer(code);
        MyLexer myLexer = new MyLexer(lexer);
        Parser parser = new Parser(myLexer);

        boolean success;
        try {
            success = parser.parse();
        } catch (java.io.IOException e) {
            System.err.println("Ошибка при парсинге: " + e.getMessage());
            return;
        }

        if (!success || !(myLexer.parseResult instanceof ProgramNode)) {
            System.out.println("Ошибка парсинга");
            return;
        }

        ProgramNode astRoot = (ProgramNode) myLexer.parseResult;

        System.out.println("\n=== Дерево ДО семантического анализа: ===");
        astRoot.accept(new PrintVisitor());

        ProgramNode optimized;
        try {
            optimized = Analyzer.analyze(astRoot);
        } catch (SemanticAnalysisException e) {
            System.err.println("\n" + e.getMessage());
            System.err.println("Семантический анализ не пройден — программа не будет выполняться.");
            return;
        }

        System.out.println("\n=== Дерево ПОСЛЕ оптимизаций: ===");
        optimized.accept(new PrintVisitor());

        System.out.println("\n=== Семантический анализ пройден успешно ===");
    }
}