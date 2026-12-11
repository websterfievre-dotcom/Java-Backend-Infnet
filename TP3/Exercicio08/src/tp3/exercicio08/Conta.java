/*
 * TP3 — Exercício 8: Criando Métodos
 *
 * Enunciado:
 * Continuando o sistema de gerenciamento de contas bancárias,
 * defina os seguintes métodos na classe Conta:
 * - saca(double valor): recebe um valor e o retira do saldo.
 * - deposita(double valor): recebe um valor e o adiciona ao saldo.
 * - calculaRendimento(): não recebe parâmetros e retorna o saldo
 *   multiplicado por 0.1, representando um rendimento mensal de 10%.
 */
package tp3.exercicio08;

public class Conta {
    private String titular;
    private int numero;
    private String agencia;
    private double saldo;
    private String dataAbertura;

    public void saca(double valor) {
        this.saldo -= valor;
    }

    public void deposita(double valor) {
        this.saldo += valor;
    }

    public double calculaRendimento() {
        return this.saldo * 0.1;
    }
}
