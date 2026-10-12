/* A Bison parser, made by GNU Bison 3.8.2.  */

/* Skeleton implementation for Bison LALR(1) parsers in Java

   Copyright (C) 2007-2015, 2018-2021 Free Software Foundation, Inc.

   This program is free software: you can redistribute it and/or modify
   it under the terms of the GNU General Public License as published by
   the Free Software Foundation, either version 3 of the License, or
   (at your option) any later version.

   This program is distributed in the hope that it will be useful,
   but WITHOUT ANY WARRANTY; without even the implied warranty of
   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
   GNU General Public License for more details.

   You should have received a copy of the GNU General Public License
   along with this program.  If not, see <https://www.gnu.org/licenses/>.  */

/* As a special exception, you may create a larger work that contains
   part or all of the Bison parser skeleton and distribute that work
   under terms of your choice, so long as that work isn't itself a
   parser generator using the skeleton or a modified version thereof
   as a parser skeleton.  Alternatively, if you modify or redistribute
   the parser skeleton itself, you may (at your option) remove this
   special exception, which will cause the skeleton and the resulting
   Bison output files to be licensed under the GNU General Public
   License without this special exception.

   This special exception was added by the Free Software Foundation in
   version 2.2 of Bison.  */

/* DO NOT RELY ON FEATURES THAT ARE NOT DOCUMENTED in the manual,
   especially those whose name start with YY_ or yy_.  They are
   private implementation details that can be changed or removed.  */


/* First part of user prologue.  */
/* "src/parser.y":1  */

    import java.util.ArrayList;
    import java.util.List;

    import tree.*;
    import tree.Interface.*;
    import tree.Expressions.*;
    import tree.Literals.*;
    import tree.References.*;
    import tree.Statements.*;

/* "src/Parser.java":52  */


import java.text.MessageFormat;
import java.util.ArrayList;

/**
 * A Bison parser, automatically generated from <tt>src/parser.y</tt>.
 *
 * @author LALR (1) parser skeleton written by Paolo Bonzini.
 */
class Parser
{
  /** Version number for the Bison executable that generated this parser.  */
  public static final String bisonVersion = "3.8.2";

  /** Name of the skeleton that generated this parser.  */
  public static final String bisonSkeleton = "lalr1.java";






  public enum SymbolKind
  {
    S_YYEOF(0),                    /* "end of file"  */
    S_YYerror(1),                  /* error  */
    S_YYUNDEF(2),                  /* "invalid token"  */
    S_VAR(3),                      /* VAR  */
    S_FUNC(4),                     /* FUNC  */
    S_IF(5),                       /* IF  */
    S_THEN(6),                     /* THEN  */
    S_ELSE(7),                     /* ELSE  */
    S_END(8),                      /* END  */
    S_LOOP(9),                     /* LOOP  */
    S_WHILE(10),                   /* WHILE  */
    S_FOR(11),                     /* FOR  */
    S_IN(12),                      /* IN  */
    S_EXIT(13),                    /* EXIT  */
    S_RETURN(14),                  /* RETURN  */
    S_PRINT(15),                   /* PRINT  */
    S_IS(16),                      /* IS  */
    S_AND(17),                     /* AND  */
    S_OR(18),                      /* OR  */
    S_XOR(19),                     /* XOR  */
    S_NOT(20),                     /* NOT  */
    S_TRUE(21),                    /* TRUE  */
    S_FALSE(22),                   /* FALSE  */
    S_NONE(23),                    /* NONE  */
    S_TYPE_INT(24),                /* TYPE_INT  */
    S_TYPE_REAL(25),               /* TYPE_REAL  */
    S_TYPE_BOOL(26),               /* TYPE_BOOL  */
    S_TYPE_STRING(27),             /* TYPE_STRING  */
    S_TYPE_ARRAY(28),              /* TYPE_ARRAY  */
    S_TYPE_TUPLE(29),              /* TYPE_TUPLE  */
    S_TYPE_FUNC(30),               /* TYPE_FUNC  */
    S_IDENT(31),                   /* IDENT  */
    S_INT_LIT(32),                 /* INT_LIT  */
    S_REAL_LIT(33),                /* REAL_LIT  */
    S_STRING_LIT(34),              /* STRING_LIT  */
    S_PLUS(35),                    /* PLUS  */
    S_MINUS(36),                   /* MINUS  */
    S_STAR(37),                    /* STAR  */
    S_SLASH(38),                   /* SLASH  */
    S_ASSIGN(39),                  /* ASSIGN  */
    S_ARROW(40),                   /* ARROW  */
    S_EQ(41),                      /* EQ  */
    S_NEQ(42),                     /* NEQ  */
    S_LT(43),                      /* LT  */
    S_LE(44),                      /* LE  */
    S_GT(45),                      /* GT  */
    S_GE(46),                      /* GE  */
    S_DOT(47),                     /* DOT  */
    S_DDOT(48),                    /* DDOT  */
    S_COMMA(49),                   /* COMMA  */
    S_SEMICOLON(50),               /* SEMICOLON  */
    S_LPAREN(51),                  /* LPAREN  */
    S_RPAREN(52),                  /* RPAREN  */
    S_LBRACK(53),                  /* LBRACK  */
    S_RBRACK(54),                  /* RBRACK  */
    S_LBRACE(55),                  /* LBRACE  */
    S_RBRACE(56),                  /* RBRACE  */
    S_UMINUS(57),                  /* UMINUS  */
    S_UPLUS(58),                   /* UPLUS  */
    S_YYACCEPT(59),                /* $accept  */
    S_program(60),                 /* program  */
    S_statements(61),              /* statements  */
    S_statement(62),               /* statement  */
    S_declaration(63),             /* declaration  */
    S_vardef_list(64),             /* vardef_list  */
    S_vardef(65),                  /* vardef  */
    S_assignment(66),              /* assignment  */
    S_if_stmt(67),                 /* if_stmt  */
    S_ifshort_stmt(68),            /* ifshort_stmt  */
    S_while_stmt(69),              /* while_stmt  */
    S_loop_stmt(70),               /* loop_stmt  */
    S_for_header(71),              /* for_header  */
    S_exit_stmt(72),               /* exit_stmt  */
    S_return_stmt(73),             /* return_stmt  */
    S_print_stmt(74),              /* print_stmt  */
    S_expr_list(75),               /* expr_list  */
    S_body(76),                    /* body  */
    S_expression(77),              /* expression  */
    S_relation(78),                /* relation  */
    S_factor(79),                  /* factor  */
    S_term(80),                    /* term  */
    S_unary(81),                   /* unary  */
    S_primary(82),                 /* primary  */
    S_literal(83),                 /* literal  */
    S_array_literal(84),           /* array_literal  */
    S_tuple_literal(85),           /* tuple_literal  */
    S_tuple_elements(86),          /* tuple_elements  */
    S_tuple_element(87),           /* tuple_element  */
    S_reference(88),               /* reference  */
    S_opt_expr_list(89),           /* opt_expr_list  */
    S_func_literal(90),            /* func_literal  */
    S_opt_param_list(91),          /* opt_param_list  */
    S_param_list(92),              /* param_list  */
    S_func_body(93),               /* func_body  */
    S_type_indicator(94);          /* type_indicator  */


    private final int yycode_;

    SymbolKind (int n) {
      this.yycode_ = n;
    }

