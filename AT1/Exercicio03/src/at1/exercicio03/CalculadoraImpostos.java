/* AT1 — Exercício 3
 * Enunciado: Solicite nome e salário mensal; calcule salário anual, imposto e líquido conforme alíquotas 0%, 7,5%, 15% e 27,5%.
 */
package at1.exercicio03;

import java.util.Scanner;
public class CalculadoraImpostos {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Salário mensal: ");
            double anual = sc.nextDouble() * 12;
            double aliquota = anual <= 22847.76 ? 0 : anual <= 33919.80 ? 0.075 : anual <= 45012.60 ? 0.15 : 0.275;
            double imposto = anual * aliquota;
            System.out.printf("%s%nSalário anual: R$ %.2f%nImposto: R$ %.2f%nSalário líquido anual: R$ %.2f%n", nome, anual, imposto, anual - imposto);
        }
    }
}
