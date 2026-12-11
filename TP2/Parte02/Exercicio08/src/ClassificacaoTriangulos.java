import java.util.Scanner;

public class ClassificacaoTriangulos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite os três lados: ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        if (!(a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a)) {
            System.out.println("Triângulo inválido.");
        } else if (a == b && b == c) {
            System.out.println("Equilátero");
        } else if (a == b || a == c || b == c) {
            System.out.println("Isósceles");
        } else {
            System.out.println("Escaleno");
        }
        scanner.close();
    }
}
