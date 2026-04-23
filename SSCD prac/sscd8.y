%{
    #include<stdio.h>
    #include "y.tab.h"
%}

%union {int val1; char *val2;}

%token <val> num
%token <val2> ID
%token OB CB SC Plop Muop AOP Sop

%type <val> E T F ED                //Specify the type for non-terminals

%left Plop                         //Define operator precedence and associativity
%left Muop

%%
ED : E SC         {printf("%d\n", $1);}
   | ID AOP E SC  {printf("%d\n", $3);}
   ;

E : E Plop T      {$$ = $1 + $3;}
  | T             {$$ = $1;}
  ;

T : T Muop F      {$$ = $1 * $3;}
  | F             {$$ = $1;}
  ;

F : OB E CB       {$$ = $2;}
  | num           {$$ = $1;}
  ;
%%

int main()
{
    yyparse();
    return 0;
}

int yyerror(char *str)
{
    printf("This is an error\n");
    return 0;
}