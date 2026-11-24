%{
    import java.util.ArrayList;
    import java.util.List;

    import tree.*;
    import tree.Interface.*;
    import tree.Expressions.*;
    import tree.Literals.*;
    import tree.References.*;
    import tree.Statements.*;
%}

%language "Java"
%define api.parser.class {Parser}
%define api.value.type {Object}

/* Токены  */
%token VAR 1
%token FUNC 2
%token IF 3
%token THEN 4
%token ELSE 5
%token END 6
%token LOOP 7
%token WHILE 8
%token FOR 9
%token IN 10
%token EXIT 11
%token RETURN 12
%token PRINT 13
%token IS 14
%token AND 15
%token OR 16
%token XOR 17
%token NOT 18
%token TRUE 19
%token FALSE 20
%token NONE 21
%token TYPE_INT 22
%token TYPE_REAL 23
%token TYPE_BOOL 24
%token TYPE_STRING 25
%token TYPE_ARRAY 26
%token TYPE_TUPLE 27
%token TYPE_FUNC 28
%token END_ARROW 29
%token <Object> IDENT 30
%token <Object> INT_LIT 31
%token <Object> REAL_LIT 32
%token <Object> STRING_LIT 33
%token PLUS 40
%token MINUS 41
%token STAR 42
%token SLASH 43
%token ASSIGN 50
%token ARROW 51
%token EQ 52
%token NEQ 53
%token LT 54
%token LE 55
%token GT 56
%token GE 57
%token DOT 60
%token DDOT 61
%token COMMA 62
%token SEMICOLON 63
%token LPAREN 70
%token RPAREN 71
%token LBRACK 72
%token RBRACK 73
%token LBRACE 74
%token RBRACE 75

/* Типы нетерминалов */
%type <Object> program
%type <Object> statements
%type <Object> statement
%type <Object> declaration
%type <Object> vardef_list
%type <Object> vardef
%type <Object> assignment
%type <Object> if_stmt
%type <Object> ifshort_stmt
%type <Object> loop_stmt
%type <Object> while_stmt
%type <Object> exit_stmt
%type <Object> return_stmt
%type <Object> print_stmt
%type <Object> reference
%type <Object> body
%type <Object> for_header
%type <Object> expression
%type <Object> relation
%type <Object> factor
%type <Object> term
%type <Object> unary
%type <Object> primary
%type <Object> literal
%type <Object> array_literal
%type <Object> tuple_literal
%type <Object> tuple_elements
%type <Object> tuple_element
%type <Object> func_literal
%type <Object> func_body
%type <Object> type_indicator
%type <Object> expr_list
%type <Object> opt_expr_list
%type <Object> param_list
%type <Object> opt_param_list

%code {
    /* Хелпер-каст: обходит автоматический ((Object)(...)) от Bison */
    @SuppressWarnings("unchecked")
    private static <T> T cast(Object o) { return (T) o; }
}

/* Приоритеты операторов */
%left OR XOR
%left AND
%nonassoc EQ NEQ LT LE GT GE
%left PLUS MINUS
%left STAR SLASH
%right NOT UMINUS UPLUS

%start program

%%

/* Программа */
program
    : statements
      {
          $$ = new ProgramNode(Parser.<List<StatementNode>>cast($1));
          ((MyLexer) yylexer).parseResult = $$;
      }
    ;

statements
    : /* empty */
      { $$ = new ArrayList<StatementNode>(); }
    | statements statement SEMICOLON
      { Parser.<List<StatementNode>>cast($1).add(Parser.<StatementNode>cast($2)); $$ = $1; }
    | statements statement
      { Parser.<List<StatementNode>>cast($1).add(Parser.<StatementNode>cast($2)); $$ = $1; }
    ;

statement
    : declaration   { $$ = $1; }
    | assignment    { $$ = $1; }
    | if_stmt       { $$ = $1; }
    | ifshort_stmt  { $$ = $1; }
    | loop_stmt     { $$ = $1; }
    | while_stmt    { $$ = $1; }
    | exit_stmt     { $$ = $1; }
    | return_stmt   { $$ = $1; }
    | print_stmt    { $$ = $1; }
    ;

declaration
    : VAR vardef_list
      { $$ = new DeclarationNode(Parser.<List<VarDefNode>>cast($2)); }
    ;

vardef_list
    : vardef
      { List<VarDefNode> l = new ArrayList<>(); l.add(Parser.<VarDefNode>cast($1)); $$ = l; }
    | vardef_list COMMA vardef
      { Parser.<List<VarDefNode>>cast($1).add(Parser.<VarDefNode>cast($3)); $$ = $1; }
    ;

vardef
    : IDENT
      { $$ = new VarDefNode(Parser.<String>cast($1), null); }
    | IDENT ASSIGN expression
      { $$ = new VarDefNode(Parser.<String>cast($1), Parser.<ExpressionNode>cast($3)); }
    ;

