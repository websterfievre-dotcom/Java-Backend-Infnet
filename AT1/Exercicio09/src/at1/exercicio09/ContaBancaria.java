/* AT1 — Exercício 9
 * Enunciado: Crie conta com titular e saldo privado; depositar, sacar somente com saldo suficiente e exibirSaldo; teste no main.
 */
package at1.exercicio09;

public class ContaBancaria {
    private String titular;
    private double saldo;
    public ContaBancaria(String titular) { this.titular = titular; }
    public void depositar(double valor) {
        if (Double.isFinite(valor) && valor > 0) saldo += valor;
        else System.out.println("Depósito inválido.");
    }
    public void sacar(double valor) {
        if (Double.isFinite(valor) && valor > 0 && valor <= saldo) saldo -= valor;
        else System.out.println("Saque inválido ou saldo insuficiente.");
    }
    public void exibirSaldo() { System.out.printf("%s: R$ %.2f%n", titular, saldo); }
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Webster");
        conta.depositar(1000);
        conta.sacar(200);
        conta.sacar(1000);
        conta.exibirSaldo();
    }
}
