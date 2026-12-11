package tp3.exercicio01;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Webster";
        conta.saldo = 1000.0;
        conta.depositar(500.0);
        conta.exibirInformacoes();
    }
}
