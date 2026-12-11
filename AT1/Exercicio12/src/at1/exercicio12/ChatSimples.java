/* AT1 — Exercício 12
 * Enunciado: Solicite nomes de dois usuários; alterne cinco mensagens de cada, armazene em String[10], exiba histórico e despedida.
 */
package at1.exercicio12;

import java.util.Scanner;
public class ChatSimples {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String[] usuarios = new String[2];
            System.out.print("Digite o nome do primeiro usuário: ");
            usuarios[0] = sc.nextLine();
            System.out.print("Digite o nome do segundo usuário: ");
            usuarios[1] = sc.nextLine();
            String[] mensagens = new String[10];
            for (int i = 0; i < mensagens.length; i++) {
                String usuario = usuarios[i % 2];
                System.out.print(usuario + ", digite sua mensagem: ");
                mensagens[i] = usuario + ": " + sc.nextLine();
            }
            System.out.println("===== Histórico de Mensagens =====");
            for (String mensagem : mensagens) System.out.println(mensagem);
            System.out.println("Obrigado por utilizarem o sistema! Boa sorte para vocês! 🚀");
        }
    }
}
