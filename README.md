# interpreter
## Lexical Analyzer

The first stage of the interpreter's operation is lexical analysis, which translates the program text into 
tokens (lexemes) for further processing.

To implement this, the `Lexer` and `Token` classes were created.

The `Token` class stores the type of the lexical unit (enum `TokenType`), its value, and the line number for 
debugging and error reporting.

The `Lexer` class implements methods to convert the input string (code file) into an array of lexemes. It reads 
the input file character by character and determines which token type the character belongs to. When it encounters
letters, it reads the word to the end and then checks via a map whether it is a keyword; if not, it is treated as 
an identifier. When a digit is encountered, it reads as long as digits follow, then checks for a decimal point to
handle real numbers and continues reading digits; if a letter is encountered within the number, it is treated as 
an error.

After the array is formed, it will be passed to the syntactic analysis stage, but for now, it is simply 
printed to the console.

**Running the analyzer:**
```bash
javac -d out src/Main.java src/lexer/*.java
java -cp out Main test.dyn
```
## Syntax analyzer
Сейчас есть только его скелет, скорее позвоночник даже
Идея - читаем исходный файл, отправляем в лексер (адаптер лексера), он создает массив лексем и по 1 кормит ими Bison (через интерфейс),
тот выполняет необходимые методы, которые мы указываем в parser.y на нужные конструкции (пока только сложение, и то не факт, что верное, я просто пытался все это завести)
они строят дерево, которое в конце и печатается

Для работы нужно скачать bison
'sudo apt install bison' в линуксе или wsl
запуск : 'bison --language=java parser.y'
он создаст (обновит) файл Parser.java в соответсвии с 'parser.y'
потом просто запускаем проект, он выведет дерево для програмы 'test.dyn' - INPUT_FILE  из Main
Where test.dyn is the name of the file containing the code.

## AST interpreter

`Main` now reads a `.dyn` file, builds its AST, runs the existing semantic
checks, and executes the original AST. Running the original tree preserves
block scopes and lexical closures; the optimizer currently flattens some
blocks, which can change those scopes. Without an argument, `Main` runs
`tests/test10.dyn`.

```bash
javac -encoding UTF-8 -d out src/*.java src/lexer/*.java src/tree/*.java src/tree/*/*.java src/semantic/*.java src/runtime/*.java
java -cp out Main tests/runtime_closure.dyn
javac -encoding UTF-8 -cp out -d out tests/InterpreterTest.java
java -cp out InterpreterTest
```

The interpreter supports variables, arrays with one-based sparse indices,
tuples with named and positional fields, arithmetic, type checks, conditions,
loops, recursion, higher-order functions, and lexical closures. Functions can
be passed as arguments, returned from other functions, and stored in tuples.
Expression-bodied functions
(`func(x) => x * x`) return the expression's value. Block-bodied functions
(`func(x) is ... end`) return a value with `return`; otherwise they return
`none`.
Short `if` and expression-bodied `func` may also end with `end` on the same
line as `=>`. The parser accepts the test corpus's `if not x is int` form
without `then`.

`src/Parser.java` is generated from `src/parser.y`. After changing the grammar,
regenerate it with `bison --language=java parser.y` from the `src` directory.
