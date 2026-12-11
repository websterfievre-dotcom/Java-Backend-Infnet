/*
 * TP3 — Exercício 12: Testando as Classes de Figuras
 *
 * Enunciado:
 * Crie uma classe TestaFiguras com método main para:
 * 1. Instanciar Circulo e Esfera.
 * 2. Atribuir raios 3.0 e 5.0, respectivamente.
 * 3. Chamar calcularArea() e calcularVolume().
 * 4. Exibir os resultados no console.
 * Utilize classes independentes, sem herança, e convenções Java.
 */
package tp3.exercicio12;

public class Esfera {
    private double raio;

    public Esfera(double raio) {
        this.raio = raio;
    }

    public double calcularVolume() {
        return (4.0 / 3.0) * Math.PI * (raio * raio * raio);
    }
}
