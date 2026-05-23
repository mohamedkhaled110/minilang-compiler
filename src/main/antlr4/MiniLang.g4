grammar MiniLang;

// ─────────────────────────────────────────────
//  PROGRAM ENTRY POINT
// ─────────────────────────────────────────────
program
    : declarationList EOF
    ;

declarationList
    : declaration*
    ;

declaration
    : varDeclaration
    | funDeclaration
    | statement
    ;

// ─────────────────────────────────────────────
//  VARIABLE DECLARATIONS
// ─────────────────────────────────────────────
varDeclaration
    : typeSpecifier ID (ASSIGN expression)? SEMICOLON             # simpleVarDecl
    | typeSpecifier ID LBRACKET INT_LITERAL RBRACKET SEMICOLON     # arrayVarDecl
    ;

typeSpecifier
    : INT_TYPE
    | BOOL_TYPE
    | STRING_TYPE
    | FLOAT_TYPE
    | VOID
    ;

// ─────────────────────────────────────────────
//  FUNCTION DECLARATIONS
// ─────────────────────────────────────────────
funDeclaration
    : typeSpecifier ID LPAREN params RPAREN LBRACE statementList RBRACE
    ;

params
    : paramList
    |                  // empty params
    ;

paramList
    : param (COMMA param)*
    ;

param
    : typeSpecifier ID
    | typeSpecifier ID LBRACKET RBRACKET
    ;

// ─────────────────────────────────────────────
//  STATEMENTS
// ─────────────────────────────────────────────
statementList
    : statement*
    ;

statement
    : expressionStatement
    | assignStatement
    | ifStatement
    | repeatStatement
    | whileStatement
    | readStatement
    | writeStatement
    | returnStatement
    | varDeclaration
    | block
    ;

block
    : LBRACE statementList RBRACE
    ;

expressionStatement
    : expression SEMICOLON
    ;

assignStatement
    : ID ASSIGN expression SEMICOLON                                 # simpleAssign
    | ID assignOp expression SEMICOLON                               # compoundAssign
    | ID LBRACKET expression RBRACKET ASSIGN expression SEMICOLON     # arrayAssign
    ;

assignOp
    : PLUS_ASSIGN
    | MINUS_ASSIGN
    | STAR_ASSIGN
    | SLASH_ASSIGN
    ;

// ─────────────────────────────────────────────
//  CONTROL FLOW
// ─────────────────────────────────────────────
ifStatement
    : IF LPAREN expression RPAREN THEN statementList
      elseIfClause*
      elseClause?
      END
    ;

elseIfClause
    : ELSEIF LPAREN expression RPAREN THEN statementList
    ;

elseClause
    : ELSE statementList
    ;

repeatStatement
    : REPEAT statementList UNTIL LPAREN expression RPAREN SEMICOLON
    ;

whileStatement
    : WHILE LPAREN expression RPAREN DO statementList END
    ;

// ─────────────────────────────────────────────
//  I/O STATEMENTS
// ─────────────────────────────────────────────
readStatement
    : READ ID SEMICOLON
    ;

writeStatement
    : (WRITE | PRINT) expression SEMICOLON
    ;

returnStatement
    : RETURN expression? SEMICOLON
    ;

// ─────────────────────────────────────────────
//  EXPRESSIONS  (precedence encoded bottom-up)
// ─────────────────────────────────────────────
expression
    : expression OR andExpr       # orExpr
    | andExpr                     # andExprPassthrough
    ;

andExpr
    : andExpr AND equalityExpr    # andExpression
    | equalityExpr                # equalityPassthrough
    ;

equalityExpr
    : equalityExpr (EQ | NEQ) relationalExpr  # equalityExpression
    | relationalExpr                          # relationalPassthrough
    ;

relationalExpr
    : relationalExpr (LT | GT | LTE | GTE) addExpr  # relationalExpression
    | addExpr                                       # addPassthrough
    ;

addExpr
    : addExpr (PLUS | MINUS) mulExpr    # addExpression
    | mulExpr                           # mulPassthrough
    ;

mulExpr
    : mulExpr (STAR | SLASH | PERCENT) unaryExpr  # mulExpression
    | unaryExpr                                   # unaryPassthrough
    ;

unaryExpr
    : NOT unaryExpr                   # notExpr
    | MINUS unaryExpr                 # negExpr
    | powerExpr                       # powerPassthrough
    ;

