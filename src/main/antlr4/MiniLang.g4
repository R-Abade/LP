grammar MiniLang;

@header {
package org.example;
}

// Entry point
program: declaration* mainStart EOF;

// Main method
mainStart: 'public' 'static' 'void' 'main' '(' ')' codeBlock;

// Code block
codeBlock: '{' code* '}';

code: declaration
    | assignment
    | whileLoop
    | forLoop
    | ifExpression
    | orExpression ';';

// Variable declarations
declaration: type variable ';'                          # simpleDeclaration
           | type variableList ';'                      # listDeclaration
           | type '[' ']' variable ';'                  # arrayDeclaration
           | matrixDeclaration                          # matrixDeclarationStmt
           ;

matrixDeclaration: type variable '=' 'new' type arraySize ';'     # matrixDeclarationNew
                 | type variable '=' arrayAssignment              # matrixDeclarationInit
                 ;

variableList: variable (',' variable)*;

type: 'int' | 'char' | 'string' | 'double' | 'float' | 'boolean';

variable: ID;

// Array/Matrix operations
arraySize: ('[' number ']')+;

arrayAssignment: '{' arrayLine '}' ';'
               | '{' variableList '}' ';'
               ;

arrayLine: '{' variableList '}' (',' '{' variableList '}')*;

// Assignment
assignment: variable '=' orExpression ';'                    # simpleAssignment
          | type variable '=' orExpression ';'               # assignmentWithDeclaration
          ;

// Control structures
whileLoop: 'while' '(' orExpression ')' codeBlock;

forLoop: 'for' '(' assignment orExpression ';' forAssignment ')' codeBlock;

forAssignment: variable '=' orExpression;

ifExpression: 'if' '(' orExpression ')' codeBlock elseIfPart* elsePart?;

elseIfPart: 'else' 'if' '(' orExpression ')' codeBlock;

elsePart: 'else' codeBlock;

// Logical expressions (OR has lowest precedence)
orExpression: andExpression ('||' andExpression)*;

// Logical AND
andExpression: notExpression ('&&' notExpression)*;

// Logical NOT
notExpression: '!' notExpression                # notExpr
             | relationalExpression             # notPassthrough
             ;

// Relational expressions
relationalExpression: mathExpression op=('>' | '<' | '==' | '!=' | '>=' | '<=') mathExpression  # relational
                    | mathExpression                                                             # relationalPassthrough
                    ;

// Mathematical expressions (addition/subtraction)
mathExpression: mathExpression op=('+' | '-') term    # addSub
              | term                                   # mathPassthrough
              ;

// Mathematical terms (multiplication/division)
term: term op=('*' | '/') factor       # mulDiv
    | factor                           # termPassthrough
    ;

// Factors (highest precedence)
factor: '(' orExpression ')'           # parentheses
      | number                         # numberFactor
      | variable                       # variableFactor
      | 'true'                         # booleanTrue
      | 'false'                        # booleanFalse
      | STRING                         # stringFactor
      | CHAR                           # charFactor
      ;

// Numbers
number: INT | FLOAT_NUM;

// Lexer rules
INT: [0-9]+;

FLOAT_NUM: [0-9]+ '.' [0-9]+;

ID: [a-zA-Z][a-zA-Z0-9]*;

STRING: '"' (~["\r\n])* '"';

CHAR: '\'' . '\'';

// Whitespace and comments
WS: [ \t\r\n]+ -> skip;

LINE_COMMENT: '//' ~[\r\n]* -> skip;

BLOCK_COMMENT: '/*' .*? '*/' -> skip;