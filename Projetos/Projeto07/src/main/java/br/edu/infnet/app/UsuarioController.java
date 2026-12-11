package br.edu.infnet.app;

import br.edu.infnet.domain.Usuario;
import br.edu.infnet.infra.UsuarioRepository;
import br.edu.infnet.services.UsuarioService;
import io.javalin.Javalin;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class UsuarioController {

    private static UsuarioService usuarioService = new UsuarioService();

    public static void main(String[] args) {

        Javalin app = Javalin.create().start(7000);
        //-----------------------------------------------------------
        app.get("/usuarios", ctx -> {
            List<Usuario> usuarios = usuarioService.listarTodos();
            if(usuarios != null && !usuarios.isEmpty()) {
                ctx.status(200);
                ctx.json(usuarios);
            } else {
                ctx.status(404);
            }
        });
        //-----------------------------------------------------------
        app.get("/usuarios/{id}", ctx -> {
            int id = Integer.parseInt(Objects.requireNonNull(ctx.pathParam("id")));
            Optional<Usuario> usuario = usuarioService.obterUsuarioPorId(id);
            if(usuario.isPresent()) {
                ctx.status(200);
                ctx.json(usuario.get());
            } else {
                ctx.status(404);
            }
        });
        //-----------------------------------------------------------
        app.post("/usuarios", ctx -> {
            Usuario usuario = ctx.bodyAsClass(Usuario.class);
            try {
                usuario = usuarioService.cadastrarUsuario(usuario);
                ctx.json(usuario);
                ctx.status(201);//Created
            } catch (IllegalArgumentException e) {
                ctx.json(new Mensagem(400, "POST", e.getMessage()));
                ctx.status(400); //Bad Request
            }
        });
    }
}
