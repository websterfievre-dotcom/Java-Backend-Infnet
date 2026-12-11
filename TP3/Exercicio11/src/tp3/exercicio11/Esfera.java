/*
 * TP3 — Exercício 11: Criando Métodos de Cálculo
 *
 * Enunciado:
 * 1. Na classe Circulo, crie calcularArea() para retornar
 *    PI * (raio * raio).
 * 2. Na classe Esfera, crie calcularVolume() para retornar
 *    (4.0 / 3.0) * PI * (raio * raio * raio).
 * 3. Utilize Math.PI ou uma constante para representar PI.
 * Retorne os resultados em vez de apenas imprimir.
 * Utilize métodos simples, sem herança.
 */
package tp3.exercicio11;

public class Esfera {
    private double raio;

    public double calcularVolume() {
        return (4.0 / 3.0) * Math.PI * (raio * raio * raio);
    }
}
