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

public class AppProduto {
    public static void main(String[] args) {
        Produto produto = new Produto("Arroz", 25.00, 100);

        System.out.println("Informações iniciais:");
        produto.exibirInformacoes();

        produto.alterarPreco(30.00);
        produto.alterarQuantidade(80);

        System.out.println("\nInformações atualizadas:");
        produto.exibirInformacoes();
    }
}
