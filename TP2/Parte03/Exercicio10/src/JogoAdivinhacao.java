/*
 * TP2 — Exercício 10: Jogo de Adivinhação
 *
 * Enunciado:
 * O usuário deve descobrir um número aleatório entre 1 e 100. Informe se o palpite é maior ou menor que o número sorteado até acertar.
 * Utilize um laço de repetição e a classe Random.
 */

import java.util.Scanner;
import java.util.Random;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Adivinhe o número entre 1 e 100.\n");
        int secreto = new Random().nextInt(100) + 1;
        int palpite;
        do {
            System.out.print("Seu palpite: ");
            palpite = scanner.nextInt();
            if (palpite < secreto) {
                System.out.println("Seu palpite é menor que o número secreto.");
            } else if (palpite > secreto) {
                System.out.println("Seu palpite é maior que o número secreto.");
            }
        } while (palpite != secreto);
        System.out.println("Parabéns! Você acertou.");
        scanner.close();
    }
}
