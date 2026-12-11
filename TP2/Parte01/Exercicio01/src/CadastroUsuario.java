import java.util.Scanner;

public class CadastroUsuario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome completo: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nome da mãe: ");
        String mae = scanner.nextLine();
        System.out.print("Nome do pai: ");
        String pai = scanner.nextLine();

        System.out.println("\n--- Cadastro ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Mãe: " + mae);
        System.out.println("Pai: " + pai);

        int tamanhoNome = nome.replaceAll("\\s+", "").length();
        int tamanhoMae = mae.replaceAll("\\s+", "").length();
        int tamanhoPai = pai.replaceAll("\\s+", "").length();

        System.out.println("Nome do usuário tem mais letras que o da mãe: " + (tamanhoNome > tamanhoMae ? "Sim" : "Não"));
        System.out.println("Nome do usuário tem mais letras que o do pai: " + (tamanhoNome > tamanhoPai ? "Sim" : "Não"));

        int maior = Math.max(tamanhoNome, Math.max(tamanhoMae, tamanhoPai));
        System.out.println("Nome(s) mais longo(s):");
        if (tamanhoNome == maior) System.out.println(nome);
        if (tamanhoMae == maior) System.out.println(mae);
        if (tamanhoPai == maior) System.out.println(pai);

        scanner.close();
    }
}
