%{
    #include <stdio.h>
%}

L   [a-zA-Z]
D   [0-9]
ID  {L}({L}|{D})*

%%

{ID}        { printf("%s : identifier\n", yytext); }
[+*]        { printf("%s : operator\n", yytext); }
{D}+        { printf("%s : number\n", yytext); }

%%

int yywrap() {
    return 1;
}

int main(int argc, char **argv) {
    yylex();
    return 0;
}
