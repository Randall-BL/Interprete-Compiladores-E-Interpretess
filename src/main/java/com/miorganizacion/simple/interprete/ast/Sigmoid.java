package com.miorganizacion.simple.interprete.ast;

import java.util.Map;

/**
 * Calcula la función sigmoide de un valor.
 * S(x) = 1 / (1 + e^-x)
 */
public class Sigmoid implements ASTNode {
    private ASTNode parameter;

    public Sigmoid(ASTNode parameter) {
        this.parameter = parameter;
    }

    @Override
    public Object execute(Map<String, Object> symbolTable) {
        // Obtenemos el valor como double, funciona para enteros y decimales.
        double value = ((Number) parameter.execute(symbolTable)).doubleValue();
        
        // Aplicamos la fórmula sigmoide usando la función exponencial de Java.
        return 1.0 / (1.0 + Math.exp(-value));
    }
}