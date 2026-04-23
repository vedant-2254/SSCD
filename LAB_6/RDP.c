#include<stdio.h>
#include<stdlib.h>
#include<string.h>
#include<ctype.h>

char input[10];
int i = 0;

void E();
void ED();
void T();
void TD();
void F();

void advance()
{
    //increments the pointer
    i++;
}

void error()
{
    printf("Error at position %d, unexpected symbol at '%c'\n", i, input[i]);
    exit(1);
}

void E()
{
    T();
    ED();
}

void ED()
{
    if(input[i] == '+')
    {
        advance();
        T();
        ED();
    }
    // else Epsillion -> do nothing
}

void T()
{
    F();
    TD();
}

void TD()
{
    if(input[i] == '*')
    {
        advance();
        F();
        TD();
    }
    // else Epsillion -> do nothing
}

void F()
{
    if(input[i] == 'i')
    {
        advance();
    }
    else if(input[i] == '(')
    {
        advance();
        E();
        if(input[i] == ')')
        {
            advance();
        }
        else
        {
            advance();
        }
    }
    else
    {
        advance();
    }
}

int main()
{
    printf("Enter the input string: ");
    scanf("%s", input);
    E();  //start from E (start symbol)

    if(input[i] == '\0') printf("Parsing successful! \n");
    else printf("Parsing failed. Unparsed input remaining at position %d.\n", i);

    return 0;
}

/*
GRAMMAR:
    E -> TE'
    E' -> +TE' | e
    T -> FT'
    T' -> *FT' | e
    F -> (e) | i
*/