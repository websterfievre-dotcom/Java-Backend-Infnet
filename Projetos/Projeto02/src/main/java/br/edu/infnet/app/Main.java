package br.edu.infnet.app;

import br.edu.infnet.modelo.ContaCorrente;
import br.edu.infnet.modelo.DispensadorDeNotas;
import br.edu.infnet.ui.CaixaEletronico;

public class Main {
    public static void main(String[] args) {
        ContaCorrente conta = new ContaCorrente(123, "Machado de Assis", 1234.56);
        DispensadorDeNotas dispensadorDeNotas = new DispensadorDeNotas(10, 10, 10);
        CaixaEletronico caixa = new CaixaEletronico(conta, dispensadorDeNotas);
        caixa.iniciar();
    }
}
