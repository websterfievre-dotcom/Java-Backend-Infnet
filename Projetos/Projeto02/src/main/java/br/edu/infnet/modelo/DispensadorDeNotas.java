package br.edu.infnet.modelo;

public class DispensadorDeNotas {
    private int qtdNotas100;
    private int qtdNotas50;
    private int qtdNotas20;

    public DispensadorDeNotas(int q100, int q50, int q20) {
        this.qtdNotas100 = q100;
        this.qtdNotas50 = q50;
        this.qtdNotas20 = q20;
    }

    public String dispensar(double valor) {
        String mensagem = "";
        if(valor % 10 != 0) {
            mensagem = "ERRO: Notas disponíveis apenas de R$100,00 R$50,00 e R$20,00";
            return mensagem;
        }
        int valorRestante = (int) valor;
        int n100 = Math.min(valorRestante / 100, this.qtdNotas100);
        valorRestante -= n100 * 100;

        int n50 = Math.min(valorRestante / 50, this.qtdNotas50);
        valorRestante -= n50 * 50;

        int n20 = Math.min(valorRestante / 20, this.qtdNotas20);
        valorRestante -= n20 * 20;

        if(valorRestante != 0) {
            mensagem = "ERRO: Cédulas insuficientes";
            return mensagem;
        }

        this.qtdNotas100 -= n100;
        this.qtdNotas50 -= n50;
        this.qtdNotas20 -= n20;

        mensagem = "Cédulas entregues: R$100,00 = " + n100 + " R$50,00 = " + n50 + " R$20,00 = " + n20;

        return mensagem;
    }
}
