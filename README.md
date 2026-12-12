# Intérprete del lenguaje Simple (ANTLR 4)

Intérprete en Java de un lenguaje pequeño llamado Simple, hecho con ANTLR 4.9.2 y Maven. Curso Compiladores e Intérpretes, Instituto Tecnológico de Costa Rica.

> Respaldo de [ChrisRC7/Interprete-Compiladores-E-Interpretess](https://github.com/ChrisRC7/Interprete-Compiladores-E-Interpretess) con su historial completo.

## El lenguaje

La gramática está en `src/main/antlr4/.../Simple.g4`. Un programa empieza con `program <nombre> {` y admite:

- Declaración y asignación de variables (`var`).
- Impresión con `println`.
- Condicionales `if` / `else`.
- Suma, resta, multiplicación y división.
- Booleanos `true` y `false`.
- Tres operaciones propias: `sigmoid`, `bayes` (inferencia bayesiana) y `nand`.

Cada construcción del lenguaje es un nodo del árbol sintáctico en `ast/`: `Addition`, `Subtraction`, `Multiplication`, `Division`, `If`, `Println`, `VarDecl`, `Var_Assign`, `Var_Ref`, `Constant`, `Sigmoid`, `BayesianInference` y `LogicalNand`. Cada nodo se evalúa con `execute`.

## Cómo compilarlo

```
mvn package
```

El plugin de ANTLR genera el analizador léxico y el sintáctico. La clase de entrada es `Main.java`.
