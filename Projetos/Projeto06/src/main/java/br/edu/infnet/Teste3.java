package br.edu.infnet;

import br.edu.infnet.domain.Endereco;
import br.edu.infnet.infra.CepBroker;

public class Teste3 {
    public static void main(String[] args) {
        try {
            CepBroker broker = new CepBroker();
            Endereco endereco = broker.obterEndereco("20010020");
            System.out.println(endereco);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
