/*
 * TP3 — Exercício 7: Modelando uma Conta Bancária
 *
 * Enunciado:
 * Imagine que você é responsável por criar um sistema simples de
 * gerenciamento de contas bancárias. Esse sistema deverá cadastrar
 * informações básicas sobre a conta, bem como realizar operações
 * essenciais, como saque e depósito.
 *
 * 1. Criar a classe Conta, respeitando as convenções Java.
 * A classe deve conter os seguintes atributos:
 * - titular (String): nome do dono da conta.
 * - numero (int): identifica a conta.
 * - agencia (String): identifica a agência bancária.
 * - saldo (double): valor atualmente disponível na conta.
 * - dataAbertura (String): registra quando a conta foi aberta.
 */
package tp3.exercicio07;

public class Conta {
    private String titular;
    private int numero;
    private String agencia;
    private double saldo;
    private String dataAbertura;
}