powerExpr
    : primaryExpr POWER powerExpr     # powerExpression
    | primaryExpr                     # primaryPassthrough
    ;

primaryExpr
    : INT_LITERAL                                   # intLit
    | FLOAT_LITERAL                                 # floatLit
    | STRING_LITERAL                                # stringLit
    | CHAR_LITERAL                                  # charLit
    | TRUE                                          # trueLit
    | FALSE                                         # falseLit
    | ID                                            # varRef
    | ID LBRACKET expression RBRACKET               # arrayRef
    | ID LPAREN argList RPAREN                      # funcCall
    | LPAREN expression RPAREN                      # parenExpr
    ;

argList
    : (expression (COMMA expression)*)?
    ;

// ─────────────────────────────────────────────
//  KEYWORDS
// ─────────────────────────────────────────────
IF        : 'if' ;
ELSE      : 'else' ;
ELSEIF    : 'elseif' ;
END       : 'end' ;
REPEAT    : 'repeat' ;
UNTIL     : 'until' ;
WHILE     : 'while' ;
DO        : 'do' ;
READ      : 'read' ;
WRITE     : 'write' ;
PRINT     : 'print' ;
RETURN    : 'return' ;
THEN      : 'then' ;
TRUE      : 'true' ;
FALSE     : 'false' ;
INT_TYPE  : 'int' ;
BOOL_TYPE : 'bool' ;
STRING_TYPE : 'string' ;
FLOAT_TYPE  : 'float' ;
VOID      : 'void' ;
MAIN      : 'main' ;

// ─────────────────────────────────────────────
//  LITERALS
// ─────────────────────────────────────────────
INT_LITERAL   : [0-9]+ ;
FLOAT_LITERAL : [0-9]+ '.' [0-9]* | '.' [0-9]+ ;
STRING_LITERAL: '"' (~["\r\n\\] | '\\' .)* '"' ;
CHAR_LITERAL  : '\'' (~['\r\n\\] | '\\' .) '\'' ;

// ─────────────────────────────────────────────
//  IDENTIFIERS
// ─────────────────────────────────────────────
ID : [a-zA-Z_][a-zA-Z_0-9]* ;

// ─────────────────────────────────────────────
//  ARITHMETIC OPERATORS
// ─────────────────────────────────────────────
PLUS   : '+' ;
MINUS  : '-' ;
STAR   : '*' ;
SLASH  : '/' ;
PERCENT: '%' ;
POWER  : '^' ;

// ─────────────────────────────────────────────
//  RELATIONAL OPERATORS
// ─────────────────────────────────────────────
EQ     : '==' ;
NEQ    : '!=' ;
LT     : '<' ;
GT     : '>' ;
LTE    : '<=' ;
GTE    : '>=' ;

// ─────────────────────────────────────────────
//  LOGICAL OPERATORS
// ─────────────────────────────────────────────
AND    : '&&' ;
OR     : '||' ;
NOT    : '!' ;

// ─────────────────────────────────────────────
//  ASSIGNMENT OPERATORS
// ─────────────────────────────────────────────
ASSIGN       : ':=' ;
PLUS_ASSIGN  : '+=' ;
MINUS_ASSIGN : '-=' ;
STAR_ASSIGN  : '*=' ;
SLASH_ASSIGN : '/=' ;

// ─────────────────────────────────────────────
//  PUNCTUATION & DELIMITERS
// ─────────────────────────────────────────────
LPAREN    : '(' ;
RPAREN    : ')' ;
LBRACE    : '{' ;
RBRACE    : '}' ;
LBRACKET  : '[' ;
RBRACKET  : ']' ;
SEMICOLON : ';' ;
COLON     : ':' ;
COMMA     : ',' ;
DOT       : '.' ;

// ─────────────────────────────────────────────
//  COMMENTS  (skipped)
// ─────────────────────────────────────────────
LINE_COMMENT  : '//' ~[\r\n]* -> skip ;
BLOCK_COMMENT : '/*' .*? '*/' -> skip ;

// ─────────────────────────────────────────────
//  WHITESPACE  (skipped)
// ─────────────────────────────────────────────
WS : [ \t\r\n]+ -> skip ;

// ─────────────────────────────────────────────
//  CATCH-ALL for unrecognised characters
// ─────────────────────────────────────────────
UNKNOWN : . ;

