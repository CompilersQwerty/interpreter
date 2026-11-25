package runtime;

import tree.Literals.FuncLiteralNode;

/** Литерал функции вместе с окружением в момент определения. */
final class FunctionValue {
    final FuncLiteralNode literal;
    final Environment closure;

    FunctionValue(FuncLiteralNode literal, Environment closure) {
        this.literal = literal;
        this.closure = closure;
    }
}
