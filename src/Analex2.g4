/**
 * R Language Lexer
 */
// RLexer.g4
lexer grammar Analex2;

// KEYWORDS
VARIABLES      : 'VARIABLES';
ASSIGNMENTS    : 'ASSIGNMENTS';
APPEND         : 'append';
ADD            : 'add';
MINUS          : 'minus';
TIMES          : 'times';
AND            : 'and';
OR             : 'or';
NOT            : 'not';

// TYPES
HLIST          : 'HList';
ILIST          : 'IList';
BLIST          : 'BList';
INTEGER_TYPE   : 'Integer';
BOOLEAN_TYPE   : 'Boolean';

// LITERALS
BOOLEAN        : 'true' | 'false';
INTEGER        : '-'? [0-9]+;

// IDENTIFIERS
ID             : [a-zA-Z] [a-zA-Z0-9]*;

// OPERATORS AND PUNCTUATION
ASSIGN         : '=';
LPAREN         : '(';
RPAREN         : ')';
LBRACK         : '[';
RBRACK         : ']';
COMMA          : ',';
SEMICOLON      : ';';

// WHITESPACE AND COMMENTS
WS             : [ \t\r\n]+ -> skip;
COMMENT        : '//' ~[\r\n]* -> skip;