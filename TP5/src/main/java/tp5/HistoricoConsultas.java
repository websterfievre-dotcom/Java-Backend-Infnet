package tp5;

// TP5 — Sistema de reembolso e dublês de teste.
public interface HistoricoConsultas {
    void salvar(Consulta consulta);
    java.util.List<Consulta> listar();
}