assignment
    : reference ASSIGN expression
      { $$ = new AssignmentNode(Parser.<ReferenceNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    ;

if_stmt
    : IF expression THEN body END
      { $$ = new IfNode(Parser.<ExpressionNode>cast($2), Parser.<BlockNode>cast($4), null); }
    | IF expression THEN body ELSE body END
      { $$ = new IfNode(Parser.<ExpressionNode>cast($2), Parser.<BlockNode>cast($4), Parser.<BlockNode>cast($6)); }
    | IF expression body ELSE body END
      { $$ = new IfNode(Parser.<ExpressionNode>cast($2), Parser.<BlockNode>cast($3), Parser.<BlockNode>cast($5)); }
    ;

ifshort_stmt
    : IF expression ARROW body
      { $$ = new IfShortNode(Parser.<ExpressionNode>cast($2), Parser.<BlockNode>cast($4)); }
    | IF expression ARROW body END_ARROW
      { $$ = new IfShortNode(Parser.<ExpressionNode>cast($2), Parser.<BlockNode>cast($4)); }
    ;

while_stmt
    : WHILE expression LOOP body END
      { $$ = new WhileLoopNode(Parser.<ExpressionNode>cast($2), Parser.<BlockNode>cast($4)); }
    ;

loop_stmt
    : for_header LOOP body END
      { $$ = new ForLoopNode(Parser.<ForHeaderNode>cast($1), Parser.<BlockNode>cast($3)); }
    | LOOP body END
      { $$ = new ForLoopNode(null, Parser.<BlockNode>cast($2)); }
    ;

for_header
    : FOR expression
      { $$ = new ForHeaderNode(null, Parser.<ExpressionNode>cast($2), null); }
    | FOR expression DDOT expression
      { $$ = new ForHeaderNode(null, Parser.<ExpressionNode>cast($2), Parser.<ExpressionNode>cast($4)); }
    | FOR IDENT IN expression
      { $$ = new ForHeaderNode(Parser.<String>cast($2), Parser.<ExpressionNode>cast($4), null); }
    | FOR IDENT IN expression DDOT expression
      { $$ = new ForHeaderNode(Parser.<String>cast($2), Parser.<ExpressionNode>cast($4), Parser.<ExpressionNode>cast($6)); }
    ;

exit_stmt
    : EXIT
      { $$ = new ExitNode(); }
    ;

return_stmt
    : RETURN
      { $$ = new ReturnNode(null); }
    | RETURN expression
      { $$ = new ReturnNode(Parser.<ExpressionNode>cast($2)); }
    ;

print_stmt
    : PRINT expr_list
      { $$ = new PrintNode(Parser.<List<ExpressionNode>>cast($2)); }
    ;

expr_list
    : expression
      { List<ExpressionNode> l = new ArrayList<>(); l.add(Parser.<ExpressionNode>cast($1)); $$ = l; }
    | expr_list COMMA expression
      { Parser.<List<ExpressionNode>>cast($1).add(Parser.<ExpressionNode>cast($3)); $$ = $1; }
    ;

body
    : statements
      { $$ = new BlockNode(Parser.<List<StatementNode>>cast($1)); }
    ;

expression
    : relation
      { $$ = $1; }
    | expression OR expression
      { $$ = new BinaryOpNode("or", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | expression AND expression
      { $$ = new BinaryOpNode("and", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | expression XOR expression
      { $$ = new BinaryOpNode("xor", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    ;

relation
    : factor
      { $$ = $1; }
    | relation EQ factor   { $$ = new BinaryOpNode("=",  Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | relation NEQ factor  { $$ = new BinaryOpNode("/=", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | relation LT factor   { $$ = new BinaryOpNode("<",  Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | relation LE factor   { $$ = new BinaryOpNode("<=", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | relation GT factor   { $$ = new BinaryOpNode(">",  Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | relation GE factor   { $$ = new BinaryOpNode(">=", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    ;

factor
    : term
      { $$ = $1; }
    | factor PLUS term
      { $$ = new BinaryOpNode("+", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | factor MINUS term
      { $$ = new BinaryOpNode("-", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    ;

term
    : unary
      { $$ = $1; }
    | term STAR unary
      { $$ = new BinaryOpNode("*", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | term SLASH unary
      { $$ = new BinaryOpNode("/", Parser.<ExpressionNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    ;

unary
    : primary
      { $$ = $1; }
    | reference
      { $$ = $1; }
    | reference IS type_indicator
      { $$ = new IsTypeNode(Parser.<ReferenceNode>cast($1), Parser.<TypeIndicator>cast($3)); }
    | PLUS unary   %prec UPLUS
      { $$ = new UnaryOpNode("+", Parser.<ExpressionNode>cast($2)); }
    | MINUS unary  %prec UMINUS
      { $$ = new UnaryOpNode("-", Parser.<ExpressionNode>cast($2)); }
    | NOT unary
      { $$ = new UnaryOpNode("not", Parser.<ExpressionNode>cast($2)); }
    ;

primary
    : literal        { $$ = $1; }
    | func_literal   { $$ = $1; }
    | array_literal  { $$ = $1; }
    | tuple_literal  { $$ = $1; }
    | LPAREN expression RPAREN
      { $$ = $2; }
    ;

literal
    : INT_LIT     { $$ = new IntLiteralNode(Parser.<Integer>cast($1)); }
    | REAL_LIT    { $$ = new RealLiteralNode(Parser.<Double>cast($1)); }
    | STRING_LIT  { $$ = new StringLiteralNode(Parser.<String>cast($1)); }
    | TRUE        { $$ = new BoolLiteralNode(true); }
    | FALSE       { $$ = new BoolLiteralNode(false); }
    | NONE        { $$ = new NoneLiteralNode(); }
    ;

array_literal
    : LBRACK RBRACK
      { $$ = new ArrayLiteralNode(new ArrayList<ExpressionNode>()); }
    | LBRACK expr_list RBRACK
      { $$ = new ArrayLiteralNode(Parser.<List<ExpressionNode>>cast($2)); }
    ;

tuple_literal
    : LBRACE RBRACE
      { $$ = new TupleLiteralNode(new ArrayList<TupleElementNode>()); }
    | LBRACE tuple_elements RBRACE
      { $$ = new TupleLiteralNode(Parser.<List<TupleElementNode>>cast($2)); }
    ;

tuple_elements
    : tuple_element
      { List<TupleElementNode> l = new ArrayList<>(); l.add(Parser.<TupleElementNode>cast($1)); $$ = l; }
    | tuple_elements COMMA tuple_element
      { Parser.<List<TupleElementNode>>cast($1).add(Parser.<TupleElementNode>cast($3)); $$ = $1; }
    ;

tuple_element
    : expression
      { $$ = new TupleElementNode(null, Parser.<ExpressionNode>cast($1)); }
    | IDENT ASSIGN expression
      { $$ = new TupleElementNode(Parser.<String>cast($1), Parser.<ExpressionNode>cast($3)); }
    ;

reference
    : IDENT
      { $$ = new VariableRefNode(Parser.<String>cast($1)); }
    | reference LBRACK expression RBRACK
      { $$ = new ArrayAccessNode(Parser.<ReferenceNode>cast($1), Parser.<ExpressionNode>cast($3)); }
    | reference DOT IDENT
      { $$ = new DotNameAccessNode(Parser.<ReferenceNode>cast($1), Parser.<String>cast($3)); }
    | reference DOT INT_LIT
      { $$ = new DotIndexAccessNode(Parser.<ReferenceNode>cast($1), Parser.<Integer>cast($3)); }
    | reference LPAREN opt_expr_list RPAREN
      { $$ = new FunctionCallNode(Parser.<ReferenceNode>cast($1), Parser.<List<ExpressionNode>>cast($3)); }
    ;

opt_expr_list
    : /* empty */
      { $$ = new ArrayList<ExpressionNode>(); }
    | expr_list
      { $$ = $1; }
    ;

func_literal
    : FUNC opt_param_list func_body
      { $$ = new FuncLiteralNode(Parser.<List<String>>cast($2), Parser.<FuncBodyNode>cast($3)); }
    ;

opt_param_list
    : /* empty */
      { $$ = new ArrayList<String>(); }
    | LPAREN RPAREN
      { $$ = new ArrayList<String>(); }
    | LPAREN param_list RPAREN
      { $$ = $2; }
    ;

param_list
    : IDENT
      { List<String> l = new ArrayList<>(); l.add(Parser.<String>cast($1)); $$ = l; }
    | param_list COMMA IDENT
      { Parser.<List<String>>cast($1).add(Parser.<String>cast($3)); $$ = $1; }
    ;

func_body
    : ARROW expression
      { $$ = new FuncBodyExprNode(Parser.<ExpressionNode>cast($2)); }
    | ARROW expression END_ARROW
      { $$ = new FuncBodyExprNode(Parser.<ExpressionNode>cast($2)); }
    | IS body END
      { $$ = new FuncBodyBlockNode(Parser.<BlockNode>cast($2)); }
    ;

type_indicator
    : TYPE_INT     { $$ = TypeIndicator.INT; }
    | TYPE_REAL    { $$ = TypeIndicator.REAL; }
    | TYPE_BOOL    { $$ = TypeIndicator.BOOL; }
    | TYPE_STRING  { $$ = TypeIndicator.STRING; }
    | NONE         { $$ = TypeIndicator.NONE; }
    | TYPE_ARRAY   { $$ = TypeIndicator.ARRAY; }
    | TYPE_TUPLE   { $$ = TypeIndicator.TUPLE; }
    | LBRACK RBRACK { $$ = TypeIndicator.ARRAY; }
    | LBRACE RBRACE { $$ = TypeIndicator.TUPLE; }
    | TYPE_FUNC    { $$ = TypeIndicator.FUNC; }
    ;

%%
