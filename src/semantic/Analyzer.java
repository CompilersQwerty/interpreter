package semantic;

import tree.ProgramNode;

import java.util.List;
import java.util.Set;

public final class Analyzer {
    private Analyzer() {}
    /** Принимает старое AST дерево, возвращает новое оптимизированное AST */
    public static ProgramNode analyze(ProgramNode program) {
        /** Дерево проверяется на семантические ошибки */
        List<SemanticError> errors = new CheckVisitor().analyze(program);
        if (!errors.isEmpty()) {
            StringBuilder sb = new StringBuilder("Найдены семантические ошибки:\n");
            for (SemanticError e : errors) {
                sb.append("  ").append(e).append("\n");
            }
            throw new SemanticAnalysisException(sb.toString(), errors);
        }

        /** Собираются использованные имена для unused var removal */
        Set<String> usedNames = new VariableUsageCollector().collect(program);

        /** Оптимизация дерева */
        OptimizeVisitor optimizer = new OptimizeVisitor(usedNames);
        return (ProgramNode) NodeDispatcher.dispatch(program, optimizer);
    }
}