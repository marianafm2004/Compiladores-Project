grammar CompSh;

program: (stat ';'?)* EOF;

stat
  : declaration                    #StatDeclaration
  | assignment                     #StatAssignment
  | expr                           #StatExpr
  ;


declaration:
  ID ':' 'TEXT' | 'INTEGER' | 'REAL' | 'PROGRAM';

assignment:
  'store' 'in' ID;


// execute an external program (direct input or variable call)
execute
    : '!' expr '!'                 #ExprExecute
    ;


// semantic expressions
expr:
    sign=('+'|'-') expr                                         #ExprUnary
    | expr op=('*'|'/') expr                                    #ExprMulDiv
    | expr op=('+'|'-') expr                                    #ExprPlusMinus
    | STRING                                                    #ExprStr
    | INTEGER                                                   #ExprInt
    | REAL                                                      #ExprReal
    | ID                                                        #ExprId
    | execute                                                   #ExprExecute
    | type=(TEXT | INTEGER | REAL | PROGRAM) '(' expr ')'       #ExprConvert
    | '(' expr ')'                                              #ExprParens 
    | expr PIPE channel_selector? expr                          #ExprPipe
  ;



// pipe expressions
channel_selector:
    [$|&?];
  ;






// characters
PIPE: '|';

// data types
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