import java.util.Scanner;

public class ConversorMoedas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taxas fixas ilustrativas: unidades de moeda estrangeira por real.
        final double DOLAR = 0.20;
        final double EURO = 0.18;
        final double LIBRA = 0.15;

        System.out.print("Valor em reais: ");
        double reais = scanner.nextDouble();

        System.out.println("1 - Dólar");
        System.out.println("2 - Euro");
        System.out.println("3 - Libra");
        System.out.print("Escolha a moeda: ");
        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                System.out.printf("Valor convertido: USD %.2f%n", reais * DOLAR);
                break;
            case 2:
                System.out.printf("Valor convertido: EUR %.2f%n", reais * EURO);
                break;
            case 3:
                System.out.printf("Valor convertido: GBP %.2f%n", reais * LIBRA);
                break;
            default:
                System.out.println("Moeda inválida.");
        }

        scanner.close();
    }
}
