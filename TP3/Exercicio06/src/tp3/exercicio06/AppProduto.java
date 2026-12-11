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

public class AppProduto {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Arroz", 25.00, 100);
        Produto produto2 = new Produto("Feijão", 12.50, 80);
        Produto produto3 = new Produto("Leite", 5.75, 200);

        produto1.exibirInformacoes();
        produto2.exibirInformacoes();
        produto3.exibirInformacoes();
    }
}
