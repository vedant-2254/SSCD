%{
    
#include<stdio.h>
#include<string.h>
#include<stdlib.h>

int yylex();
void yyerror(const char *s);

extern FILE *yyin;

%}

%union
{
    char *str
}

%token<str> ID num
%token WH OB CB  ASSIGN ROP SC


%%

S:
    WH OB cond CB stmt {
        printf("S-> while (cond) stmt\n");
    }
    ;

cond:
    ID ROP ID {
        printf("cond -> id ROP id\n");
    }
    ;

stmt:
    ID ASSIGN num SC {
    printf("stmt -> id AOP number SC\n");
}
;

%%

int main(int argc, char *argv[])
{
    if (argc<2)
    {
        printf("Usage: %s <inputfile>\n", argv[0]);
        return 1;
    }

    yyin = fopen(argv[1], "r");
    if(!yyin)
    {
        perror("Error opneing file");
        return 1;
    }

    yyparse();
    fclose(yyin);
    return 0;
}

void yyerror(const char *s)
{
    fprintf(stderr, "Error: %s\n", s);
}