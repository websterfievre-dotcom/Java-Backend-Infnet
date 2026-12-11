package tp5;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CalculadoraReembolsoTest {
    private final CalculadoraReembolso calculadora = new CalculadoraReembolso();

    // Etapa 9: helper de consultas.
    private Consulta criarConsulta(double valor) {
        return new Consulta(new Paciente("Paciente fictício"), valor);
    }

    // Etapa 10: comparação com margem de erro.
    private void comparar(double esperado, double obtido) {
        assertEquals(esperado, obtido, 0.01);
    }

    // Etapas 1 e 3: cálculo básico isolado.
    @Test void deveCalcularReembolsoBasico() {
        comparar(140, calculadora.calcular(200, 70));
    }

    // Etapa 2: casos de borda.
    @Test void deveRetornarZeroParaConsultaGratuita() {
        comparar(0, calculadora.calcular(0, 100));
    }
    @Test void deveRetornarZeroParaCoberturaZero() {
        comparar(0, calculadora.calcular(100, 0));
    }
    @Test void deveReembolsarIntegralmenteAbaixoDoTeto() {
        comparar(100, calculadora.calcular(100, 100));
    }

    // Etapa 4: dummy.
    @Test void deveCalcularComPacienteDummy() {
        Consulta consulta = criarConsulta(200);
        comparar(140, calculadora.calcular(consulta.valor(), 70, consulta.paciente()));
    }

    // Etapa 5: fake.
    @Test void deveGuardarConsultaEmMemoria() {
        HistoricoFake historico = new HistoricoFake();
        Consulta consulta = criarConsulta(100);
        historico.salvar(consulta);
        assertEquals(List.of(consulta), historico.listar());
    }

    // Etapa 6: stubs.
    @Test void deveAplicarCoberturaDe50PorCento() {
        PlanoSaude plano = () -> 50;
        comparar(50, calculadora.calcular(criarConsulta(100), plano));
    }
    @Test void deveAplicarCoberturaDe80PorCento() {
        PlanoSaude plano = () -> 80;
        comparar(80, calculadora.calcular(criarConsulta(100), plano));
    }

    // Etapa 7: spy.
    @Test void deveRegistrarAuditoria() {
        AuditoriaSpy auditoria = new AuditoriaSpy();
        Consulta consulta = criarConsulta(100);
        calculadora.reembolsar(consulta, () -> 50, c -> true, new HistoricoFake(), auditoria);
        assertEquals(1, auditoria.chamadas);
        assertEquals(consulta, auditoria.ultimaConsulta);
    }

    // Etapa 8: mock.
    @Test void deveRejeitarConsultaNaoAutorizada() {
        Consulta consulta = criarConsulta(100);
        AutorizadorReembolso autorizador = mock(AutorizadorReembolso.class);
        when(autorizador.autorizar(consulta)).thenReturn(false);
        HistoricoFake historico = new HistoricoFake();
        AuditoriaSpy auditoria = new AuditoriaSpy();
        assertThrows(IllegalStateException.class, () ->
            calculadora.reembolsar(consulta, () -> 80, autorizador, historico, auditoria));
        verify(autorizador).autorizar(consulta);
        assertTrue(historico.listar().isEmpty());
        assertEquals(0, auditoria.chamadas);
    }

    // Etapa 11: teto.
    @Test void deveLimitarReembolsoA150() {
        comparar(150, calculadora.calcular(300, 80));
    }
    @Test void deveAceitarValorExatamenteNoTeto() {
        comparar(150, calculadora.calcular(150, 100));
    }
    @Test void devePreservarValorAbaixoDoTeto() {
        comparar(149.99, calculadora.calcular(149.99, 100));
    }

    // Etapa 12: integração de dublês.
    @Test void deveReembolsarConsultaAutorizadaComTodosOsDubles() {
        Consulta consulta = criarConsulta(300);
        PlanoSaude plano = () -> 80;
        AutorizadorReembolso autorizador = mock(AutorizadorReembolso.class);
        when(autorizador.autorizar(consulta)).thenReturn(true);
        HistoricoFake historico = new HistoricoFake();
        AuditoriaSpy auditoria = new AuditoriaSpy();
        comparar(150, calculadora.reembolsar(consulta, plano, autorizador, historico, auditoria));
        verify(autorizador).autorizar(consulta);
        assertEquals(List.of(consulta), historico.listar());
        assertEquals(1, auditoria.chamadas);
        assertEquals(consulta, auditoria.ultimaConsulta);
    }

    private static class HistoricoFake implements HistoricoConsultas {
        private final List<Consulta> consultas = new ArrayList<>();
        public void salvar(Consulta consulta) { consultas.add(consulta); }
        public List<Consulta> listar() { return List.copyOf(consultas); }
    }

    private static class AuditoriaSpy implements Auditoria {
        private int chamadas;
        private Consulta ultimaConsulta;
        public void registrarConsulta(Consulta consulta) {
            chamadas++;
            ultimaConsulta = consulta;
        }
    }
}
