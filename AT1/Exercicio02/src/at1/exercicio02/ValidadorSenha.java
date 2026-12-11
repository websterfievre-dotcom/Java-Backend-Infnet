/*
 * AT1 — Exercício 2: Validação de Senha Segura
 *
 * Contexto: validar senhas fortes antes do cadastro de novos usuários.
 * Enunciado: solicite nome e senha. A senha deve ter no mínimo
 * 8 caracteres, uma letra maiúscula, um número e um caractere
 * especial (@, #, $, etc.). Informe cada erro específico e solicite
 * nova tentativa até que a senha seja válida.
 */
package at1.exercicio02;

import java.util.Scanner;

public class ValidadorSenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        boolean senhaValida;

        do {
            System.out.print("Digite sua senha: ");
            String senha = scanner.nextLine();
            boolean temMaiuscula = false;
            boolean temNumero = false;
            boolean temEspecial = false;

            for (int i = 0; i < senha.length(); i++) {
                char caractere = senha.charAt(i);
                if (Character.isUpperCase(caractere)) {
                    temMaiuscula = true;
                }
                if (Character.isDigit(caractere)) {
                    temNumero = true;
                }
                if (!Character.isLetterOrDigit(caractere)
                        && !Character.isWhitespace(caractere)) {
                    temEspecial = true;
                }
            }

            senhaValida = true;
            if (senha.length() < 8) {
                System.out.println("Erro: mínimo de 8 caracteres.");
                senhaValida = false;
            }
            if (!temMaiuscula) {
                System.out.println("Erro: falta uma letra maiúscula.");
                senhaValida = false;
            }
            if (!temNumero) {
                System.out.println("Erro: falta um número.");
                senhaValida = false;
            }
            if (!temEspecial) {
                System.out.println("Erro: falta um caractere especial.");
                senhaValida = false;
            }
        } while (!senhaValida);

        System.out.println("Cadastro realizado com sucesso, " + nome + "!");
        scanner.close();
    }
}
