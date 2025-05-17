
x: integer;
y: text;

!"ls"! | stdout;

!"ls"! | 10;           # ERRO

!"ls"! | x;            # OK

!"ls"! | "hello";      # ERRO

stdin "input.txt";     # OK

!"ls"! | stdout;       # OK
!"ls"! | stderr;       # OK

!"ls"! | stdoutx;      # ERRO

integer("123");        # OK

integer(!"ls"!);       # ERRO

x + 5;                 # OK

!"ls"! + 10;           # ERRO
