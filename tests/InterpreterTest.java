import lexer.Lexer;
import runtime.Interpreter;
import runtime.RuntimeError;
import semantic.Analyzer;
import semantic.SemanticAnalysisException;
import tree.ProgramNode;
import tree.Literals.IntLiteralNode;
import tree.Statements.PrintNode;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Запускается без сторонних библиотек: java -cp out InterpreterTest
 * Убедись, что папка tests/ существует в корне проекта.
 */
public class InterpreterTest {

    private static ProgramNode parse(String source) throws Exception {
        MyLexer lexer = new MyLexer(new Lexer(source));
        if (!new Parser(lexer).parse() || !(lexer.parseResult instanceof ProgramNode program)) {
            throw new AssertionError("Ошибка парсинга теста");
        }
        return program;
    }

    private static String run(String source) throws Exception {
        ProgramNode program = parse(source);
        ProgramNode optimized = Analyzer.analyze(program);
        String originalOutput = output(program);
        String optimizedOutput = output(optimized);
        if (!originalOutput.equals(optimizedOutput)) {
            throw new AssertionError("Оптимизация изменила результат: \nОжидалось: " + originalOutput + "\nПолучено: " + optimizedOutput);
        }
        return optimizedOutput;
    }

    private static String output(ProgramNode program) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        new Interpreter(new PrintStream(bytes, true, StandardCharsets.UTF_8)).run(program);
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static void checkFile(String path, String expected) throws Exception {
        String source = Files.readString(Path.of(path), StandardCharsets.UTF_8);
        String actual = run(source);
        if (!expected.equals(actual)) {
            throw new AssertionError("Несовпадение вывода.\nОжидалось:\n" + expected + "\nПолучено:\n" + actual);
        }
    }

    private static void checkError(String source, String fragment) throws Exception {
        try {
            new Interpreter(new PrintStream(new ByteArrayOutputStream())).run(parse(source));
        } catch (RuntimeError error) {
            if (error.getMessage().contains(fragment)) return;
            throw new AssertionError("Неверная ошибка: '" + error.getMessage() + "'. Ожидалось содержание: '" + fragment + "'");
        }
        throw new AssertionError("Ожидалась ошибка времени выполнения: " + fragment);
    }

    private static void checkSemanticError(String source, String fragment) throws Exception {
        try {
            Analyzer.analyze(parse(source));
        } catch (SemanticAnalysisException error) {
            if (error.getMessage().contains(fragment)) return;
            throw new AssertionError("Неверная семантическая ошибка: '" + error.getMessage() + "'. Ожидалось содержание: '" + fragment + "'");
        }
        throw new AssertionError("Ожидалась семантическая ошибка: " + fragment);
    }

    private static void checkOptimization() throws Exception {
        ProgramNode original = parse("print 5 + 3");
        ProgramNode optimized = Analyzer.analyze(original);
        if (optimized == original ||
                !(optimized.getStatements().get(0) instanceof PrintNode print) ||
                !(print.getExpressions().get(0) instanceof IntLiteralNode value) ||
                value.getValue() != 8) {
            throw new AssertionError("Свёртка констант не попала в исполняемое AST");
        }
    }

    // --- Вспомогательные методы для логирования ---

    private static void runTest(int number, String expected) {
        String filename = "tests/test" + number + ".dyn";
        try {
            checkFile(filename, expected);
            System.out.println("test" + number + " - ok");
        } catch (Exception e) {
            System.err.println("test" + number + " - FAILED: " + e.getMessage().replace("\n", " | "));
        }
    }

    private static void runErrorTest(int number, String fragment) {
        try {
            String source = Files.readString(Path.of("tests/test" + number + ".dyn"), StandardCharsets.UTF_8);
            checkError(source, fragment);
            System.out.println("test" + number + " (runtime error) - ok");
        } catch (Exception e) {
            System.err.println("test" + number + " (runtime error) - FAILED: " + e.getMessage().replace("\n", " | "));
        }
    }

    // --- Главная точка входа ---

    public static void main(String[] args) throws Exception {
        System.out.println("=== Запуск тестов интерпретатора ===");

        // 0. Базовая проверка оптимизатора
        try {
            checkOptimization();
            System.out.println("optimization - ok");
        } catch (Exception e) {
            System.err.println("optimization - FAILED: " + e.getMessage());
        }

        // 1-5. Готовые тесты с рассчитанным ожидаемым выводом
        runTest(1, "true\ntrue\ntrue\ntrue\ntrue\nfalse\n");
        runTest(2, "9.0\n4\n14.0\n3\n3.5\n-7\n");
        runTest(3, "Hello, World!\ntrue\n");
        runTest(4, "big\nexactly ten\n");
        runTest(5, "the answer\nafter check\n");

        runTest(6, "1\n2\n3\n4\n5\n3\n10\n");
        runTest(7, "15\n50\ntrue\n");
        runTest(8, "1\n2.7\nraw\n{new, 2.7, raw}\n99\ntrue\n");
        runTest(9, "36\n120\ntrue\n");
        runTest(10, "normalna\nx not int\naga\n");
        runTest(11, "false\ntrue\ntrue\nfalse\n");
        runTest(12, "1 2 1\n36\n12\n");
        runTest(13, "5\n-15\n");
        runTest(14, "7\n12\n5\n");
        runTest(15, "20\n10\n30\n10\n-4\nfalse\n40\n");

        runErrorTest(16, "Индекс массива должен быть положительным целым");
        runErrorTest(17, "Несуществующее поле кортежа 'z'");
        runErrorTest(18, "Вызвать можно только функцию");
        runErrorTest(19, "Ожидалось число, получено string");
        runErrorTest(20, "Цикл for ожидает массив, кортеж или диапазон");

        System.out.println("Тестирование завершено");
    }
}