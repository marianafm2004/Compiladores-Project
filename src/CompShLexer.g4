lexer grammar CompShLexer;

// characters
BANG: '!';

// operations
PLUS: '+';
MINUS: '-';
MULT: '*';
DIV: '/';
LPAREN: '(';
RPAREN: ')';
PIPE: '|';
STDOUT: 'stdout';
SEMI: ';';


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