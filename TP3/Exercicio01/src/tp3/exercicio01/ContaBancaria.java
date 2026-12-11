/*
 * TP3 — Exercício 1: Conceitos de Classe, Objeto, Campos e Métodos
 *
 * Enunciado:
 * Elabore uma explicação clara e objetiva dos conceitos de classe, objeto, campos (ou atributos) e métodos. Crie um exemplo simples em pseudocódigo ou Java contendo:
 * 1. Declaração de uma classe.
 * 2. Pelo menos dois campos diferentes.
 * 3. Pelo menos um método que utilize ou manipule os campos.
 * 4. Criação de um objeto a partir da classe declarada.
 * Relacione cada conceito com o exemplo criado.
 */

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
