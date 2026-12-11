/* AT1 — Exercício 4
 * Enunciado: Solicite nome, valor e parcelas entre 6 e 48. Calcule juros mensais fixos de 3%, total e parcela.
 */
package at1.exercicio04;

import java.util.Scanner;
public class SimuladorEmprestimo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Valor do empréstimo: ");
            double valor = sc.nextDouble();
            int parcelas;
            do {
                System.out.print("Parcelas (6 a 48): ");
                parcelas = sc.nextInt();
            } while (parcelas < 6 || parcelas > 48);
            double total = valor * (1 + 0.03 * parcelas);
            System.out.printf("%s%nTotal: R$ %.2f%nParcela: R$ %.2f%n", nome, total, total / parcelas);
        }
    }
}
