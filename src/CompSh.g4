grammar CompSh;

program: (stat ';'?)* EOF;

stat
  : declaration                     #StatDeclaration
  | expr                            #StatExpr
  ;

declaration:
  ID ':' TYPE;

// semantic expressions
expr:
    sign=('+'|'-') expr                                   #ExprUnary
    | expr op=('*'|'/') expr                              #ExprMulDiv
    | expr op=('+'|'-') expr                              #ExprPlusMinus
    | 'store' 'in'? ID (':' TYPE)?                        #ExprPipeAssignement
    |'stdout'                                             #ExprStdout
    | 'stderr'                                            #ExprStderr
    | STRING                                              #ExprStr
    | INT                                                 #ExprInt
    | FLOAT                                               #ExprFloat
    | ID                                                  #ExprId
    | TYPE '(' expr ')'                                   #ExprTypeCast
    | '!' expr '!'                                        #ExprExecute
    | TYPE '(' expr ')'                                   #ExprConvert
    | '(' expr ')'                                        #ExprParens
    | 'stdin' expr                                        #ExprStdin
    | 'NL'                                                #ExprNL  
    | expr '|' channel? expr                              #ExprPipe
    ;
    
// pipe expressions
channel:
      '$'   #DollarChannel
    |'|'    #StdoutChannel  
    | '&'   #StderrChannel 
    | '?'   #ExitChannel    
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

// Todo
// class programResult -- adicionar
