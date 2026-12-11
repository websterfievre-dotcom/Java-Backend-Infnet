package tp5;

// TP5 — Sistema de reembolso e dublês de teste.
public class CalculadoraReembolso {
    private static final double TETO = 150.0;
    public double calcular(double valor, double percentual) {
        if (!Double.isFinite(valor) || !Double.isFinite(percentual)
                || valor < 0 || percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("Valor ou cobertura inválida");
        }
        return Math.min(TETO, valor * percentual / 100.0);
    }
    public double calcular(double valor, double percentual, Paciente paciente) {
        return calcular(valor, percentual);
    }
    public double calcular(Consulta consulta, PlanoSaude plano) {
        return calcular(consulta.valor(), plano.percentualCobertura(), consulta.paciente());
    }
    public double reembolsar(Consulta consulta, PlanoSaude plano,
            AutorizadorReembolso autorizador, HistoricoConsultas historico, Auditoria auditoria) {
        if (!autorizador.autorizar(consulta)) {
            throw new IllegalStateException("Reembolso não autorizado");
        }
        double resultado = calcular(consulta, plano);
        historico.salvar(consulta);
        auditoria.registrarConsulta(consulta);
        return resultado;
    }
}
