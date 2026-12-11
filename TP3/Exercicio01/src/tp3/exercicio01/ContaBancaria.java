package tp3.exercicio01;

public class ContaBancaria {
    String titular;
    double saldo;

    public void depositar(double valor) {
        saldo += valor;
    }

    public void exibirInformacoes() {
        System.out.println("Titular: " + titular);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }
}
