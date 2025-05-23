grammar CompSh;

program: (stat ';'?)* EOF;

stat
  : declaration                     #StatDeclaration
  | expr                            #StatExpr
  | boolExpr                        #StatBoolExpr
  | 'if' boolExpr 'then' (stat ';'?)* ('else' (stat ';'?)*)? 'end'   #StatIf
  | LOOP (stat ';'?)* UNTIL boolExpr 'end'                           #StatLoopUntil
  | LOOP WHILE boolExpr DO (stat ';'?)* 'end'                        #StatLoopWhile
  | LOOP (stat ';'?)* WHILE boolExpr DO (stat ';'?)* 'end'           #StatLoopMiddle
  ;

declaration:
  ID (',' ID)* ':' TYPE;

// semantic expressions
expr returns[String varName, Value val]
    : sign=('+'|'-') expr                                 #ExprUnary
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
    | '!!' expr '!!'                                      #ExprExecuteIsh
    | '(' expr ')'                                        #ExprParens
    | 'stdin' expr                                        #ExprStdin
    | 'NL'                                                #ExprNL  
    | expr '|' channel? expr                              #ExprPipe
    | 'true'					   	  #ExprBoolTrue
    | 'false'						  #ExprBoolFalse
    ;
    
// pipe expressions
channel:
      '$'   #DollarChannel
    |'|'    #StdoutChannel  
    | '&'   #StderrChannel 
    | '?'   #ExitChannel    
    ;

boolExpr
    : boolExpr '||' boolTerm           # OrExpr
    | boolTerm                         # SingleBool
    ;

boolTerm
    : boolTerm '&&' boolFactor         # AndExpr
    | boolFactor                       # SingleTerm
    ;

boolFactor
    : '!' boolFactor                   # NotExpr
    | relExpr                          # BoolRelationalExpr
    | '(' boolExpr ')'                 # ParenBool
    ;

relExpr
    : expr relOp expr                  # RelationalExpr
    ;

relOp
    : '==' | '!=' | '<' | '<=' | '>' | '>=' | '/='
    ;

// data types
TYPE: TEXT | INTEGER | REAL | PROGRAM | BOOLEAN;
TEXT: 'text';
INTEGER: 'integer';
REAL: 'real';
PROGRAM: 'program';
BOOLEAN: 'boolean';

// Loop keywords
LOOP: 'loop';
WHILE: 'while';
UNTIL: 'until';
DO: 'do';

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