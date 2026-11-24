import lexer.Lexer;
import lexer.LexerException;
import tree.ProgramNode;
import semantic.Analyzer;
import semantic.SemanticAnalysisException;
import runtime.Interpreter;
import runtime.RuntimeError;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        System.exit(run(args));
    }

    static int run(String[] args) {
        String inputFile = args.length > 0 ? args[0] : "tests/test10.dyn";
        Path path = Paths.get(inputFile);
        String code;
        try {
            code = Files.readString(path);
        } catch (java.io.IOException e) {
            System.err.println("Ошибка чтения файла '" + inputFile + "': " + e.getMessage());
            return 1;
        }

        MyLexer myLexer;
        try {
            myLexer = new MyLexer(new Lexer(code));
        } catch (LexerException e) {
            System.err.println("Ошибка лексического анализа: " + e.getMessage());
            return 1;
        }
        Parser parser = new Parser(myLexer);

        boolean success;
        try {
            success = parser.parse();
        } catch (java.io.IOException e) {
            System.err.println("Ошибка при парсинге: " + e.getMessage());
            return 1;
        }

        if (!success || !(myLexer.parseResult instanceof ProgramNode)) {
            System.err.println("Ошибка парсинга");
            return 1;
        }

        ProgramNode astRoot = (ProgramNode) myLexer.parseResult;

        try {
            Analyzer.analyze(astRoot);
        } catch (SemanticAnalysisException e) {
            System.err.println(e.getMessage());
            return 1;
        }
        // Оптимизатор может раскрывать блоки if и менять их область видимости.
        // Выполняем проверенное исходное дерево, сохраняя семантику замыканий.
        try {
            new Interpreter(System.out).run(astRoot);
        } catch (RuntimeError e) {
            System.err.println("Ошибка выполнения: " + e.getMessage());
            return 1;
        }
        return 0;
    }
}
