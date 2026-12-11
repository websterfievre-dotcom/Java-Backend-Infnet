/*
 * TP2 — Exercício 7: Calculadora de Imposto de Renda
 *
 * Enunciado:
 * Solicite o salário bruto anual e calcule o imposto de renda a pagar com base em alíquotas definidas no código. Utilize faixas de renda progressivas e estruturas condicionais.
 * Exiba o imposto a pagar e o salário líquido.
 */

import java.util.Scanner;

public class CalculadoraImpostoRenda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Salário bruto anual: ");
        double salario = scanner.nextDouble();
        // Faixas anuais ilustrativas, não correspondem à tabela oficial.
        double imposto = 0;
        if (salario > 60000) {
            imposto = 30000 * 0.10 + (salario - 60000) * 0.20;
        } else if (salario > 30000) {
            imposto = (salario - 30000) * 0.10;
        }
        System.out.printf("Imposto: R$ %.2f%nSalário líquido: R$ %.2f%n", imposto, salario - imposto);
        scanner.close();
    }
}
