import java.util.Scanner;

public class ContagemPalavras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite uma frase: ");
        String frase = scanner.nextLine().trim();
        String[] palavras = frase.split("\\s+");
        int total = 0;
        for (String palavra : palavras) {
            if (!palavra.isEmpty()) {
                total++;
            }
        }
        System.out.println("Total de palavras: " + total);
        scanner.close();
    }
}
