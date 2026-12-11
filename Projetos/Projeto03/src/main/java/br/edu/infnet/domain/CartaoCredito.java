package br.edu.infnet.domain;

public class CartaoCredito implements Pagavel, Autenticavel {

    private String numero;
    private String senha;

    public CartaoCredito(String numero, String senha) {
        this.numero = numero;
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String senha) {
        return this.senha.equals(senha);
    }

    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Processando o pagamento de " + this.numero);
        emitirComprovante(valor);
        return true;
    }
}
