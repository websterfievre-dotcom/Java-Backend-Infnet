/*
 * TP3 — Exercício 6: Adicionando Construtores à Classe Produto
 *
 * Enunciado:
 * No contexto de gerenciamento de produtos de um supermercado:
 * 1. Crie um construtor que receba obrigatoriamente nome, preco e
 *    quantidadeEmEstoque e descreva como os valores são atribuídos.
 * 2. Instancie um Produto utilizando o construtor parametrizado e
 *    exiba suas informações para confirmar a inicialização.
 * 3. Explique por que o construtor facilita a criação de objetos
 *    em comparação com várias chamadas de setters.
 * Considerações: declaração correta, atribuição dos atributos,
 * demonstração de uso e clareza da explicação.
 */

package tp3.exercicio06;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    // Setters
    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public void setPreco(double novoPreco) {
        this.preco = novoPreco;
    }

    public void setQuantidadeEmEstoque(int novaQuantidade) {
        this.quantidadeEmEstoque = novaQuantidade;
    }

    // Métodos dos exercícios anteriores
    public void alterarPreco(double novoPreco) {
        setPreco(novoPreco);
    }

    public void alterarQuantidade(int novaQuantidade) {
        setQuantidadeEmEstoque(novaQuantidade);
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.printf("Preço: R$ %.2f%n", getPreco());
        System.out.println("Quantidade: " + getQuantidadeEmEstoque());
    }
}
