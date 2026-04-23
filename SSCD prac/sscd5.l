%{
    #include<stdio.h>
    #include<stdlib.h>
    #include<string.h>
    extern FILE *yyin;

    struct Symbol
    {
        char name[64];
        char type[16];
    }    table[100];

    int count = 0;

    int exists(const char *sym)
    {
        for(int i=0; <count; i++)
        {
            if(strcmp(table[i].name, sym) == 0) return 1;
        }
        return 0;
    }

    void insert(const char *sym, const char *type)
    {
        if(!exists(sym))
        {
            strcpy(table[count].name, sym);
            strcpy(table[count].type, type);
            count++;
        }
    }

    void showTable()
    {
        printf("\n--- SYMBOL TABLE ---\n");
        printf("%-20s %-20s\n", "NAME", "TYPE");
        for(int i=0; i<count; i++)
        {
            printf("%-20s %20-s\n", table[i].name, table[i].type);
        }
    }
%}

keyword      (int|float|char|if|else|for|return|while)
identifier   [a-zA-Z][a-zA-Z0-9_]*
number       [0-9]+(\.[0-9]+)?
operator     [+\-*/=<>]
string       \"([^\"\\]|\\.)*\"
comment      \/\/[^\n]*
space        [ \t\n]

%%

{keyword}       {printf("%s is a keyword\n", yytext);}
{identifier}    {printf("%s is a identifier\n", yytext);  insert(yytext, "id");}
{number}        { printf("%s is a number\n", yytext); }
{operator}      { printf("%s is an operator\n", yytext); }
{string}        { printf("%s is a string literal\n", yytext); }
{comment}       { printf("%s is a comment\n", yytext); }
{space}         { /* ignore whitespace */ }
.               { printf("%s unknown token\n", yytext); }

"("             { printf("( is an opening parenthesis\n"); }
")"             { printf(") is a closing parenthesis\n"); }
"{"             { printf("{ is an opening brace\n"); }
"}"             { printf("} is a closing brace\n"); }
";"             { printf("; is a semicolon\n"); }

%%

int main()
{
    yyin = fopen("sample.c", "r");
    if(!yyin)
    {
        return 1;
    }
    yylex();
    showTable();
    return 0;
}

int yywrap()
{
    return 1;
}