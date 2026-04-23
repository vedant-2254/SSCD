%{
    #include<stdio.h>
    #include<string.h>
    #include "y.tab.h"
%}

L [a-zA-Z_]
D [0-9]+
bracketo  [(]
bracketc  [)]
plus      [+]
mult      [*]
sub       [-]
assign_op [=]
space     [ \t\n\r]+
semicolon ;
id ({L}({L}|{D})*)


%%
{D}  { yyval.val = atoi(yytext) printf("%s is a number", yytext) return num; }   // Convert string to integer and return num token
{id} { strcpy(&yyval.val2, yytext) return ID; }                                 // Copy identifier text to yylval and return ID token
{assign_op} {return AOP;}
{plus}      {return Plop;}
{mult}      {return Muop;}
{sub}       {return Sop;}
{bracketo}  {return OB;}
{bracketc}  {return CB;}
{semicolon} {return SC;}
{space}     {}
.           {}
%%

int yywrap()
{
    return 1;
}