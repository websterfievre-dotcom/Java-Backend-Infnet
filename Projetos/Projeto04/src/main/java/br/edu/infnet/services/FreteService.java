package br.edu.infnet.services;

public class FreteService {
    public int calcularFrete(String cep) {
        if(cep != null && cep.startsWith("01")) return 20;
        if(cep != null && cep.startsWith("20")) return 35;
        return 50;
    }
}
