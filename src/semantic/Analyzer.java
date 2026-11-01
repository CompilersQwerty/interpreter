package semantic;

import tree.ProgramNode;

import java.util.List;
import java.util.Set;

/**
 * Фасад семантического анализа.
 *
 * Порядок:
 *  1. Checks (read-only)
 *  2. Сбор использований переменных (read-only) — для unused var removal
 *  3. Optimizations (rewriting)
 */
public final class Analyzer {
    private Analyzer() {}

    public static ProgramNode analyze(ProgramNode program) {
        // Проход 1: проверки
        List<SemanticError> errors = new CheckVisitor().analyze(program);
        if (!errors.isEmpty()) {
            StringBuilder sb = new StringBuilder("Найдены семантические ошибки:\n");
            for (SemanticError e : errors) {
                sb.append("  ").append(e).append("\n");
            }
            throw new SemanticAnalysisException(sb.toString(), errors);
        }

        // Проход 2: собираем используемые имена (для unused var removal)
        Set<String> usedNames = new VariableUsageCollector().collect(program);

        // Проход 3: оптимизации
        OptimizeVisitor optimizer = new OptimizeVisitor(usedNames);
        return (ProgramNode) NodeDispatcher.dispatch(program, optimizer);
    }
}