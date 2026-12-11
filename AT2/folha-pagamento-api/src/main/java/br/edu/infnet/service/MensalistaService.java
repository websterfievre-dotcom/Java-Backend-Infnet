package br.edu.infnet.service;

import br.edu.infnet.domain.Mensalista;
import br.edu.infnet.repository.MensalistaRepository;
import java.util.*;

public class MensalistaService {
    private final MensalistaRepository repository;
    public MensalistaService(MensalistaRepository repository) { this.repository = repository; }
    public List<Mensalista> listar() { return repository.listarTodos(); }
    public Optional<Mensalista> buscar(long matricula) { return repository.buscarPorMatricula(matricula); }

    public Mensalista criar(Mensalista mensalista) {
        if (mensalista == null) throw new IllegalArgumentException("JSON do mensalista é obrigatório.");
        if (mensalista.getMatricula() <= 0) throw new IllegalArgumentException("A matrícula deve ser positiva.");
        if (mensalista.getNome() == null || mensalista.getNome().isBlank()) throw new IllegalArgumentException("O nome é obrigatório.");
        if (mensalista.getCargo() == null || mensalista.getCargo().isBlank()) throw new IllegalArgumentException("O cargo é obrigatório.");
        if (!Double.isFinite(mensalista.getSalario()) || mensalista.getSalario() <= 0) throw new IllegalArgumentException("O salário deve ser positivo.");
        if (mensalista.getTipo() != null && !mensalista.getTipo().equalsIgnoreCase("mensalista")) throw new IllegalArgumentException("O tipo deve ser mensalista.");
        mensalista.setTipo("mensalista");
        mensalista.setNome(mensalista.getNome().trim());
        mensalista.setCargo(mensalista.getCargo().trim());
        if (!repository.salvarSeAusente(mensalista)) throw new IllegalStateException("Matrícula já cadastrada.");
        return mensalista;
    }
}