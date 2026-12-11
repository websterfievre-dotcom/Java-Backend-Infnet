import java.util.Scanner;

public class SequenciaNumerica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor inicial: ");
        long inicio = scanner.nextInt();
        System.out.print("Incremento: ");
        long incremento = scanner.nextInt();
        if (incremento <= 0) {
            System.out.println("O incremento deve ser positivo.");
        } else {
            for (long i = inicio; i <= 100; i += incremento) {
                if (i != inicio) System.out.print(", ");
                System.out.print(i);
            }
            System.out.println();
        }
        scanner.close();
    }
}
