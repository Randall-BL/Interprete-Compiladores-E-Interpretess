package com.miorganizacion.simple.interprete.ast;

import java.util.Map;

public class Multiplication implements ASTNode {
    private ASTNode operand1;
    private ASTNode operand2;

    public Multiplication(ASTNode operand1, ASTNode operand2) {
        this.operand1 = operand1;
        this.operand2 = operand2;
    }

    @Override
    public Object execute(Map<String, Object> symbolTable) {
        // Obtenemos ambos operandos como double para que funcione con enteros y decimales.
        double val1 = ((Number) operand1.execute(symbolTable)).doubleValue();
        double val2 = ((Number) operand2.execute(symbolTable)).doubleValue();
        return val1 * val2;
    }
}