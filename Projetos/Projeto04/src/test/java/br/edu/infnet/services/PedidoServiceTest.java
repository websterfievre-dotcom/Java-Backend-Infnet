package br.edu.infnet.services;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    private PedidoService pedidoService;

    static class FreteServiceStub extends FreteService {
        @Override
        public int calcularFrete(String cep) {
            return 50;
        }
    }

    static class LogServiceDummy extends LogService {
        @Override
        public void log(String mensagem) {
            //não faz nada
        }
    }

    @BeforeEach
    void setUp() {
        FreteService freteService = new FreteServiceStub();
        LogService logService = new LogServiceDummy();
        pedidoService = new PedidoService(freteService, logService);
    }

    @AfterEach
    void tearDown() {
        pedidoService = null;
    }

    @Test
    void calcularValorTotal() {
        int total = pedidoService.calcularValorTotal(100, "99999999");
        assertEquals(150, total);
    }

    @Test
    void validarValorProduto() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            int total = pedidoService.calcularValorTotal(-200, "99999999");
        });
        assertEquals("Valor do produto invalido", exception.getMessage());

    }

    @Test
    void validarCep() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            int total = pedidoService.calcularValorTotal(200, "99999aaa");
        });
        assertEquals("Cep invalido", exception.getMessage());

    }
}
