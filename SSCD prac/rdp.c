/*
E  → T E'
E' → + T E' | ε
T  → F T'
T' → * F T' | ε
F  → (E) | i
*/

#include<stdio.h>
#include<stdlib.h>

char input[15];
int i = 0;

void advance() {i++;}
void E();
void ED();
void T();
void TD();
void F();
void error() 
{
    printf("Error at pos: %d, unexp sym: %c\n", i, input[i]);
    exit(1);
}

void E()
{
    T(); ED();
}

void ED()
{
    if(input[i]=='+')
    {
        advance(); T(); ED();
    }
}

void T()
{
    F(); TD();
}

void TD()
{
    if(input[i]=='*')
    {
        advance(); F(); TD();
    }
}

void F()
{
    if(input[i]=='(')
    {
        advance(); E();
        if(input[i]==')') advance();
        else error();
    }
    else if(input[i]=='i') advance();
    else error();
}

int main()
{
    printf("Enter expression: ");
    scanf("%s", input);
    E();
    if(input[i]=='\0') printf("Success\n");
    else printf("Failure\n");
    return 0;
}