    private static final SymbolKind[] values_ = {
      SymbolKind.S_YYEOF,
      SymbolKind.S_YYerror,
      SymbolKind.S_YYUNDEF,
      SymbolKind.S_VAR,
      SymbolKind.S_FUNC,
      SymbolKind.S_IF,
      SymbolKind.S_THEN,
      SymbolKind.S_ELSE,
      SymbolKind.S_END,
      SymbolKind.S_LOOP,
      SymbolKind.S_WHILE,
      SymbolKind.S_FOR,
      SymbolKind.S_IN,
      SymbolKind.S_EXIT,
      SymbolKind.S_RETURN,
      SymbolKind.S_PRINT,
      SymbolKind.S_IS,
      SymbolKind.S_AND,
      SymbolKind.S_OR,
      SymbolKind.S_XOR,
      SymbolKind.S_NOT,
      SymbolKind.S_TRUE,
      SymbolKind.S_FALSE,
      SymbolKind.S_NONE,
      SymbolKind.S_TYPE_INT,
      SymbolKind.S_TYPE_REAL,
      SymbolKind.S_TYPE_BOOL,
      SymbolKind.S_TYPE_STRING,
      SymbolKind.S_TYPE_ARRAY,
      SymbolKind.S_TYPE_TUPLE,
      SymbolKind.S_TYPE_FUNC,
      SymbolKind.S_IDENT,
      SymbolKind.S_INT_LIT,
      SymbolKind.S_REAL_LIT,
      SymbolKind.S_STRING_LIT,
      SymbolKind.S_PLUS,
      SymbolKind.S_MINUS,
      SymbolKind.S_STAR,
      SymbolKind.S_SLASH,
      SymbolKind.S_ASSIGN,
      SymbolKind.S_ARROW,
      SymbolKind.S_EQ,
      SymbolKind.S_NEQ,
      SymbolKind.S_LT,
      SymbolKind.S_LE,
      SymbolKind.S_GT,
      SymbolKind.S_GE,
      SymbolKind.S_DOT,
      SymbolKind.S_DDOT,
      SymbolKind.S_COMMA,
      SymbolKind.S_SEMICOLON,
      SymbolKind.S_LPAREN,
      SymbolKind.S_RPAREN,
      SymbolKind.S_LBRACK,
      SymbolKind.S_RBRACK,
      SymbolKind.S_LBRACE,
      SymbolKind.S_RBRACE,
      SymbolKind.S_UMINUS,
      SymbolKind.S_UPLUS,
      SymbolKind.S_YYACCEPT,
      SymbolKind.S_program,
      SymbolKind.S_statements,
      SymbolKind.S_statement,
      SymbolKind.S_declaration,
      SymbolKind.S_vardef_list,
      SymbolKind.S_vardef,
      SymbolKind.S_assignment,
      SymbolKind.S_if_stmt,
      SymbolKind.S_ifshort_stmt,
      SymbolKind.S_while_stmt,
      SymbolKind.S_loop_stmt,
      SymbolKind.S_for_header,
      SymbolKind.S_exit_stmt,
      SymbolKind.S_return_stmt,
      SymbolKind.S_print_stmt,
      SymbolKind.S_expr_list,
      SymbolKind.S_body,
      SymbolKind.S_expression,
      SymbolKind.S_relation,
      SymbolKind.S_factor,
      SymbolKind.S_term,
      SymbolKind.S_unary,
      SymbolKind.S_primary,
      SymbolKind.S_literal,
      SymbolKind.S_array_literal,
      SymbolKind.S_tuple_literal,
      SymbolKind.S_tuple_elements,
      SymbolKind.S_tuple_element,
      SymbolKind.S_reference,
      SymbolKind.S_opt_expr_list,
      SymbolKind.S_func_literal,
      SymbolKind.S_opt_param_list,
      SymbolKind.S_param_list,
      SymbolKind.S_func_body,
      SymbolKind.S_type_indicator
    };

    static final SymbolKind get(int code) {
      return values_[code];
    }

    public final int getCode() {
      return this.yycode_;
    }

    /* Return YYSTR after stripping away unnecessary quotes and
       backslashes, so that it's suitable for yyerror.  The heuristic is
       that double-quoting is unnecessary unless the string contains an
       apostrophe, a comma, or backslash (other than backslash-backslash).
       YYSTR is taken from yytname.  */
    private static String yytnamerr_(String yystr)
    {
      if (yystr.charAt (0) == '"')
        {
          StringBuffer yyr = new StringBuffer();
          strip_quotes: for (int i = 1; i < yystr.length(); i++)
            switch (yystr.charAt(i))
              {
              case '\'':
              case ',':
                break strip_quotes;

              case '\\':
                if (yystr.charAt(++i) != '\\')
                  break strip_quotes;
                /* Fall through.  */
              default:
                yyr.append(yystr.charAt(i));
                break;

              case '"':
                return yyr.toString();
              }
        }
      return yystr;
    }

    /* YYTNAME[SYMBOL-NUM] -- String name of the symbol SYMBOL-NUM.
       First, the terminals, then, starting at \a YYNTOKENS_, nonterminals.  */
    private static final String[] yytname_ = yytname_init();
  private static final String[] yytname_init()
  {
    return new String[]
    {
  "\"end of file\"", "error", "\"invalid token\"", "VAR", "FUNC", "IF",
  "THEN", "ELSE", "END", "LOOP", "WHILE", "FOR", "IN", "EXIT", "RETURN",
  "PRINT", "IS", "AND", "OR", "XOR", "NOT", "TRUE", "FALSE", "NONE",
  "TYPE_INT", "TYPE_REAL", "TYPE_BOOL", "TYPE_STRING", "TYPE_ARRAY",
  "TYPE_TUPLE", "TYPE_FUNC", "IDENT", "INT_LIT", "REAL_LIT", "STRING_LIT",
  "PLUS", "MINUS", "STAR", "SLASH", "ASSIGN", "ARROW", "EQ", "NEQ", "LT",
  "LE", "GT", "GE", "DOT", "DDOT", "COMMA", "SEMICOLON", "LPAREN",
  "RPAREN", "LBRACK", "RBRACK", "LBRACE", "RBRACE", "UMINUS", "UPLUS",
  "$accept", "program", "statements", "statement", "declaration",
  "vardef_list", "vardef", "assignment", "if_stmt", "ifshort_stmt",
  "while_stmt", "loop_stmt", "for_header", "exit_stmt", "return_stmt",
  "print_stmt", "expr_list", "body", "expression", "relation", "factor",
  "term", "unary", "primary", "literal", "array_literal", "tuple_literal",
  "tuple_elements", "tuple_element", "reference", "opt_expr_list",
  "func_literal", "opt_param_list", "param_list", "func_body",
  "type_indicator", null
    };
  }

    /* The user-facing name of this symbol.  */
    public final String getName() {
      return yytnamerr_(yytname_[yycode_]);
    }

  };


