grammar CompSh;

program: (stat ';'?)* EOF;

stat
  : declaration ';'?                    #StatDeclaration
  | assignment ';'?                     #StatAssignment
  | expr ';'?                           #StatExpr
  ;


declaration:
  ID ':' TYPE;


assignment:
  'store' 'in' ID                  #AssignmentDefault
  | 'store' 'in' ID ':' TYPE       #AssignmentDeclare
  ;


// semantic expressions
expr:
    sign=('+'|'-') expr                                         #ExprUnary
    | expr op=('*'|'/') expr                                    #ExprMulDiv
    | expr op=('+'|'-') expr                                    #ExprPlusMinus
    | STRING                                                    #ExprStr
    | INT                                                       #ExprInt
    | FLOAT                                                     #ExprFloat
    | ID                                                        #ExprId
    | '!' expr '!'                                              #ExprExecute
    | TYPE '(' expr ')'                                         #ExprConvert
    | '(' expr ')'                                              #ExprParens 
    | expr '|' channel? expr                                    #ExprPipeExpr
    | expr '|' channel? assignment                              #ExprPipeAssignment
    | expr '|' channel? output                                  #ExprPipeOutput
    | input ('|' output)                                        #ExprPipeInputOuput
    | input                                                     #ExprPipeInputCast
    | cast '|' assignment                                       #ExprPipeCast
    | 'NL'                                                      #ExprNL
  ;


// pipe expressions
channel:
    '$' | '|' | '&' | '?'
  ;

output:
    'stdout'
    | 'stderr'
  ;

input:
    'stdin' STRING?
  ;

cast: 
    TYPE '(' expr ')'
  ;


// data types
TYPE: TEXT | INTEGER | REAL | PROGRAM;
TEXT: 'text';
INTEGER: 'integer';
REAL: 'real';
PROGRAM: 'program';

// identifier
ID: LETTER (LETTER | DIGIT)*;

// numbers
INT: DIGIT+;
FLOAT: (DIGIT+ '.' DIGIT* | '.' DIGIT+) ([eE][+-]?[0-9]+)?; // C like floats (10. or .90 or 10e-9)

// string
STRING: '"' .*? '"'; // escape not handled

// building blocks
fragment DIGIT: [0-9];
fragment LETTER: [a-zA-Z_];

// ignores (add comments here)
WS: [ \t\r\n]+ -> skip;
LINE_COMMENT: '#' .*? '\n' -> skip;            // only one line comment
COMMENT: '##' (COMMENT | .)*? '##' -> skip;    // multi-line comment