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

public class Conta {
    private String titular;
    private int numero;
    private String agencia;
    private double saldo;
    private String dataAbertura;

    public Conta(String titular, int numero, String agencia,
                 double saldo, String dataAbertura) {
        this.titular = titular;
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldo;
        this.dataAbertura = dataAbertura;
    }

    public void saca(double valor) {
        this.saldo -= valor;
    }

    public void deposita(double valor) {
        this.saldo += valor;
    }

    public double calculaRendimento() {
        return this.saldo * 0.1;
    }

    public double getSaldo() {
        return saldo;
    }

    public void exibirInformacoes() {
        System.out.println("Titular: " + titular);
        System.out.println("Número: " + numero);
        System.out.println("Agência: " + agencia);
        System.out.println("Saldo: " + saldo);
        System.out.println("Data de abertura: " + dataAbertura);
    }
}
