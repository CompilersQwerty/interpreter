package runtime;

/** Ошибка выполнения программы на исходном языке. */
public class RuntimeError extends RuntimeException {
    public RuntimeError(String message) {
        super(message);
    }
}
