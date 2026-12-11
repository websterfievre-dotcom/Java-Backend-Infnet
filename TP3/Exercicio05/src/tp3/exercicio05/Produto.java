/*
 * TP3 — Exercício 5: Criando Métodos de Propriedade (Getters e Setters)
 *
 * Enunciado:
 * No contexto de gerenciamento de produtos de um supermercado,
 * crie métodos de leitura e atualização dos atributos.
 * 1. Getters: getNome(), getPreco(), getQuantidadeEmEstoque().
 * 2. Setters: setNome(String novoNome), setPreco(double novoPreco),
 *    setQuantidadeEmEstoque(int novaQuantidade).
 * 3. Demonstre os métodos em um main, por exemplo, setPreco(3.75)
 *    seguido de getPreco() para confirmar a atualização.
 * Explique a utilidade dos getters e setters mesmo sem modificadores
 * de acesso. Priorize clareza e organização.
 */
package tp3.exercicio05;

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
