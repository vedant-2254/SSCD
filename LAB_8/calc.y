%{

%}

%token ID AOP NUM

%%

E: E '+' E  {printf("E-> E + E");};
E: NUM  {printf("E-> num");};

%%

yyerror(char *str)
{
    printf("This is an error.");
}

main()
{
    yyparse();
}
