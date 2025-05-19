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
  | ID '=' expr                    #AssignmentExpr
  ;

// semantic expressions
expr:
    sign=('+'|'-') expr                                   #ExprUnary
    | expr op=('*'|'/') expr                              #ExprMulDiv
    | expr op=('+'|'-') expr                              #ExprPlusMinus
    | expr '|' channel? expr                              #ExprPipeExpr
    | expr '|' channel? assignment                        #ExprPipeAssignment
    | expr '|' channel? output                            #ExprPipeOutput
    | STRING                                              #ExprStr
    | INT                                                 #ExprInt
    | FLOAT                                               #ExprFloat
    | ID                                                  #ExprId
    | '!' expr '!'                                        #ExprExecute
    | TYPE '(' expr ')'                                   #ExprConvert    COMEÇAR AQUI
    | '(' expr ')'                                        #ExprParens
    | input ('|' output)                                  #ExprPipeInputOuput
    | input                                               #ExprPipeInputCast
    | cast '|' assignment                                 #ExprPipeCast
    | 'NL'                                                #ExprNL
    | expr '|' output          	                          #PipeSimples    
    | program_expr '|' channel? output                    #PipePrograma 
    ;
    
// Expressões que resultam em programas (para pipes)
program_expr:
    '!' expr '!'                                        #ProgramCreation
    | ID                                                #ProgramVariable
    ;
    
// pipe expressions
channel:
      '$'   #DollarChannel
    |'|'    #StdoutChannel  
    | '&'   #StderrChannel 
    | '?'   #ExitChannel    
    ;

output:
    'stdout'    #Stdout
    | 'stderr'  #Stderr
    ;

input:
    'stdin' STRING  #Stdin
    ;

cast: 
    TYPE '(' expr ')'  #TypeCast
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
