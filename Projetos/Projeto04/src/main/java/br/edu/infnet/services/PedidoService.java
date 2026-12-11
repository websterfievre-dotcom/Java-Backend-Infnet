package br.edu.infnet.services;

public class PedidoService {
    private LogService logService;
    private FreteService freteService;

    public PedidoService(FreteService freteService, LogService logService) {
        this.freteService = freteService;
        this.logService = logService;
    }

    public int calcularValorTotal(int valorProduto, String cep) {
        if(valorProduto <= 0) {
            throw new IllegalArgumentException("Valor do produto invalido");
        }
        if(cep == null || cep.length() != 8 || !cep.matches("[0-9]*")) {
            throw new IllegalArgumentException("Cep invalido");
        }
        int frete = freteService.calcularFrete(cep);
        logService.log("Calculando o frete para o cep: " + cep);
        return valorProduto + frete;
    }
}
