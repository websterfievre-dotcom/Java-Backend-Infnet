package br.edu.infnet.domain;

public interface Pagavel {
    boolean processarPagamento(double valor);

    default void emitirComprovante(double valor) {
        System.out.println("--------------------------");
        System.out.println(" Comprovante de Pagamento ");
        System.out.println("--------------------------");
        System.out.println("Valor: " + valor);
    }
}
