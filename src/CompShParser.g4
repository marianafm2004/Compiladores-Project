parser grammar CompShParser;

options {
  tokenVocab = CompShLexer;
  }

program: stat* EOF;

stat
  : execute                       #StatExecute
  | expr PIPE STDOUT SEMI        #StatStdout
  ;


// execute an external program (direct input or variable call)
execute
    : BANG string=STRING BANG      #ExecuteString
    | BANG id=ID BANG          #ExecuteId
    ;


expr
    : exprAdd
  ;

exprAdd
    : exprAdd '+' exprMult        # Add
    | exprAdd '-' exprMult        # Sub
    | exprMult                    # ToMult
  ;

exprMult
    : exprMult '*' exprAtom       # Mul
    | exprMult '/' exprAtom       # Div
    | exprAtom                    # ToAtom
  ;

exprAtom
    : '('expr')'                  # Parens
    | INT                         # Integer
    | REAL                        # Real
    | STRING                      # Text
  ;