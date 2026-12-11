package br.edu.infnet.services;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PedidoServiceMockTest {

    private FreteService freteMock;
    private LogService logMock;
    private PedidoService pedidoService;

    @BeforeEach
    void setUp() {
        freteMock = mock(FreteService.class);
        logMock = mock(LogService.class);
        pedidoService = new PedidoService(freteMock, logMock);
        when(freteMock.calcularFrete("99999999")).thenReturn(50);
    }

    @AfterEach
    void tearDown() {
        pedidoService = null;
    }

    @Test
    void calcularValorTotal() {
        //when(freteMock.calcularFrete("99999999")).thenReturn(50);
        //------------------------------------------------------------------
        for(int i = 1; i <= 3; i++) {
            int total = pedidoService.calcularValorTotal(100, "99999999");
            assertEquals(150, total);
        }
        //------------------------------------------------------------------
        verify(freteMock, times(3)).calcularFrete("99999999");
        //verify(logMock).log(anyString());
    }

    @Test
    void validarValorProduto() {
        //when(freteMock.calcularFrete("99999999")).thenReturn(50);
        //------------------------------------------------------------------
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            int total = pedidoService.calcularValorTotal(-200, "99999999");
        });
        assertEquals("Valor do produto invalido", exception.getMessage());
        //-------------------------------------------------------------------------
        verify(freteMock, never()).calcularFrete("99999999");
        verify(logMock, never()).log(anyString());
    }

    @Test
    void validarCep() {
        //when(freteMock.calcularFrete("99999aaa")).thenReturn(50);
        //------------------------------------------------------------------
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            int total = pedidoService.calcularValorTotal(200, "99999aaa");
        });
        assertEquals("Cep invalido", exception.getMessage());
        //-------------------------------------------------------------------------
        verify(freteMock, never()).calcularFrete(anyString());
        verify(logMock, never()).log(anyString());
    }
}
