package lexer;

public enum TokenType {

    VAR(1), FUNC(2),
    IF(3), THEN(4), ELSE(5), END(6),
    LOOP(7), WHILE(8), FOR(9), IN(10),
    EXIT(11), RETURN(12), PRINT(13),
    IS(14), AND(15), OR(16), XOR(17), NOT(18),

    TRUE(19), FALSE(20), NONE(21),

    TYPE_INT(22), TYPE_REAL(23), TYPE_BOOL(24), TYPE_STRING(25), TYPE_ARRAY(26), TYPE_TUPLE(27), TYPE_FUNC(28),

    IDENT(30),       // Имя переменной
    INT_LIT(31),     // Целое число
    REAL_LIT(32),    // Вещественное число
    STRING_LIT(33),  // Строка


    PLUS(40), MINUS(41), STAR(42), SLASH(43), // + - * /

    ASSIGN(50), ARROW(51),       // := =>
    EQ(52), NEQ(53),             // = /=
    LT(54), LE(55), GT(56), GE(57), // < <= > >=


    DOT(60), DDOT(61), COMMA(62), SEMICOLON(63), // . .. , ;


    LPAREN(70), RPAREN(71),   // ( )
    LBRACK(72), RBRACK(73),   // [ ]
    LBRACE(74), RBRACE(75),   // { }

    EOF(99);

    private final int id;

    TokenType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}