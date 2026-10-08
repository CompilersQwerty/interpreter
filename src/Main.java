
import tree.*;
import tree.Expressions.BinaryOpNode;
import tree.Expressions.FuncBodyExprNode;
import tree.Literals.ArrayLiteralNode;
import tree.Literals.FuncLiteralNode;
import tree.Literals.IntLiteralNode;
import tree.References.ArrayAccessNode;
import tree.References.FunctionCallNode;
import tree.References.VariableRefNode;
import tree.Statements.*;

import java.util.Arrays;
import java.util.Collections;

public class Main {
    private static final String INPUT_FILE = "test.dyn";

    public static void main(String[] args) {
        // Читаем файл
        /*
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
        */


        System.out.println("=== Сборка сложного AST для Project D ===\n");
        /*
                * Имитируем следующий код на языке Project D:
                *
                * var x := 5
                * var arr := [10, 20, 30]
                *
                * if x < 10 then
                *     print arr[1] + 100
                * end
                *
                * var f := func(a, b) => a + b
                * print f(1, 2)
                */
        // 1. var x := 5
        VarDefNode varX = new VarDefNode("x", new IntLiteralNode(5));
        DeclarationNode decl1 = new DeclarationNode(Collections.singletonList(varX));
        // 2. var arr := [10, 20, 30]
        ArrayLiteralNode arrLit = new ArrayLiteralNode(Arrays.asList(
                new IntLiteralNode(10),
                new IntLiteralNode(20),
                new IntLiteralNode(30)
        ));
        VarDefNode varArr = new VarDefNode("arr", arrLit);
        DeclarationNode decl2 = new DeclarationNode(Collections.singletonList(varArr));
        // 3. if x < 10 then print arr[1] + 100 end
        // Условие: x < 10
        BinaryOpNode condition = new BinaryOpNode("<", new VariableRefNode("x"), new IntLiteralNode(10));
        // Тело then: print arr[1] + 100
        // arr[1]
        ArrayAccessNode arrAccess = new ArrayAccessNode(new VariableRefNode("arr"), new IntLiteralNode(1));
        // arr[1] + 100
        BinaryOpNode sumExpr = new BinaryOpNode("+", arrAccess, new IntLiteralNode(100));
        // print ...
        PrintNode printStmt = new PrintNode(Collections.singletonList(sumExpr));
        BlockNode thenBody = new BlockNode(Collections.singletonList(printStmt));
        IfNode ifStmt = new IfNode(condition, thenBody, null); // elseBody = null
        // 4. var f := func(a, b) => a + b
        // Тело функции: => a + b
        FuncBodyExprNode funcBody = new FuncBodyExprNode(
                new BinaryOpNode("+", new VariableRefNode("a"), new VariableRefNode("b"))
        );
        // func(a, b) => ...
        FuncLiteralNode funcLit = new FuncLiteralNode(Arrays.asList("a", "b"), funcBody);
        VarDefNode varF = new VarDefNode("f", funcLit);
        DeclarationNode decl3 = new DeclarationNode(Collections.singletonList(varF));
        // 5. print f(1, 2)
        // Вызов функции f(1, 2)
        FunctionCallNode funcCall = new FunctionCallNode(
                new VariableRefNode("f"),
                Arrays.asList(new IntLiteralNode(1), new IntLiteralNode(2))
        );
        PrintNode printFunc = new PrintNode(Collections.singletonList(funcCall));
        // Собираем всё в одну программу
        ProgramNode program = new ProgramNode(Arrays.asList(
                decl1, decl2, ifStmt, decl3, printFunc
        ));
        // Запускаем Visitor для печати дерева
        System.out.println("=== Вывод дерева через PrintVisitor ===");
        PrintVisitor printer = new PrintVisitor();
        program.accept(printer);
        System.out.println("\n=== Тест завершен успешно! ===");
    }
}