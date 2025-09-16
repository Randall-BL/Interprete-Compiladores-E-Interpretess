grammar Simple;

@parser::header{
    import java.util.Map;
    import java.util.HashMap;
    import java.util.List;
    import java.util.ArrayList;
    import com.miorganizacion.simple.interprete.ast.*;
}

@parser::members{
    
}

// ===========================
// Analizador Sintáctico (Gramatica)
// ===========================


// Definición de la estructura principal del programa
program: PROGRAM ID BRACKET_OPEN
    {
        List<ASTNode> body = new ArrayList<ASTNode>();
        Map<String, Object> symbolTable = new HashMap<String, Object>();
    } 
    (sentence{body.add($sentence.node);})*
    BRACKET_CLOSE
    {
        for (ASTNode n: body){
            n.execute(symbolTable);
        }
    };

// Sentencias posibles en el lenguaje
sentence returns [ASTNode node]: println {$node = $println.node;}
                | conditional{$node = $conditional.node;}
                | var_decl {$node = $var_decl.node;}
                | var_assign {$node = $var_assign.node;}
                ;

// Instrucción println para imprimir valores 
println returns [ASTNode node]: PRINTLN expression SEMICOLON
        {$node = new Println($expression.node);};
        
// Estructura de control condicional (if-else)
conditional returns [ASTNode node]: IF PAR_OPEN expression PAR_CLOSE
             {
                List<ASTNode> body = new ArrayList<ASTNode>();
             }
             BRACKET_OPEN (s1=sentence{body.add($s1.node);})* BRACKET_CLOSE
             ELSE
             {
                List<ASTNode> elseBody = new ArrayList<ASTNode>();
             }
             BRACKET_OPEN (s2=sentence{elseBody.add($s2.node);})* BRACKET_CLOSE
             {
                $node = new If($expression.node, body, elseBody);
             }
             ;

// Declaración de variables    
var_decl returns [ASTNode node]:
    VAR ID SEMICOLON {$node = new VarDecl($ID.text);}
;

// Asignación de variables
var_assign returns [ASTNode node]:
    ID ASSIGN expression SEMICOLON {$node = new Var_Assign($ID.text, $expression.node);}
;

// Expresiones matematicas con suma y resta
expression returns [ASTNode node]:
    t1=factor {$node = $t1.node;} 
    ((PLUS t2=factor {$node = new Addition($node, $t2.node);}) | 
     (MINUS t2=factor {$node = new Subtraction($node, $t2.node);})
    )*;

// Expresiones matematicas con multiplicación y división
factor returns [ASTNode node]: 
    t1=term {$node = $t1.node;}
    ((MULT t2=term {$node = new Multiplication($node, $t2.node);}) | 
     (DIV t2=term {$node = new Division($node, $t2.node);})
    )*;

// Terminos basicos: números, booleanos, variables, funciones especiales
term returns [ASTNode node]: 
    NUMBER {$node = new Constant(Double.parseDouble($NUMBER.text));}
    | BOOLEAN {$node = new Constant(Boolean.parseBoolean($BOOLEAN.text));}
    | ID {$node = new Var_Ref($ID.text);}
    | PAR_OPEN expression PAR_CLOSE {$node = $expression.node;}
    | | SIGMOID PAR_OPEN expression PAR_CLOSE {$node = new Sigmoid($expression.node);}
    | | BAYES PAR_OPEN pA=expression COMMA pBGA=expression COMMA pB=expression PAR_CLOSE 
      {$node = new BayesianInference($pA.node, $pBGA.node, $pB.node);}
    | NAND PAR_OPEN op1=expression COMMA op2=expression PAR_CLOSE 
      {$node = new LogicalNand($op1.node, $op2.node);}
    ;

// ===========================
// Analizador Lexico (Tokens)
// ===========================
// Definimos los tokens que representan palabras clave, operadores y símbolos.

PROGRAM: 'program';
VAR: 'var';
PRINTLN: 'println';
IF: 'if';
ELSE: 'else';
SIGMOID: 'sigmoid';
BAYES: 'bayes';
NAND: 'nand'; 
COMMA: ',';

PLUS: '+';
MINUS: '-';
MULT: '*';
DIV: '/';

AND: '&&';
OR: '||';
NOT: '!';

GT: '>';
LT: '<';
GEQ: '>=';
LEQ: '<=';
EQ: '==';
NEQ: '!=';

ASSIGN: '=';

BRACKET_OPEN: '{';
BRACKET_CLOSE: '}';

PAR_OPEN: '(';
PAR_CLOSE: ')';

SEMICOLON: ';';

BOOLEAN: 'true' | 'false';

ID: [a-zA-Z_][a-zA-Z0-9_]*;

NUMBER: [0-9]+ ('.' [0-9]+)?;

WS: [ \t\n\r]+ -> skip;