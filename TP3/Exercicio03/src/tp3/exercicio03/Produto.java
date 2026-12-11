/*
 * TP3 — Exercício 3: Métodos Básicos da Classe Produto
 * Enunciado:
 * Aprimore a classe Produto no contexto de um supermercado.
 * 1. Crie alterarPreco(double novoPreco) para atualizar o preço.
 * 2. Crie alterarQuantidade(int novaQuantidade) para atualizar o estoque.
 * 3. Crie exibirInformacoes para mostrar nome, preço e quantidade atuais.
 * Utilize adequadamente os atributos já criados.
 */

package tp3.exercicio03;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public void alterarPreco(double novoPreco) {
        this.preco = novoPreco;
    }

    public void alterarQuantidade(int novaQuantidade) {
        this.quantidadeEmEstoque = novaQuantidade;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade: " + quantidadeEmEstoque);
    }
}
