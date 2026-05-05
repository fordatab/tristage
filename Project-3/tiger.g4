grammar tiger;

/* ────────────────────────────── PARSER ────────────────────────────── */

tiger_program
    : MAIN LET declaration_segment IN BEGIN_ stat_seq END EOF
    ;

/* ---------- declarations ---------- */

declaration_segment : var_declaration* funct_declaration* ;

var_declaration : VAR id_list COLON type (ASSIGN constval)? SEMI ;

funct_declaration : FUNCTION ID LPAREN param_list? RPAREN (COLON type)? BEGIN_ stat_seq END ;

/* ---------- types ---------- */

type
    : type_id
    | ARRAY LBRACK INTLIT RBRACK OF type_id
    ;
type_id    : INT | FLOAT ;
id_list    : ID (COMMA ID)* ;
param_list : param (COMMA param)* ;
param      : ID COLON type ;

/* ─────────────────────────── statements ───────────────────────────── */

stat_seq : stat+ ;

stat
    : IF expr THEN stat_seq (ELSE stat_seq)? ENDIF SEMI
    | WHILE expr DO stat_seq ENDDO SEMI
    | FOR ID ASSIGN expr TO expr DO stat_seq ENDDO SEMI
    | BREAK SEMI
    | RETURN expr SEMI
    | LET declaration_segment IN stat_seq END
    | ID idStatTail
    ;

idStatTail
    : ASSIGN expr SEMI                          #assignStat
    | LBRACK expr RBRACK ASSIGN expr SEMI       #arrayAssign
    | LPAREN expr_list? RPAREN SEMI             #callStat
    ;

/* ─────────────────────────── expressions ──────────────────────────── */
/* precedence & right-associativity via right recursion                 */

expr      : orExpr ;
orExpr    : andExpr (OR  orExpr)? ;
andExpr   : relExpr (AND andExpr)? ;
relExpr   : addExpr (relOp relExpr)? ;          // ← allows chains
addExpr   : mulExpr ((PLUS|MINUS) addExpr)? ;
mulExpr   : unaryExpr ((STAR|DIV)  mulExpr)? ;
unaryExpr : PLUS unaryExpr
          | MINUS unaryExpr
          | primary
          ;

primary
    : LPAREN expr RPAREN
    | constval
    | ID primaryTail
    ;

primaryTail
    : LPAREN expr_list? RPAREN          #callExpr
    | lvalue_tail?                      #varOrArray
    ;

relOp     : EQ | NEQ | LT | GT | LE | GE ;
expr_list : expr (COMMA expr)* ;

/* ──────────────────────────── l-values ────────────────────────────── */

lvalue      : ID lvalue_tail? ;
lvalue_tail : LBRACK expr RBRACK ;

/* ─────────────────────────── constants ────────────────────────────── */

constval : INTLIT | FLOATLIT ;

/* ───────────────────────────── LEXER ──────────────────────────────── */

/* keywords */
MAIN   : 'main' ;    ARRAY  : 'array' ;   BREAK  : 'break' ;
DO     : 'do' ;      IF     : 'if' ;      ELSE   : 'else' ;
FOR    : 'for' ;     FUNCTION : 'function' ;     LET    : 'let' ;
IN     : 'in' ;      OF     : 'of' ;      THEN   : 'then' ;
TO     : 'to' ;      VAR    : 'var' ;     WHILE  : 'while' ;
ENDIF  : 'endif' ;   BEGIN_ : 'begin' ;   END    : 'end' ;
ENDDO  : 'enddo' ;   RETURN : 'return' ;  INT    : 'int' ;
FLOAT  : 'float' ;

/* operators & punctuation */
PLUS   : '+' ;  MINUS : '-' ;  STAR  : '*' ;  DIV   : '/' ;
EQ     : '=' ;  NEQ   : '<>' ; LT    : '<' ;  GT    : '>' ;
LE     : '<=' ; GE    : '>=' ; AND   : '&' ;  OR    : '|' ;
ASSIGN : ':=' ; COMMA : ',' ;  COLON : ':' ;  SEMI  : ';' ;
LPAREN : '(' ;  RPAREN: ')' ;  LBRACK: '[' ;  RBRACK: ']' ;

/* literals & identifiers */
INTLIT   : [0-9]+ ;
FLOATLIT : [0-9]+ '.' [0-9]* | [0-9]+ '.' ;
ID       : [a-zA-Z] ([a-zA-Z]|[0-9]|'_')* ;

/* comments & whitespace */
COMMENT : '/*' .*? '*/' -> skip ;
WS      : [ \t\r\n]+     -> skip ;