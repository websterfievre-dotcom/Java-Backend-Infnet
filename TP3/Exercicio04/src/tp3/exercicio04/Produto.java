/*
 * TP3 — Exercício 4: Testando a Classe Produto
 *
 * Enunciado:
 * Dando sequência ao gerenciamento de produtos em um pequeno supermercado:
 * 1. Crie uma classe de teste (AppProduto ou Main) ou um método main.
 * 2. Instancie um Produto e atribua valores iniciais a nome, preco
 *    e quantidadeEmEstoque.
 * 3. Chame alterarPreco e alterarQuantidade para modificar os valores.
 * 4. Chame exibirInformacoes para confirmar as alterações.
 *
 * Considerações: criação correta do main, instanciação e inicialização,
 * uso correto dos métodos e organização legível do código.
 */
package tp3.exercicio04;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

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
