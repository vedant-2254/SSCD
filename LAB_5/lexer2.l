%{
#include <stdio.h>
int count = 0;
%}

L [a-zA-Z]
D [0-9]
Kw if|else|while|for|return|break|continue
AOP [+\-*]
LOP [<>]

%%

int|float|char|double|void  { count++; printf("Datatype detected: %s\n", yytext); }
{Kw}                        { count++; printf("Keyword detected: %s\n", yytext); }
{AOP}                       { count++; printf("Arithmetic Operator detected: %s\n", yytext); }
{LOP}                       { count++; printf("Logical Operator detected: %s\n", yytext); }
{L}({L}|{D})*               { count++; printf("Identifier detected: %s\n", yytext); }
{D}+                        { count++; printf("Number detected: %s\n", yytext); }
[ \t\n]+                    { /* Ignore whitespace */ }
.                           { /* Ignore unmatched characters */ }

%%

int main()
{
    yylex();
    printf("\nTotal tokens detected: %d\n", count);
    yywrap();
    return 0;
}

int yywrap()
{
    return 1;
}