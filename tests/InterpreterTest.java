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

/** Запускается без сторонних библиотек: java -cp out InterpreterTest. */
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
            throw new AssertionError("Оптимизация изменила результат: " + originalOutput + " -> " + optimizedOutput);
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
            throw new AssertionError(path + ": expected " + expected + ", got " + actual);
        }
    }

    private static void checkError(String source, String fragment) throws Exception {
        try {
            new Interpreter(new PrintStream(new ByteArrayOutputStream())).run(parse(source));
        } catch (RuntimeError error) {
            if (error.getMessage().contains(fragment)) return;
            throw new AssertionError("Неверная ошибка: " + error.getMessage());
        }
        throw new AssertionError("Ожидалась ошибка: " + fragment);
    }

    private static void checkSemanticError(String source, String fragment) throws Exception {
        try {
            Analyzer.analyze(parse(source));
        } catch (SemanticAnalysisException error) {
            if (error.getMessage().contains(fragment)) return;
            throw new AssertionError("Неверная семантическая ошибка: " + error.getMessage());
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

    public static void main(String[] args) throws Exception {
        checkOptimization();
        checkFile("tests/test1.dyn", "false\n");
        checkFile("tests/test2.dyn", "8\n6\n14\n4\ntrue\ntrue\n");
        checkFile("tests/test3.dyn", "-5\nfalse\nabcdef\n7.5\n");
        checkFile("tests/test4.dyn", "42\n");
        checkFile("tests/test5.dyn", "hello\nworld\n");
        checkFile("tests/test10.dyn", "positive\n8 8\n");
        checkFile("tests/runtime_closure.dyn", "1 2 1\n36\n12\n");
        checkFile("tests/runtime_higher_order.dyn", "7\n12\n5\n");
        checkFile("tests/runtime_tuple.dyn", "1 2.7 raw\n99 true\n1 9 9\n50 true\n");
        checkFile("tests/runtime_loops.dyn", "15\n3\n1 2 3\n");
        checkFile("tests/runtime_syntax.dyn", "not int\nshort\n16\n-15\n");
        checkFile("tests/runtime_optimization.dyn", "20\n10\n30\n10\n-4\nfalse\n40\n");
        checkError("print 1 / 0", "Деление на ноль");
        checkError("print 1 and true", "логическое значение");
        checkError("exit", "exit вне цикла");
        checkError("var f := func() is\n exit\n end\n loop\n print f()\n end", "exit вне цикла");
        checkSemanticError("loop\n var f := func() is\n exit\n end\n print f()\n end", "exit вне цикла");
        System.out.println("Interpreter tests passed");
    }
}
