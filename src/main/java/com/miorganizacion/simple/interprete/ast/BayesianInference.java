package com.miorganizacion.simple.interprete.ast;

import java.util.Map;

/**
 * Implementa el Teorema de Bayes para calcular una probabilidad posterior.
 * P(A|B) = (P(B|A) * P(A)) / P(B)
 */
public class BayesianInference implements ASTNode {
    // P(A): La probabilidad inicial de la hipótesis.
    private ASTNode priorA;
    // P(B|A): La probabilidad de la evidencia B si la hipótesis A es cierta.
    private ASTNode likelihoodBGivenA;
    // P(B): La probabilidad total de la evidencia.
    private ASTNode evidenceB;

    public BayesianInference(ASTNode priorA, ASTNode likelihoodBGivenA, ASTNode evidenceB) {
        this.priorA = priorA;
        this.likelihoodBGivenA = likelihoodBGivenA;
        this.evidenceB = evidenceB;
    }

    @Override
    public Object execute(Map<String, Object> symbolTable) {
        // Ejecutar los nodos hijos para obtener los valores de las probabilidades.
        double pA = ((Number) priorA.execute(symbolTable)).doubleValue();
        double pBGivenA = ((Number) likelihoodBGivenA.execute(symbolTable)).doubleValue();
        double pB = ((Number) evidenceB.execute(symbolTable)).doubleValue();

        // Validar que las probabilidades estén en el rango [0, 1]
        if (pA < 0 || pA > 1 || pBGivenA < 0 || pBGivenA > 1 || pB < 0 || pB > 1) {
            throw new IllegalArgumentException("Las probabilidades deben estar entre 0 y 1.");
        }

        // La probabilidad de la evidencia no puede ser cero para evitar división por cero.
        if (pB == 0) {
            return 0.0; // O lanzar una excepción, dependiendo de la lógica deseada.
        }

        // Aplicar la fórmula del Teorema de Bayes
        double posteriorProbability = (pBGivenA * pA) / pB;

        return posteriorProbability;
    }
}