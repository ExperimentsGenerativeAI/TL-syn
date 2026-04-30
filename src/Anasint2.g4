/**
 * R Language Parser
 */
// RParser.g4
parser grammar Anasint2;

options { tokenVocab = Analex2; }

// START RULE
program: variables_section assignments_section EOF;

// SECTIONS
variables_section: VARIABLES declaration+;
assignments_section: ASSIGNMENTS assignment+;

// VARIABLE DECLARATION
declaration: type_specifier id_list SEMICOLON;
type_specifier: HLIST | ILIST | BLIST | INTEGER_TYPE | BOOLEAN_TYPE;
id_list: ID (COMMA ID)*;

// ASSIGNMENT
assignment: ID ASSIGN expression SEMICOLON;

// GENERAL EXPRESSION RULE
// This rule dispatches to more specific, typed expression rules.
expression
    : integer_expression
    | boolean_expression
    | list_expression
    ;

/*
 * TYPE-SPECIFIC EXPRESSION RULES
 * These rules are the core of the solution to prevent false positives.
 * By enforcing that arguments to functions are of the correct expression type,
 * we reject invalid constructs at the parsing stage.
 */

// INTEGER EXPRESSIONS
integer_expression
    : ADD LPAREN integer_expression COMMA integer_expression RPAREN
    | MINUS LPAREN integer_expression COMMA integer_expression RPAREN
    | TIMES LPAREN integer_expression COMMA integer_expression RPAREN
    | INTEGER
    | ID
    ;

// BOOLEAN EXPRESSIONS
boolean_expression
    : AND LPAREN boolean_expression COMMA boolean_expression RPAREN
    | OR LPAREN boolean_expression COMMA boolean_expression RPAREN
    | NOT LPAREN boolean_expression RPAREN
    | BOOLEAN
    | ID
    ;

// LIST EXPRESSIONS
list_expression
    : APPEND LPAREN list_expression COMMA list_expression RPAREN
    | list_literal
    | ID
    ;

// LIST LITERALS
list_literal: LBRACK list_elements? RBRACK;
list_elements: element (COMMA element)*;

/*
 * LIST ELEMENT RULE
 * This rule defines what can be an element within a list.
 * Crucially, it does NOT include 'list_literal' or 'list_expression',
 * which syntactically prevents nested lists like [[b]].
 */
element
    : integer_expression
    | boolean_expression
    ;