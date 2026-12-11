import java.util.Scanner;

public class CalculadoraDescontos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double valor = scanner.nextDouble();
        double taxa = valor > 1000 ? 0.10 : valor >= 500 ? 0.05 : 0;
        double desconto = valor * taxa;
        System.out.printf("Valor original: R$ %.2f%nDesconto: R$ %.2f%nValor final: R$ %.2f%n", valor, desconto, valor - desconto);
        scanner.close();
    }
}
