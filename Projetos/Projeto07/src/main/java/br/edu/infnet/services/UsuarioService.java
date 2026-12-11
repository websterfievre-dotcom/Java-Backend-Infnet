package br.edu.infnet.services;

import br.edu.infnet.domain.Usuario;
import br.edu.infnet.infra.UsuarioRepository;

import java.util.List;
import java.util.Optional;

public class UsuarioService {

    private UsuarioRepository usuarioRepository = new UsuarioRepository();

    public Usuario cadastrarUsuario(Usuario usuario) {
        if(usuario != null && usuario.getId() != 0) {
            throw new IllegalArgumentException("IS Inválido");
        }
        if(usuario != null && usuario.getNome() != null && usuario.getNome().split(" ").length < 2) {
            throw new IllegalArgumentException("Nome Inválido");
        }
        return usuarioRepository.inserir(usuario);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.listarTodos();
    }

    public Optional<Usuario> obterUsuarioPorId(int id) {
        return usuarioRepository.obterUsuarioPorId(id);
    }
}
