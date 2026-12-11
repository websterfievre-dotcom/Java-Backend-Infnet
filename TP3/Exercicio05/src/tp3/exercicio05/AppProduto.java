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

public class AppProduto {
    public static void main(String[] args) {
        Produto produto = new Produto("Arroz", 5.00, 100);

        // Atualizando os atributos
        produto.setNome("Arroz Integral");
        produto.setPreco(3.75);
        produto.setQuantidadeEmEstoque(80);

        // Consultando os atributos
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Preço: " + produto.getPreco());
        System.out.println("Estoque: " + produto.getQuantidadeEmEstoque());
    }
}
