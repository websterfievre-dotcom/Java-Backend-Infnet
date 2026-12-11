/*
 * TP2 — Exercício 9: Validador de Senha
 *
 * Enunciado:
 * Solicite ao usuário que cadastre uma senha e peça a senha novamente até que seja digitada corretamente.
 * Utilize um laço de repetição, compare as strings e exiba uma mensagem de sucesso.
 */

import java.util.Scanner;

public class ValidadorSenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cadastre uma senha: ");
        String senha = scanner.nextLine();
        String tentativa;
        do {
            System.out.print("Confirme a senha: ");
            tentativa = scanner.nextLine();
            if (!senha.equals(tentativa)) {
                System.out.println("Senha incorreta.");
            }
        } while (!senha.equals(tentativa));
        System.out.println("Senha correta!");
        scanner.close();
    }
}
