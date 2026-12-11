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
