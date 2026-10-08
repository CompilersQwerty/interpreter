%{
    import tree.Program;
    import tree.Interface.Expr;
    import tree.IntLiteral;
    import tree.BinaryExpr;
%}

%language "Java"
%define api.parser.class {Parser}
%define api.value.type {Object}

%token <Object> INT_LIT 31
%token PLUS 40
%token SEMICOLON 63

%type <Program> program
%type <Program> statements
%type <Expr> expression

%left PLUS

%start program

%%

/* Стартовое правило: список операторов */
program
    : statements
      {
          $$ = $1;
          /* Для получения результата, мб костыль */
          ((MyLexer) yylexer).parseResult = $1;
      }
    ;

/* Список правил*/
statements
    : /* empty */
      {
          $$ = new Program();
      }
    | statements expression SEMICOLON
      {
          Program p = (Program) $1;
          p.addExpression((Expr) $2);
          $$ = p;
      }
    ;

/* Правила для выражений */
expression
    : expression PLUS expression
      {        /* Создаем новое выражение */
          $$ = new BinaryExpr((Expr) $1, "+", (Expr) $3);
      }
    | INT_LIT
      {
          $$ = new IntLiteral((Integer) $1);
      }
    ;

%%