  /**
   * Communication interface between the scanner and the Bison-generated
   * parser <tt>Parser</tt>.
   */
  public interface Lexer {
    /* Token kinds.  */
    /** Token "end of file", to be returned by the scanner.  */
    static final int YYEOF = 0;
    /** Token error, to be returned by the scanner.  */
    static final int YYerror = 256;
    /** Token "invalid token", to be returned by the scanner.  */
    static final int YYUNDEF = 257;
    /** Token VAR, to be returned by the scanner.  */
    static final int VAR = 1;
    /** Token FUNC, to be returned by the scanner.  */
    static final int FUNC = 2;
    /** Token IF, to be returned by the scanner.  */
    static final int IF = 3;
    /** Token THEN, to be returned by the scanner.  */
    static final int THEN = 4;
    /** Token ELSE, to be returned by the scanner.  */
    static final int ELSE = 5;
    /** Token END, to be returned by the scanner.  */
    static final int END = 6;
    /** Token LOOP, to be returned by the scanner.  */
    static final int LOOP = 7;
    /** Token WHILE, to be returned by the scanner.  */
    static final int WHILE = 8;
    /** Token FOR, to be returned by the scanner.  */
    static final int FOR = 9;
    /** Token IN, to be returned by the scanner.  */
    static final int IN = 10;
    /** Token EXIT, to be returned by the scanner.  */
    static final int EXIT = 11;
    /** Token RETURN, to be returned by the scanner.  */
    static final int RETURN = 12;
    /** Token PRINT, to be returned by the scanner.  */
    static final int PRINT = 13;
    /** Token IS, to be returned by the scanner.  */
    static final int IS = 14;
    /** Token AND, to be returned by the scanner.  */
    static final int AND = 15;
    /** Token OR, to be returned by the scanner.  */
    static final int OR = 16;
    /** Token XOR, to be returned by the scanner.  */
    static final int XOR = 17;
    /** Token NOT, to be returned by the scanner.  */
    static final int NOT = 18;
    /** Token TRUE, to be returned by the scanner.  */
    static final int TRUE = 19;
    /** Token FALSE, to be returned by the scanner.  */
    static final int FALSE = 20;
    /** Token NONE, to be returned by the scanner.  */
    static final int NONE = 21;
    /** Token TYPE_INT, to be returned by the scanner.  */
    static final int TYPE_INT = 22;
    /** Token TYPE_REAL, to be returned by the scanner.  */
    static final int TYPE_REAL = 23;
    /** Token TYPE_BOOL, to be returned by the scanner.  */
    static final int TYPE_BOOL = 24;
    /** Token TYPE_STRING, to be returned by the scanner.  */
    static final int TYPE_STRING = 25;
    /** Token TYPE_ARRAY, to be returned by the scanner.  */
    static final int TYPE_ARRAY = 26;
    /** Token TYPE_TUPLE, to be returned by the scanner.  */
    static final int TYPE_TUPLE = 27;
    /** Token TYPE_FUNC, to be returned by the scanner.  */
    static final int TYPE_FUNC = 28;
    /** Token IDENT, to be returned by the scanner.  */
    static final int IDENT = 30;
    /** Token INT_LIT, to be returned by the scanner.  */
    static final int INT_LIT = 31;
    /** Token REAL_LIT, to be returned by the scanner.  */
    static final int REAL_LIT = 32;
    /** Token STRING_LIT, to be returned by the scanner.  */
    static final int STRING_LIT = 33;
    /** Token PLUS, to be returned by the scanner.  */
    static final int PLUS = 40;
    /** Token MINUS, to be returned by the scanner.  */
    static final int MINUS = 41;
    /** Token STAR, to be returned by the scanner.  */
    static final int STAR = 42;
    /** Token SLASH, to be returned by the scanner.  */
    static final int SLASH = 43;
    /** Token ASSIGN, to be returned by the scanner.  */
    static final int ASSIGN = 50;
    /** Token ARROW, to be returned by the scanner.  */
    static final int ARROW = 51;
    /** Token EQ, to be returned by the scanner.  */
    static final int EQ = 52;
    /** Token NEQ, to be returned by the scanner.  */
    static final int NEQ = 53;
    /** Token LT, to be returned by the scanner.  */
    static final int LT = 54;
    /** Token LE, to be returned by the scanner.  */
    static final int LE = 55;
    /** Token GT, to be returned by the scanner.  */
    static final int GT = 56;
    /** Token GE, to be returned by the scanner.  */
    static final int GE = 57;
    /** Token DOT, to be returned by the scanner.  */
    static final int DOT = 60;
    /** Token DDOT, to be returned by the scanner.  */
    static final int DDOT = 61;
    /** Token COMMA, to be returned by the scanner.  */
    static final int COMMA = 62;
    /** Token SEMICOLON, to be returned by the scanner.  */
    static final int SEMICOLON = 63;
    /** Token LPAREN, to be returned by the scanner.  */
    static final int LPAREN = 70;
    /** Token RPAREN, to be returned by the scanner.  */
    static final int RPAREN = 71;
    /** Token LBRACK, to be returned by the scanner.  */
    static final int LBRACK = 72;
    /** Token RBRACK, to be returned by the scanner.  */
    static final int RBRACK = 73;
    /** Token LBRACE, to be returned by the scanner.  */
    static final int LBRACE = 74;
    /** Token RBRACE, to be returned by the scanner.  */
    static final int RBRACE = 75;
    /** Token UMINUS, to be returned by the scanner.  */
    static final int UMINUS = 258;
    /** Token UPLUS, to be returned by the scanner.  */
    static final int UPLUS = 259;

    /** Deprecated, use YYEOF instead.  */
    public static final int EOF = YYEOF;


    /**
     * Method to retrieve the semantic value of the last scanned token.
     * @return the semantic value of the last scanned token.
     */
    Object getLVal();

    /**
     * Entry point for the scanner.  Returns the token identifier corresponding
     * to the next token and prepares to return the semantic value
     * of the token.
     * @return the token identifier corresponding to the next token.
     */
    int yylex() throws java.io.IOException;

    /**
     * Emit an errorin a user-defined way.
     *
     *
     * @param msg The string for the error message.
     */
     void yyerror(String msg);


  }


  /**
   * The object doing lexical analysis for us.
   */
  private Lexer yylexer;





  /**
   * Instantiates the Bison-generated parser.
   * @param yylexer The scanner that will supply tokens to the parser.
   */
  public Parser(Lexer yylexer)
  {

    this.yylexer = yylexer;

  }



  private int yynerrs = 0;

  /**
   * The number of syntax errors so far.
   */
  public final int getNumberOfErrors() { return yynerrs; }

  /**
   * Print an error message via the lexer.
   *
   * @param msg The error message.
   */
  public final void yyerror(String msg) {
      yylexer.yyerror(msg);
  }



  private final class YYStack {
    private int[] stateStack = new int[16];
    private Object[] valueStack = new Object[16];

    public int size = 16;
    public int height = -1;

    public final void push(int state, Object value) {
      height++;
      if (size == height) {
        int[] newStateStack = new int[size * 2];
        System.arraycopy(stateStack, 0, newStateStack, 0, height);
        stateStack = newStateStack;

        Object[] newValueStack = new Object[size * 2];
        System.arraycopy(valueStack, 0, newValueStack, 0, height);
        valueStack = newValueStack;

        size *= 2;
      }

      stateStack[height] = state;
      valueStack[height] = value;
    }

    public final void pop() {
      pop(1);
    }

    public final void pop(int num) {
      // Avoid memory leaks... garbage collection is a white lie!
      if (0 < num) {
        java.util.Arrays.fill(valueStack, height - num + 1, height + 1, null);
      }
      height -= num;
    }

    public final int stateAt(int i) {
      return stateStack[height - i];
    }

    public final Object valueAt(int i) {
      return valueStack[height - i];
    }

    // Print the state stack on the debug stream.
    public void print(java.io.PrintStream out) {
      out.print ("Stack now");

      for (int i = 0; i <= height; i++) {
        out.print(' ');
        out.print(stateStack[i]);
      }
      out.println();
    }
  }

  /**
   * Returned by a Bison action in order to stop the parsing process and
   * return success (<tt>true</tt>).
   */
  public static final int YYACCEPT = 0;

  /**
   * Returned by a Bison action in order to stop the parsing process and
   * return failure (<tt>false</tt>).
   */
  public static final int YYABORT = 1;



  /**
   * Returned by a Bison action in order to start error recovery without
   * printing an error message.
   */
  public static final int YYERROR = 2;

  /**
   * Internal return codes that are not supported for user semantic
   * actions.
   */
  private static final int YYERRLAB = 3;
  private static final int YYNEWSTATE = 4;
  private static final int YYDEFAULT = 5;
  private static final int YYREDUCE = 6;
  private static final int YYERRLAB1 = 7;
  private static final int YYRETURN = 8;


  private int yyerrstatus_ = 0;


  /**
   * Whether error recovery is being done.  In this state, the parser
   * reads token until it reaches a known state, and then restarts normal
   * operation.
   */
  public final boolean recovering ()
  {
    return yyerrstatus_ == 0;
  }

  /** Compute post-reduction state.
   * @param yystate   the current state
   * @param yysym     the nonterminal to push on the stack
   */
  private int yyLRGotoState(int yystate, int yysym) {
    int yyr = yypgoto_[yysym - YYNTOKENS_] + yystate;
    if (0 <= yyr && yyr <= YYLAST_ && yycheck_[yyr] == yystate)
      return yytable_[yyr];
    else
      return yydefgoto_[yysym - YYNTOKENS_];
  }

