/*
 * TP3 — Exercício 9: Vamos testar nossa classe
 *
 * Enunciado:
 * Crie uma classe TestaConta com o método main.
 * Instancie uma Conta e atribua titular, numero, agencia, saldo
 * e dataAbertura. Chame saca, deposita e calculaRendimento.
 * Exiba o saldo antes e depois das operações e o rendimento.
 * Utilize as convenções Java e organize as classes em arquivos separados.
 */
package tp3.exercicio09;

public class TestaConta {
    public static void main(String[] args) {
        Conta conta = new Conta("Webster", 12345, "0001", 1000.00, "11/12/2026");

        conta.exibirInformacoes();
        System.out.println("\nSaldo inicial: " + conta.getSaldo());

        conta.saca(200.00);
        System.out.println("Saldo após saque: " + conta.getSaldo());

        conta.deposita(500.00);
        System.out.println("Saldo após depósito: " + conta.getSaldo());

        System.out.println("Rendimento: " + conta.calculaRendimento());
    }
}
