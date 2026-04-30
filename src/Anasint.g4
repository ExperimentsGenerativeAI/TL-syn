// File: Anasint.g4
parser grammar Anasint;

options { tokenVocab=Analex; }

program : variable_declarations ASSIGNMENTS assignment_sequence;

variable_declarations : VARIABLES declaration+;

declaration : type ID (COMMA ID)* SEMI;

type : HLIST | ILIST | BLIST | INTEGER | BOOLEAN;

assignment_sequence : assignment+;

assignment : ID ASSIGN expression SEMI;

expression :
      function_call
    | list
    | literal
    | ID;

function_call :
      APPEND LPAREN expression COMMA expression RPAREN
    | ADD LPAREN expression COMMA expression RPAREN
    | MINUS LPAREN expression COMMA expression RPAREN
    | TIMES LPAREN expression COMMA expression RPAREN
    | AND LPAREN expression COMMA expression RPAREN
    | OR LPAREN expression COMMA expression RPAREN
    | NOT LPAREN expression RPAREN;

list : LBRACK (expression (COMMA expression)*)? RBRACK;

literal :
      INT
    | boolean_literal;

boolean_literal : TRUE | FALSE;