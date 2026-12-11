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

public class TestaFiguras {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(3.0);
        Esfera esfera = new Esfera(5.0);

        double area = circulo.calcularArea();
        double volume = esfera.calcularVolume();

        System.out.printf("Área do círculo: %.2f%n", area);
        System.out.printf("Volume da esfera: %.2f%n", volume);
    }
}
