package br.edu.infnet.console;

import br.edu.infnet.domain.CartaoCredito;

public class Main2 {
    public static void main(String[] args) {
        CartaoCredito cc1 = new CartaoCredito("1234", "jabuti");
        cc1.processarPagamento(245.67);

        CartaoCredito cc2 = new CartaoCredito("5678", "capitu");
        cc2.processarPagamento(123.45);
    }
}
