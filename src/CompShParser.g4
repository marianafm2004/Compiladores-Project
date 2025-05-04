parser grammar CompShParser;

options {
  tokenVocab = CompShLexer;
  }

program: stat* EOF;

stat
    : execute               #StatExecute
  ;

// execute an external program (direct input or variable call)
execute
    : BANG string=STRING BANG      #ExecuteString
    | BANG id=ID BANG          #ExecuteId
    ;