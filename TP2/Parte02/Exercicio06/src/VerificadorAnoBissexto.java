/*
 * TP2 — Exercício 6: Verificador de Ano Bissexto
 *
 * Enunciado:
 * Peça um ano ao usuário e verifique se ele é bissexto.
 * Utilize estruturas condicionais e exiba uma mensagem indicando se o ano é ou não bissexto.
 */

import java.util.Scanner;

public class VerificadorAnoBissexto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o ano: ");
        int ano = scanner.nextInt();
        if (ano % 400 == 0 || (ano % 4 == 0 && ano % 100 != 0)) {
            System.out.println("Ano bissexto.");
        } else {
            System.out.println("Ano não bissexto.");
        }
        scanner.close();
    }
}
