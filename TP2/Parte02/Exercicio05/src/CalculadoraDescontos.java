/*
 * TP2 — Exercício 5: Calculadora de Descontos Progressivos
 *
 * Enunciado:
 * Solicite o valor de uma compra. Se maior que R$ 1000, aplique 10%; entre R$ 500 e R$ 1000, aplique 5%; abaixo de R$ 500, não há desconto.
 * Utilize estruturas condicionais e exiba o valor original, o desconto aplicado e o valor final.
 */

import java.util.Scanner;

public class CalculadoraDescontos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double valor = scanner.nextDouble();
        double taxa = valor > 1000 ? 0.10 : valor >= 500 ? 0.05 : 0;
        double desconto = valor * taxa;
        System.out.printf("Valor original: R$ %.2f%nDesconto: R$ %.2f%nValor final: R$ %.2f%n", valor, desconto, valor - desconto);
        scanner.close();
    }
}
