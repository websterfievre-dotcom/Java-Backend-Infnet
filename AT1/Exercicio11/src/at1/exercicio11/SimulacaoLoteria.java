/* AT1 — Exercício 11
 * Enunciado: Gere seis números aleatórios de 1 a 60; solicite seis números e informe acertos, sem repetição.
 */
package at1.exercicio11;

import java.util.*;
public class SimulacaoLoteria {
    public static void main(String[] args) {
        Random random = new Random();
        Set<Integer> sorteados = new TreeSet<>();
        while (sorteados.size() < 6) sorteados.add(random.nextInt(60) + 1);
        Set<Integer> palpites = new TreeSet<>();
        try (Scanner sc = new Scanner(System.in)) {
            while (palpites.size() < 6) {
                System.out.print("Digite um número de 1 a 60: ");
                if (!sc.hasNextInt()) { sc.next(); System.out.println("Número inválido."); continue; }
                int numero = sc.nextInt();
                if (numero < 1 || numero > 60 || !palpites.add(numero)) System.out.println("Número inválido ou repetido.");
            }
        }
        Set<Integer> acertos = new TreeSet<>(palpites);
        acertos.retainAll(sorteados);
        System.out.println("Sorteados: " + sorteados);
        System.out.println("Palpites: " + palpites);
        System.out.println("Acertos: " + acertos.size());
    }
}