  private int yyaction(int yyn, YYStack yystack, int yylen)
  {
    /* If YYLEN is nonzero, implement the default value of the action:
       '$$ = $1'.  Otherwise, use the top of the stack.

       Otherwise, the following line sets YYVAL to garbage.
       This behavior is undocumented and Bison
       users should not rely upon it.  */
    Object yyval = (0 < yylen) ? yystack.valueAt(yylen - 1) : yystack.valueAt(0);

    switch (yyn)
      {
          case 2: /* program: statements  */
  if (yyn == 2)
    /* "src/parser.y":130  */
      {
          yyval = new ProgramNode(Parser.<List<StatementNode>>cast(((Object)(yystack.valueAt (0)))));
          ((MyLexer) yylexer).parseResult = yyval;
      };
  break;


  case 3: /* statements: %empty  */
  if (yyn == 3)
    /* "src/parser.y":138  */
      { yyval = new ArrayList<StatementNode>(); };
  break;


  case 4: /* statements: statements statement SEMICOLON  */
  if (yyn == 4)
    /* "src/parser.y":140  */
      { Parser.<List<StatementNode>>cast(((Object)(yystack.valueAt (2)))).add(Parser.<StatementNode>cast(((Object)(yystack.valueAt (1))))); yyval = ((Object)(yystack.valueAt (2))); };
  break;


  case 5: /* statements: statements statement  */
  if (yyn == 5)
    /* "src/parser.y":142  */
      { Parser.<List<StatementNode>>cast(((Object)(yystack.valueAt (1)))).add(Parser.<StatementNode>cast(((Object)(yystack.valueAt (0))))); yyval = ((Object)(yystack.valueAt (1))); };
  break;


  case 6: /* statement: declaration  */
  if (yyn == 6)
    /* "src/parser.y":146  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 7: /* statement: assignment  */
  if (yyn == 7)
    /* "src/parser.y":147  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 8: /* statement: if_stmt  */
  if (yyn == 8)
    /* "src/parser.y":148  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 9: /* statement: ifshort_stmt  */
  if (yyn == 9)
    /* "src/parser.y":149  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 10: /* statement: loop_stmt  */
  if (yyn == 10)
    /* "src/parser.y":150  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 11: /* statement: while_stmt  */
  if (yyn == 11)
    /* "src/parser.y":151  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 12: /* statement: exit_stmt  */
  if (yyn == 12)
    /* "src/parser.y":152  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 13: /* statement: return_stmt  */
  if (yyn == 13)
    /* "src/parser.y":153  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 14: /* statement: print_stmt  */
  if (yyn == 14)
    /* "src/parser.y":154  */
                    { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 15: /* declaration: VAR vardef_list  */
  if (yyn == 15)
    /* "src/parser.y":159  */
      { yyval = new DeclarationNode(Parser.<List<VarDefNode>>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 16: /* vardef_list: vardef  */
  if (yyn == 16)
    /* "src/parser.y":164  */
      { List<VarDefNode> l = new ArrayList<>(); l.add(Parser.<VarDefNode>cast(((Object)(yystack.valueAt (0))))); yyval = l; };
  break;


  case 17: /* vardef_list: vardef_list COMMA vardef  */
  if (yyn == 17)
    /* "src/parser.y":166  */
      { Parser.<List<VarDefNode>>cast(((Object)(yystack.valueAt (2)))).add(Parser.<VarDefNode>cast(((Object)(yystack.valueAt (0))))); yyval = ((Object)(yystack.valueAt (2))); };
  break;


  case 18: /* vardef: IDENT  */
  if (yyn == 18)
    /* "src/parser.y":171  */
      { yyval = new VarDefNode(Parser.<String>cast(((Object)(yystack.valueAt (0)))), null); };
  break;


  case 19: /* vardef: IDENT ASSIGN expression  */
  if (yyn == 19)
    /* "src/parser.y":173  */
      { yyval = new VarDefNode(Parser.<String>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 20: /* assignment: reference ASSIGN expression  */
  if (yyn == 20)
    /* "src/parser.y":178  */
      { yyval = new AssignmentNode(Parser.<ReferenceNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 21: /* if_stmt: IF expression THEN body END  */
  if (yyn == 21)
    /* "src/parser.y":183  */
      { yyval = new IfNode(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (3)))), Parser.<BlockNode>cast(((Object)(yystack.valueAt (1)))), null); };
  break;


  case 22: /* if_stmt: IF expression THEN body ELSE body END  */
  if (yyn == 22)
    /* "src/parser.y":185  */
      { yyval = new IfNode(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (5)))), Parser.<BlockNode>cast(((Object)(yystack.valueAt (3)))), Parser.<BlockNode>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 23: /* ifshort_stmt: IF expression ARROW body  */
  if (yyn == 23)
    /* "src/parser.y":190  */
      { yyval = new IfShortNode(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<BlockNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 24: /* while_stmt: WHILE expression LOOP body END  */
  if (yyn == 24)
    /* "src/parser.y":195  */
      { yyval = new WhileLoopNode(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (3)))), Parser.<BlockNode>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 25: /* loop_stmt: for_header LOOP body END  */
  if (yyn == 25)
    /* "src/parser.y":200  */
      { yyval = new ForLoopNode(Parser.<ForHeaderNode>cast(((Object)(yystack.valueAt (3)))), Parser.<BlockNode>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 26: /* loop_stmt: LOOP body END  */
  if (yyn == 26)
    /* "src/parser.y":202  */
      { yyval = new ForLoopNode(null, Parser.<BlockNode>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 27: /* for_header: FOR expression  */
  if (yyn == 27)
    /* "src/parser.y":207  */
      { yyval = new ForHeaderNode(null, Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0)))), null); };
  break;


  case 28: /* for_header: FOR expression DDOT expression  */
  if (yyn == 28)
    /* "src/parser.y":209  */
      { yyval = new ForHeaderNode(null, Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 29: /* for_header: FOR IDENT IN expression  */
  if (yyn == 29)
    /* "src/parser.y":211  */
      { yyval = new ForHeaderNode(Parser.<String>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0)))), null); };
  break;


  case 30: /* for_header: FOR IDENT IN expression DDOT expression  */
  if (yyn == 30)
    /* "src/parser.y":213  */
      { yyval = new ForHeaderNode(Parser.<String>cast(((Object)(yystack.valueAt (4)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 31: /* exit_stmt: EXIT  */
  if (yyn == 31)
    /* "src/parser.y":218  */
      { yyval = new ExitNode(); };
  break;


  case 32: /* return_stmt: RETURN  */
  if (yyn == 32)
    /* "src/parser.y":223  */
      { yyval = new ReturnNode(null); };
  break;


  case 33: /* return_stmt: RETURN expression  */
  if (yyn == 33)
    /* "src/parser.y":225  */
      { yyval = new ReturnNode(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 34: /* print_stmt: PRINT expr_list  */
  if (yyn == 34)
    /* "src/parser.y":230  */
      { yyval = new PrintNode(Parser.<List<ExpressionNode>>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 35: /* expr_list: expression  */
  if (yyn == 35)
    /* "src/parser.y":235  */
      { List<ExpressionNode> l = new ArrayList<>(); l.add(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); yyval = l; };
  break;


  case 36: /* expr_list: expr_list COMMA expression  */
  if (yyn == 36)
    /* "src/parser.y":237  */
      { Parser.<List<ExpressionNode>>cast(((Object)(yystack.valueAt (2)))).add(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); yyval = ((Object)(yystack.valueAt (2))); };
  break;


  case 37: /* body: statements  */
  if (yyn == 37)
    /* "src/parser.y":242  */
      { yyval = new BlockNode(Parser.<List<StatementNode>>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 38: /* expression: relation  */
  if (yyn == 38)
    /* "src/parser.y":247  */
      { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 39: /* expression: expression OR expression  */
  if (yyn == 39)
    /* "src/parser.y":249  */
      { yyval = new BinaryOpNode("or", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 40: /* expression: expression AND expression  */
  if (yyn == 40)
    /* "src/parser.y":251  */
      { yyval = new BinaryOpNode("and", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 41: /* expression: expression XOR expression  */
  if (yyn == 41)
    /* "src/parser.y":253  */
      { yyval = new BinaryOpNode("xor", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 42: /* relation: factor  */
  if (yyn == 42)
    /* "src/parser.y":258  */
      { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 43: /* relation: relation EQ factor  */
  if (yyn == 43)
    /* "src/parser.y":259  */
                           { yyval = new BinaryOpNode("=",  Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 44: /* relation: relation NEQ factor  */
  if (yyn == 44)
    /* "src/parser.y":260  */
                           { yyval = new BinaryOpNode("/=", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 45: /* relation: relation LT factor  */
  if (yyn == 45)
    /* "src/parser.y":261  */
                           { yyval = new BinaryOpNode("<",  Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 46: /* relation: relation LE factor  */
  if (yyn == 46)
    /* "src/parser.y":262  */
                           { yyval = new BinaryOpNode("<=", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 47: /* relation: relation GT factor  */
  if (yyn == 47)
    /* "src/parser.y":263  */
                           { yyval = new BinaryOpNode(">",  Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 48: /* relation: relation GE factor  */
  if (yyn == 48)
    /* "src/parser.y":264  */
                           { yyval = new BinaryOpNode(">=", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 49: /* factor: term  */
  if (yyn == 49)
    /* "src/parser.y":269  */
      { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 50: /* factor: factor PLUS term  */
  if (yyn == 50)
    /* "src/parser.y":271  */
      { yyval = new BinaryOpNode("+", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 51: /* factor: factor MINUS term  */
  if (yyn == 51)
    /* "src/parser.y":273  */
      { yyval = new BinaryOpNode("-", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 52: /* term: unary  */
  if (yyn == 52)
    /* "src/parser.y":278  */
      { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 53: /* term: term STAR unary  */
  if (yyn == 53)
    /* "src/parser.y":280  */
      { yyval = new BinaryOpNode("*", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 54: /* term: term SLASH unary  */
  if (yyn == 54)
    /* "src/parser.y":282  */
      { yyval = new BinaryOpNode("/", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 55: /* unary: primary  */
  if (yyn == 55)
    /* "src/parser.y":287  */
      { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 56: /* unary: reference  */
  if (yyn == 56)
    /* "src/parser.y":289  */
      { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 57: /* unary: reference IS type_indicator  */
  if (yyn == 57)
    /* "src/parser.y":291  */
      { yyval = new IsTypeNode(Parser.<ReferenceNode>cast(((Object)(yystack.valueAt (2)))), Parser.<TypeIndicator>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 58: /* unary: PLUS primary  */
  if (yyn == 58)
    /* "src/parser.y":293  */
      { yyval = new UnaryOpNode("+", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 59: /* unary: MINUS primary  */
  if (yyn == 59)
    /* "src/parser.y":295  */
      { yyval = new UnaryOpNode("-", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 60: /* unary: NOT primary  */
  if (yyn == 60)
    /* "src/parser.y":297  */
      { yyval = new UnaryOpNode("not", Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 61: /* primary: literal  */
  if (yyn == 61)
    /* "src/parser.y":301  */
                     { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 62: /* primary: func_literal  */
  if (yyn == 62)
    /* "src/parser.y":302  */
                     { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 63: /* primary: array_literal  */
  if (yyn == 63)
    /* "src/parser.y":303  */
                     { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 64: /* primary: tuple_literal  */
  if (yyn == 64)
    /* "src/parser.y":304  */
                     { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 65: /* primary: LPAREN expression RPAREN  */
  if (yyn == 65)
    /* "src/parser.y":306  */
      { yyval = ((Object)(yystack.valueAt (1))); };
  break;


  case 66: /* literal: INT_LIT  */
  if (yyn == 66)
    /* "src/parser.y":310  */
                  { yyval = new IntLiteralNode(Parser.<Integer>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 67: /* literal: REAL_LIT  */
  if (yyn == 67)
    /* "src/parser.y":311  */
                  { yyval = new RealLiteralNode(Parser.<Double>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 68: /* literal: STRING_LIT  */
  if (yyn == 68)
    /* "src/parser.y":312  */
                  { yyval = new StringLiteralNode(Parser.<String>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 69: /* literal: TRUE  */
  if (yyn == 69)
    /* "src/parser.y":313  */
                  { yyval = new BoolLiteralNode(true); };
  break;


  case 70: /* literal: FALSE  */
  if (yyn == 70)
    /* "src/parser.y":314  */
                  { yyval = new BoolLiteralNode(false); };
  break;


  case 71: /* literal: NONE  */
  if (yyn == 71)
    /* "src/parser.y":315  */
                  { yyval = new NoneLiteralNode(); };
  break;


  case 72: /* array_literal: LBRACK RBRACK  */
  if (yyn == 72)
    /* "src/parser.y":320  */
      { yyval = new ArrayLiteralNode(new ArrayList<ExpressionNode>()); };
  break;


  case 73: /* array_literal: LBRACK expr_list RBRACK  */
  if (yyn == 73)
    /* "src/parser.y":322  */
      { yyval = new ArrayLiteralNode(Parser.<List<ExpressionNode>>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 74: /* tuple_literal: LBRACE RBRACE  */
  if (yyn == 74)
    /* "src/parser.y":327  */
      { yyval = new TupleLiteralNode(new ArrayList<TupleElementNode>()); };
  break;


  case 75: /* tuple_literal: LBRACE tuple_elements RBRACE  */
  if (yyn == 75)
    /* "src/parser.y":329  */
      { yyval = new TupleLiteralNode(Parser.<List<TupleElementNode>>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 76: /* tuple_elements: tuple_element  */
  if (yyn == 76)
    /* "src/parser.y":334  */
      { List<TupleElementNode> l = new ArrayList<>(); l.add(Parser.<TupleElementNode>cast(((Object)(yystack.valueAt (0))))); yyval = l; };
  break;


  case 77: /* tuple_elements: tuple_elements COMMA tuple_element  */
  if (yyn == 77)
    /* "src/parser.y":336  */
      { Parser.<List<TupleElementNode>>cast(((Object)(yystack.valueAt (2)))).add(Parser.<TupleElementNode>cast(((Object)(yystack.valueAt (0))))); yyval = ((Object)(yystack.valueAt (2))); };
  break;


  case 78: /* tuple_element: expression  */
  if (yyn == 78)
    /* "src/parser.y":341  */
      { yyval = new TupleElementNode(null, Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 79: /* tuple_element: IDENT ASSIGN expression  */
  if (yyn == 79)
    /* "src/parser.y":343  */
      { yyval = new TupleElementNode(Parser.<String>cast(((Object)(yystack.valueAt (2)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 80: /* reference: IDENT  */
  if (yyn == 80)
    /* "src/parser.y":348  */
      { yyval = new VariableRefNode(Parser.<String>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 81: /* reference: reference LBRACK expression RBRACK  */
  if (yyn == 81)
    /* "src/parser.y":350  */
      { yyval = new ArrayAccessNode(Parser.<ReferenceNode>cast(((Object)(yystack.valueAt (3)))), Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 82: /* reference: reference DOT IDENT  */
  if (yyn == 82)
    /* "src/parser.y":352  */
      { yyval = new DotNameAccessNode(Parser.<ReferenceNode>cast(((Object)(yystack.valueAt (2)))), Parser.<String>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 83: /* reference: reference DOT INT_LIT  */
  if (yyn == 83)
    /* "src/parser.y":354  */
      { yyval = new DotIndexAccessNode(Parser.<ReferenceNode>cast(((Object)(yystack.valueAt (2)))), Parser.<Integer>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 84: /* reference: reference LPAREN opt_expr_list RPAREN  */
  if (yyn == 84)
    /* "src/parser.y":356  */
      { yyval = new FunctionCallNode(Parser.<ReferenceNode>cast(((Object)(yystack.valueAt (3)))), Parser.<List<ExpressionNode>>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 85: /* opt_expr_list: %empty  */
  if (yyn == 85)
    /* "src/parser.y":361  */
      { yyval = new ArrayList<ExpressionNode>(); };
  break;


  case 86: /* opt_expr_list: expr_list  */
  if (yyn == 86)
    /* "src/parser.y":363  */
      { yyval = ((Object)(yystack.valueAt (0))); };
  break;


  case 87: /* func_literal: FUNC opt_param_list func_body  */
  if (yyn == 87)
    /* "src/parser.y":368  */
      { yyval = new FuncLiteralNode(Parser.<List<String>>cast(((Object)(yystack.valueAt (1)))), Parser.<FuncBodyNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 88: /* opt_param_list: %empty  */
  if (yyn == 88)
    /* "src/parser.y":373  */
      { yyval = new ArrayList<String>(); };
  break;


  case 89: /* opt_param_list: LPAREN RPAREN  */
  if (yyn == 89)
    /* "src/parser.y":375  */
      { yyval = new ArrayList<String>(); };
  break;


  case 90: /* opt_param_list: LPAREN param_list RPAREN  */
  if (yyn == 90)
    /* "src/parser.y":377  */
      { yyval = ((Object)(yystack.valueAt (1))); };
  break;


  case 91: /* param_list: IDENT  */
  if (yyn == 91)
    /* "src/parser.y":382  */
      { List<String> l = new ArrayList<>(); l.add(Parser.<String>cast(((Object)(yystack.valueAt (0))))); yyval = l; };
  break;


  case 92: /* param_list: param_list COMMA IDENT  */
  if (yyn == 92)
    /* "src/parser.y":384  */
      { Parser.<List<String>>cast(((Object)(yystack.valueAt (2)))).add(Parser.<String>cast(((Object)(yystack.valueAt (0))))); yyval = ((Object)(yystack.valueAt (2))); };
  break;


  case 93: /* func_body: ARROW expression  */
  if (yyn == 93)
    /* "src/parser.y":389  */
      { yyval = new FuncBodyExprNode(Parser.<ExpressionNode>cast(((Object)(yystack.valueAt (0))))); };
  break;


  case 94: /* func_body: IS body END  */
  if (yyn == 94)
    /* "src/parser.y":391  */
      { yyval = new FuncBodyBlockNode(Parser.<BlockNode>cast(((Object)(yystack.valueAt (1))))); };
  break;


  case 95: /* type_indicator: TYPE_INT  */
  if (yyn == 95)
    /* "src/parser.y":395  */
                   { yyval = TypeIndicator.INT; };
  break;


  case 96: /* type_indicator: TYPE_REAL  */
  if (yyn == 96)
    /* "src/parser.y":396  */
                   { yyval = TypeIndicator.REAL; };
  break;


  case 97: /* type_indicator: TYPE_BOOL  */
  if (yyn == 97)
    /* "src/parser.y":397  */
                   { yyval = TypeIndicator.BOOL; };
  break;


  case 98: /* type_indicator: TYPE_STRING  */
  if (yyn == 98)
    /* "src/parser.y":398  */
                   { yyval = TypeIndicator.STRING; };
  break;


  case 99: /* type_indicator: TYPE_ARRAY  */
  if (yyn == 99)
    /* "src/parser.y":399  */
                   { yyval = TypeIndicator.ARRAY; };
  break;


  case 100: /* type_indicator: TYPE_TUPLE  */
  if (yyn == 100)
    /* "src/parser.y":400  */
                   { yyval = TypeIndicator.TUPLE; };
  break;


  case 101: /* type_indicator: TYPE_FUNC  */
  if (yyn == 101)
    /* "src/parser.y":401  */
                   { yyval = TypeIndicator.FUNC; };
  break;



/* "src/Parser.java":1378  */

        default: break;
      }

    yystack.pop(yylen);
    yylen = 0;
    /* Shift the result of the reduction.  */
    int yystate = yyLRGotoState(yystack.stateAt(0), yyr1_[yyn]);
    yystack.push(yystate, yyval);
    return YYNEWSTATE;
  }




  /**
   * Parse input from the scanner that was specified at object construction
   * time.  Return whether the end of the input was reached successfully.
   *
   * @return <tt>true</tt> if the parsing succeeds.  Note that this does not
   *          imply that there were no syntax errors.
   */
  public boolean parse() throws java.io.IOException

  {


    /* Lookahead token kind.  */
    int yychar = YYEMPTY_;
    /* Lookahead symbol kind.  */
    SymbolKind yytoken = null;

    /* State.  */
    int yyn = 0;
    int yylen = 0;
    int yystate = 0;
    YYStack yystack = new YYStack ();
    int label = YYNEWSTATE;



    /* Semantic value of the lookahead.  */
    Object yylval = null;



    yyerrstatus_ = 0;
    yynerrs = 0;

    /* Initialize the stack.  */
    yystack.push (yystate, yylval);



    for (;;)
      switch (label)
      {
        /* New state.  Unlike in the C/C++ skeletons, the state is already
           pushed when we come here.  */
      case YYNEWSTATE:

        /* Accept?  */
        if (yystate == YYFINAL_)
          return true;

        /* Take a decision.  First try without lookahead.  */
        yyn = yypact_[yystate];
        if (yyPactValueIsDefault (yyn))
          {
            label = YYDEFAULT;
            break;
          }

        /* Read a lookahead token.  */
        if (yychar == YYEMPTY_)
          {

            yychar = yylexer.yylex ();
            yylval = yylexer.getLVal();

          }

        /* Convert token to internal form.  */
        yytoken = yytranslate_ (yychar);

        if (yytoken == SymbolKind.S_YYerror)
          {
            // The scanner already issued an error message, process directly
            // to error recovery.  But do not keep the error token as
            // lookahead, it is too special and may lead us to an endless
            // loop in error recovery. */
            yychar = Lexer.YYUNDEF;
            yytoken = SymbolKind.S_YYUNDEF;
            label = YYERRLAB1;
          }
        else
          {
            /* If the proper action on seeing token YYTOKEN is to reduce or to
               detect an error, take that action.  */
            yyn += yytoken.getCode();
            if (yyn < 0 || YYLAST_ < yyn || yycheck_[yyn] != yytoken.getCode()) {
              label = YYDEFAULT;
            }

            /* <= 0 means reduce or error.  */
            else if ((yyn = yytable_[yyn]) <= 0)
              {
                if (yyTableValueIsError(yyn)) {
                  label = YYERRLAB;
                } else {
                  yyn = -yyn;
                  label = YYREDUCE;
                }
              }

            else
              {
                /* Shift the lookahead token.  */
                /* Discard the token being shifted.  */
                yychar = YYEMPTY_;

                /* Count tokens shifted since error; after three, turn off error
                   status.  */
                if (yyerrstatus_ > 0)
                  --yyerrstatus_;

                yystate = yyn;
                yystack.push(yystate, yylval);
                label = YYNEWSTATE;
              }
          }
        break;

      /*-----------------------------------------------------------.
      | yydefault -- do the default action for the current state.  |
      `-----------------------------------------------------------*/
      case YYDEFAULT:
        yyn = yydefact_[yystate];
        if (yyn == 0)
          label = YYERRLAB;
        else
          label = YYREDUCE;
        break;

      /*-----------------------------.
      | yyreduce -- Do a reduction.  |
      `-----------------------------*/
      case YYREDUCE:
        yylen = yyr2_[yyn];
        label = yyaction(yyn, yystack, yylen);
        yystate = yystack.stateAt(0);
        break;

      /*------------------------------------.
      | yyerrlab -- here on detecting error |
      `------------------------------------*/
      case YYERRLAB:
        /* If not already recovering from an error, report this error.  */
        if (yyerrstatus_ == 0)
          {
            ++yynerrs;
            if (yychar == YYEMPTY_)
              yytoken = null;
            yyreportSyntaxError(new Context(this, yystack, yytoken));
          }

        if (yyerrstatus_ == 3)
          {
            /* If just tried and failed to reuse lookahead token after an
               error, discard it.  */

            if (yychar <= Lexer.YYEOF)
              {
                /* Return failure if at end of input.  */
                if (yychar == Lexer.YYEOF)
                  return false;
              }
            else
              yychar = YYEMPTY_;
          }

        /* Else will try to reuse lookahead token after shifting the error
           token.  */
        label = YYERRLAB1;
        break;

      /*-------------------------------------------------.
      | errorlab -- error raised explicitly by YYERROR.  |
      `-------------------------------------------------*/
      case YYERROR:
        /* Do not reclaim the symbols of the rule which action triggered
           this YYERROR.  */
        yystack.pop (yylen);
        yylen = 0;
        yystate = yystack.stateAt(0);
        label = YYERRLAB1;
        break;

      /*-------------------------------------------------------------.
      | yyerrlab1 -- common code for both syntax error and YYERROR.  |
      `-------------------------------------------------------------*/
      case YYERRLAB1:
        yyerrstatus_ = 3;       /* Each real token shifted decrements this.  */

        // Pop stack until we find a state that shifts the error token.
        for (;;)
          {
            yyn = yypact_[yystate];
            if (!yyPactValueIsDefault (yyn))
              {
                yyn += SymbolKind.S_YYerror.getCode();
                if (0 <= yyn && yyn <= YYLAST_
                    && yycheck_[yyn] == SymbolKind.S_YYerror.getCode())
                  {
                    yyn = yytable_[yyn];
                    if (0 < yyn)
                      break;
                  }
              }

            /* Pop the current state because it cannot handle the
             * error token.  */
            if (yystack.height == 0)
              return false;


            yystack.pop ();
            yystate = yystack.stateAt(0);
          }

        if (label == YYABORT)
          /* Leave the switch.  */
          break;



        /* Shift the error token.  */

        yystate = yyn;
        yystack.push (yyn, yylval);
        label = YYNEWSTATE;
        break;

        /* Accept.  */
      case YYACCEPT:
        return true;

        /* Abort.  */
      case YYABORT:
        return false;
      }
}




  /**
   * Information needed to get the list of expected tokens and to forge
   * a syntax error diagnostic.
   */
  public static final class Context {
    Context(Parser parser, YYStack stack, SymbolKind token) {
      yyparser = parser;
      yystack = stack;
      yytoken = token;
    }

    private Parser yyparser;
    private YYStack yystack;


    /**
     * The symbol kind of the lookahead token.
     */
    public final SymbolKind getToken() {
      return yytoken;
    }

    private SymbolKind yytoken;
    static final int NTOKENS = Parser.YYNTOKENS_;

    /**
     * Put in YYARG at most YYARGN of the expected tokens given the
     * current YYCTX, and return the number of tokens stored in YYARG.  If
     * YYARG is null, return the number of expected tokens (guaranteed to
     * be less than YYNTOKENS).
     */
    int getExpectedTokens(SymbolKind yyarg[], int yyargn) {
      return getExpectedTokens (yyarg, 0, yyargn);
    }

    int getExpectedTokens(SymbolKind yyarg[], int yyoffset, int yyargn) {
      int yycount = yyoffset;
      int yyn = yypact_[this.yystack.stateAt(0)];
      if (!yyPactValueIsDefault(yyn))
        {
          /* Start YYX at -YYN if negative to avoid negative
             indexes in YYCHECK.  In other words, skip the first
             -YYN actions for this state because they are default
             actions.  */
          int yyxbegin = yyn < 0 ? -yyn : 0;
          /* Stay within bounds of both yycheck and yytname.  */
          int yychecklim = YYLAST_ - yyn + 1;
          int yyxend = yychecklim < NTOKENS ? yychecklim : NTOKENS;
          for (int yyx = yyxbegin; yyx < yyxend; ++yyx)
            if (yycheck_[yyx + yyn] == yyx && yyx != SymbolKind.S_YYerror.getCode()
                && !yyTableValueIsError(yytable_[yyx + yyn]))
              {
                if (yyarg == null)
                  yycount += 1;
                else if (yycount == yyargn)
                  return 0; // FIXME: this is incorrect.
                else
                  yyarg[yycount++] = SymbolKind.get(yyx);
              }
        }
      if (yyarg != null && yycount == yyoffset && yyoffset < yyargn)
        yyarg[yycount] = null;
      return yycount - yyoffset;
    }
  }





  /**
   * Build and emit a "syntax error" message in a user-defined way.
   *
   * @param ctx  The context of the error.
   */
  private void yyreportSyntaxError(Context yyctx) {
      yyerror("syntax error");
  }

  /**
   * Whether the given <code>yypact_</code> value indicates a defaulted state.
   * @param yyvalue   the value to check
   */
  private static boolean yyPactValueIsDefault(int yyvalue) {
    return yyvalue == yypact_ninf_;
  }

  /**
   * Whether the given <code>yytable_</code>
   * value indicates a syntax error.
   * @param yyvalue the value to check
   */
  private static boolean yyTableValueIsError(int yyvalue) {
    return yyvalue == yytable_ninf_;
  }

  private static final short yypact_ninf_ = -61;
  private static final short yytable_ninf_ = -1;

/* YYPACT[STATE-NUM] -- Index in YYTABLE of the portion describing
   STATE-NUM.  */
  private static final short[] yypact_ = yypact_init();
  private static final short[] yypact_init()
  {
    return new short[]
    {
     -61,    32,   220,   -61,   -27,   112,   -61,   112,   138,   -61,
     112,   112,   -61,    -6,   -61,   -61,   -61,   -61,   -61,   -61,
      37,   -61,   -61,   -61,    50,    20,    27,   -61,    17,   188,
     -61,   -61,   -61,   -61,   -61,   -61,   188,   188,   112,    86,
      49,     1,   108,   -13,    29,   -61,   -61,   -61,   -61,   -61,
      -8,   -61,   220,    91,    56,   101,    10,    69,    87,    69,
     -61,   -61,   112,     5,   112,   112,   112,   -27,    -1,     0,
     -61,   -61,   -61,    -4,   -61,   -23,   116,   -61,    69,   -32,
     -61,   -61,   112,   112,   112,   -61,   112,   112,   112,   112,
     112,   112,   112,   112,   112,   112,    99,   -61,   -61,   112,
     112,   112,   130,    69,   -61,   -61,    87,   105,    -7,    69,
     -61,   -61,   -61,     3,   -61,   112,   -61,   -61,   -61,   112,
     164,   -61,    84,   -61,   -61,   -61,   -61,   -13,   -13,   -13,
     -13,   -13,   -13,    29,    29,   -61,   -61,   -61,   -61,   -61,
     -61,   -61,   -61,   -61,   -61,   154,    45,    69,    69,   -61,
     -61,   -61,   133,   -61,   158,    69,    69,   -61,   -61,   -61,
     -61,   112,   -61,   -61,   173,    69,   -61
    };
  }

/* YYDEFACT[STATE-NUM] -- Default reduction number in state STATE-NUM.
   Performed when YYTABLE does not specify something else to do.  Zero
   means the default is an error.  */
  private static final byte[] yydefact_ = yydefact_init();
  private static final byte[] yydefact_init()
  {
    return new byte[]
    {
       3,     0,     2,     1,     0,     0,     3,     0,     0,    31,
      32,     0,    80,     5,     6,     7,     8,     9,    11,    10,
       0,    12,    13,    14,     0,    18,    15,    16,    88,     0,
      69,    70,    71,    66,    67,    68,     0,     0,     0,     0,
       0,     0,    38,    42,    49,    52,    55,    61,    63,    64,
      56,    62,    37,     0,     0,    80,    27,    33,    34,    35,
       4,     3,     0,     0,    85,     0,     0,     0,     0,     0,
      60,    58,    59,     0,    72,     0,    80,    74,    78,     0,
      76,     3,     0,     0,     0,     3,     0,     0,     0,     0,
       0,     0,     0,     0,     0,     0,     0,    26,     3,     0,
       0,     0,     0,    20,    82,    83,    86,     0,     0,    19,
      17,    91,    89,     0,     3,     0,    87,    65,    73,     0,
       0,    75,     0,    40,    39,    41,    23,    43,    44,    45,
      46,    47,    48,    50,    51,    53,    54,    95,    96,    97,
      98,    99,   100,   101,    57,     0,    29,    28,    36,    25,
      84,    81,     0,    90,     0,    93,    79,    77,     3,    21,
      24,     0,    92,    94,     0,    30,    22
    };
  }

/* YYPGOTO[NTERM-NUM].  */
  private static final short[] yypgoto_ = yypgoto_init();
  private static final short[] yypgoto_init()
  {
    return new short[]
    {
     -61,   -61,   182,   -61,   -61,   -61,   121,   -61,   -61,   -61,
     -61,   -61,   -61,   -61,   -61,   -61,   -30,   -60,    -5,   -61,
      89,    19,    36,    13,   -61,   -61,   -61,   -61,    63,     4,
     -61,   -61,   -61,   -61,   -61,   -61
    };
  }

/* YYDEFGOTO[NTERM-NUM].  */
  private static final short[] yydefgoto_ = yydefgoto_init();
  private static final short[] yydefgoto_init()
  {
    return new short[]
    {
       0,     1,    52,    13,    14,    26,    27,    15,    16,    17,
      18,    19,    20,    21,    22,    23,    58,    53,    59,    42,
      43,    44,    45,    46,    47,    48,    49,    79,    80,    50,
     107,    51,    69,   113,   116,   144
    };
  }

/* YYTABLE[YYPACT[STATE-NUM]] -- What to do in state STATE-NUM.  If
   positive, shift that token.  If negative, reduce the rule whose
   number is the opposite.  If YYTABLE_NINF, syntax error.  */
  private static final short[] yytable_ = yytable_init();
  private static final short[] yytable_init()
  {
    return new short[]
    {
      41,   102,    54,    56,    25,    57,    24,    81,    96,    75,
      82,    83,    84,    82,    83,    84,   114,   120,    82,    83,
      84,   122,    92,    93,   121,   126,   101,    82,    83,    84,
     111,   118,     3,    73,   106,    78,   104,   105,   145,    63,
     115,    85,    70,    64,    60,    65,    61,   151,   117,    71,
      72,   112,   152,    28,   154,   153,    24,   103,   100,    66,
     108,   109,    82,    83,    84,    98,    94,    95,    68,    29,
      30,    31,    32,    82,    83,    84,    67,   123,   124,   125,
      76,    33,    34,    35,    36,    37,    82,    83,    84,    62,
      28,   158,   159,   161,   146,   147,   148,    63,   164,    97,
      38,    64,    39,    65,    40,    77,    29,    30,    31,    32,
     155,   133,   134,    99,   156,    78,    28,    12,    33,    34,
      35,    36,    37,   137,   138,   139,   140,   141,   142,   143,
     135,   136,    29,    30,    31,    32,   101,    38,   149,    39,
      74,    40,    28,    12,    33,    34,    35,    36,    37,    86,
      87,    88,    89,    90,    91,   119,   165,   150,    29,    30,
      31,    32,   160,    38,   162,    39,   163,    40,    28,    55,
      33,    34,    35,    36,    37,   127,   128,   129,   130,   131,
     132,   166,     2,   157,    29,    30,    31,    32,   110,    38,
       0,    39,    28,    40,     0,    76,    33,    34,    35,    36,
      37,     0,     0,     0,     0,     0,     0,     0,     0,    30,
      31,    32,     0,     0,     0,    38,     0,    39,     0,    40,
      33,    34,    35,     4,     0,     5,     0,     0,     0,     6,
       7,     8,     0,     9,    10,    11,     0,     0,     0,    38,
       0,    39,     0,    40,     0,     0,     0,     0,     0,     0,
       0,    12
    };
  }

private static final short[] yycheck_ = yycheck_init();
  private static final short[] yycheck_init()
  {
    return new short[]
    {
       5,    61,     7,     8,    31,    10,     2,     6,    16,    39,
      17,    18,    19,    17,    18,    19,    16,    49,    17,    18,
      19,    81,    35,    36,    56,    85,    49,    17,    18,    19,
      31,    54,     0,    38,    64,    40,    31,    32,    98,    47,
      40,    40,    29,    51,    50,    53,     9,    54,    52,    36,
      37,    52,    49,     4,   114,    52,    52,    62,    48,    39,
      65,    66,    17,    18,    19,     9,    37,    38,    51,    20,
      21,    22,    23,    17,    18,    19,    49,    82,    83,    84,
      31,    32,    33,    34,    35,    36,    17,    18,    19,    39,
       4,     7,     8,    48,    99,   100,   101,    47,   158,     8,
      51,    51,    53,    53,    55,    56,    20,    21,    22,    23,
     115,    92,    93,    12,   119,   120,     4,    31,    32,    33,
      34,    35,    36,    24,    25,    26,    27,    28,    29,    30,
      94,    95,    20,    21,    22,    23,    49,    51,     8,    53,
      54,    55,     4,    31,    32,    33,    34,    35,    36,    41,
      42,    43,    44,    45,    46,    39,   161,    52,    20,    21,
      22,    23,     8,    51,    31,    53,     8,    55,     4,    31,
      32,    33,    34,    35,    36,    86,    87,    88,    89,    90,
      91,     8,     0,   120,    20,    21,    22,    23,    67,    51,
      -1,    53,     4,    55,    -1,    31,    32,    33,    34,    35,
      36,    -1,    -1,    -1,    -1,    -1,    -1,    -1,    -1,    21,
      22,    23,    -1,    -1,    -1,    51,    -1,    53,    -1,    55,
      32,    33,    34,     3,    -1,     5,    -1,    -1,    -1,     9,
      10,    11,    -1,    13,    14,    15,    -1,    -1,    -1,    51,
      -1,    53,    -1,    55,    -1,    -1,    -1,    -1,    -1,    -1,
      -1,    31
    };
  }

/* YYSTOS[STATE-NUM] -- The symbol kind of the accessing symbol of
   state STATE-NUM.  */
  private static final byte[] yystos_ = yystos_init();
  private static final byte[] yystos_init()
  {
    return new byte[]
    {
       0,    60,    61,     0,     3,     5,     9,    10,    11,    13,
      14,    15,    31,    62,    63,    66,    67,    68,    69,    70,
      71,    72,    73,    74,    88,    31,    64,    65,     4,    20,
      21,    22,    23,    32,    33,    34,    35,    36,    51,    53,
      55,    77,    78,    79,    80,    81,    82,    83,    84,    85,
      88,    90,    61,    76,    77,    31,    77,    77,    75,    77,
      50,     9,    39,    47,    51,    53,    39,    49,    51,    91,
      82,    82,    82,    77,    54,    75,    31,    56,    77,    86,
      87,     6,    17,    18,    19,    40,    41,    42,    43,    44,
      45,    46,    35,    36,    37,    38,    16,     8,     9,    12,
      48,    49,    76,    77,    31,    32,    75,    89,    77,    77,
      65,    31,    52,    92,    16,    40,    93,    52,    54,    39,
      49,    56,    76,    77,    77,    77,    76,    79,    79,    79,
      79,    79,    79,    80,    80,    81,    81,    24,    25,    26,
      27,    28,    29,    30,    94,    76,    77,    77,    77,     8,
      52,    54,    49,    52,    76,    77,    77,    87,     7,     8,
       8,    48,    31,     8,    76,    77,     8
    };
  }

/* YYR1[RULE-NUM] -- Symbol kind of the left-hand side of rule RULE-NUM.  */
  private static final byte[] yyr1_ = yyr1_init();
  private static final byte[] yyr1_init()
  {
    return new byte[]
    {
       0,    59,    60,    61,    61,    61,    62,    62,    62,    62,
      62,    62,    62,    62,    62,    63,    64,    64,    65,    65,
      66,    67,    67,    68,    69,    70,    70,    71,    71,    71,
      71,    72,    73,    73,    74,    75,    75,    76,    77,    77,
      77,    77,    78,    78,    78,    78,    78,    78,    78,    79,
      79,    79,    80,    80,    80,    81,    81,    81,    81,    81,
      81,    82,    82,    82,    82,    82,    83,    83,    83,    83,
      83,    83,    84,    84,    85,    85,    86,    86,    87,    87,
      88,    88,    88,    88,    88,    89,    89,    90,    91,    91,
      91,    92,    92,    93,    93,    94,    94,    94,    94,    94,
      94,    94
    };
  }

/* YYR2[RULE-NUM] -- Number of symbols on the right-hand side of rule RULE-NUM.  */
  private static final byte[] yyr2_ = yyr2_init();
  private static final byte[] yyr2_init()
  {
    return new byte[]
    {
       0,     2,     1,     0,     3,     2,     1,     1,     1,     1,
       1,     1,     1,     1,     1,     2,     1,     3,     1,     3,
       3,     5,     7,     4,     5,     4,     3,     2,     4,     4,
       6,     1,     1,     2,     2,     1,     3,     1,     1,     3,
       3,     3,     1,     3,     3,     3,     3,     3,     3,     1,
       3,     3,     1,     3,     3,     1,     1,     3,     2,     2,
       2,     1,     1,     1,     1,     3,     1,     1,     1,     1,
       1,     1,     2,     3,     2,     3,     1,     3,     1,     3,
       1,     4,     3,     3,     4,     0,     1,     3,     0,     2,
       3,     1,     3,     2,     3,     1,     1,     1,     1,     1,
       1,     1
    };
  }




  /* YYTRANSLATE_(TOKEN-NUM) -- Symbol number corresponding to TOKEN-NUM
     as returned by yylex, with out-of-bounds checking.  */
  private static final SymbolKind yytranslate_(int t)
  {
    // Last valid token kind.
    int code_max = 259;
    if (t <= 0)
      return SymbolKind.S_YYEOF;
    else if (t <= code_max)
      return SymbolKind.get(yytranslate_table_[t]);
    else
      return SymbolKind.S_YYUNDEF;
  }
  private static final byte[] yytranslate_table_ = yytranslate_table_init();
  private static final byte[] yytranslate_table_init()
  {
    return new byte[]
    {
       0,     3,     4,     5,     6,     7,     8,     9,    10,    11,
      12,    13,    14,    15,    16,    17,    18,    19,    20,    21,
      22,    23,    24,    25,    26,    27,    28,    29,    30,     2,
      31,    32,    33,    34,     2,     2,     2,     2,     2,     2,
      35,    36,    37,    38,     2,     2,     2,     2,     2,     2,
      39,    40,    41,    42,    43,    44,    45,    46,     2,     2,
      47,    48,    49,    50,     2,     2,     2,     2,     2,     2,
      51,    52,    53,    54,    55,    56,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     1,     2,    57,    58
    };
  }


  private static final int YYLAST_ = 251;
  private static final int YYEMPTY_ = -2;
  private static final int YYFINAL_ = 3;
  private static final int YYNTOKENS_ = 59;

/* Unqualified %code blocks.  */
/* "src/parser.y":110  */

    /* Хелпер-каст: обходит автоматический ((Object)(...)) от Bison */
    @SuppressWarnings("unchecked")
    private static <T> T cast(Object o) { return (T) o; }

/* "src/Parser.java":2016  */

}
/* "src/parser.y":404  */
