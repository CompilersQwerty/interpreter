package semantic;

import java.util.List;

/**
 * Исключение, бросаемое Analyzer при наличии семантических ошибок.
 */
public class SemanticAnalysisException extends RuntimeException {

    private final List<SemanticError> errors;

    public SemanticAnalysisException(String message, List<SemanticError> errors) {
        super(message);
        this.errors = errors;
    }

    public List<SemanticError> getErrors() {
        return errors;
    }
}