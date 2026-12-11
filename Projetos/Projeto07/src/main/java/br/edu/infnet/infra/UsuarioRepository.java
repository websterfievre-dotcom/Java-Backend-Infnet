package br.edu.infnet.infra;

import br.edu.infnet.domain.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioRepository {

    private ArrayList<Usuario> usuarios = new ArrayList<>();

    public UsuarioRepository() {
        usuarios.add(new Usuario(0, "Machado de Assis"));
        usuarios.add(new Usuario(1, "Rechel de Queiroz"));
        usuarios.add(new Usuario(2, "Rubem Fonseca"));
        usuarios.add(new Usuario(3, "Clarice Lispector"));
    }

    public List<Usuario> listarTodos() {
        return this.usuarios;
    }

    public Optional<Usuario> obterUsuarioPorId(int id) {
        return usuarios.stream().filter(item -> item.getId() == id).findAny();
    }

    public Usuario inserir(Usuario usuario) {
        usuario.setId(usuarios.size());
        usuarios.add(usuario);
        return usuario;
    }
}
