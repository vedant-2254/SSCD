%{
#include "y.tab.h"
%}

id     [a-zA-Z_][a-zA-Z0-9_]*
number [0-9]+

%%

"while" {return WH;}
"(" {return OB;}
"id" {return id;}
"<" {return ROP;}
")" {return CB;}
"=" {return AOP;}
"number" {return num;}
";" {return SC;}
%%

int yywrap() { return 1; }