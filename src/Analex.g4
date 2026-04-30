lexer grammar Analex;

// Keywords
VARIABLES : 'VARIABLES';
ASSIGNMENTS : 'ASSIGNMENTS';
HLIST : 'HList';
ILIST : 'IList';
BLIST : 'BList';
INTEGER : 'Integer';
BOOLEAN : 'Boolean';
APPEND : 'append';
ADD : 'add';
MINUS : 'minus';
TIMES : 'times';
AND : 'and';
OR : 'or';
NOT : 'not';
TRUE : 'true';
FALSE : 'false';

// Operators and Punctuation
LPAREN : '(';
RPAREN : ')';
LBRACK : '[';
RBRACK : ']';
SEMI : ';';
COMMA : ',';
ASSIGN : '=';

// Identifiers
ID : [a-zA-Z_] [a-zA-Z_0-9]*;

// Literals
INT : '-'? [0-9]+;

// Whitespace and Comments
WS : [ \t\r\n]+ -> skip;
COMMENT : '//' .*? '\n' -> skip;