package br.edu.infnet.repository;

import br.edu.infnet.domain.Mensalista;
import java.util.*;
import java.util.concurrent.*;

public class MensalistaRepository {
    private final ConcurrentMap<Long, Mensalista> dados = new ConcurrentHashMap<>();

    public boolean salvarSeAusente(Mensalista mensalista) {
        return dados.putIfAbsent(mensalista.getMatricula(), mensalista) == null;
    }
    public Optional<Mensalista> buscarPorMatricula(long matricula) {
        return Optional.ofNullable(dados.get(matricula));
    }
    public List<Mensalista> listarTodos() {
        List<Mensalista> lista = new ArrayList<>(dados.values());
        lista.sort(Comparator.comparingLong(Mensalista::getMatricula));
        return lista;
    }
}