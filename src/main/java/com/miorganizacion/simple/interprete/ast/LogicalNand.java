package com.miorganizacion.simple.interprete.ast;

import java.util.Map;

/**
 * Calcula la operación lógica NAND (Not AND), equivalente a !(A && B).
 */
public class LogicalNand implements ASTNode {
    private ASTNode operand1;
    private ASTNode operand2;

    public LogicalNand(ASTNode operand1, ASTNode operand2) {
        this.operand1 = operand1;
        this.operand2 = operand2;
    }

    @Override
    public Object execute(Map<String, Object> symbolTable) {
        Object val1 = operand1.execute(symbolTable);
        Object val2 = operand2.execute(symbolTable);

        if (!(val1 instanceof Boolean) || !(val2 instanceof Boolean)) {
            throw new RuntimeException("NAND expects two boolean operands");
        }

        boolean b1 = (Boolean) val1;
        boolean b2 = (Boolean) val2;

        // La fórmula de NAND es !(b1 && b2)
        return !(b1 && b2);
    }
}