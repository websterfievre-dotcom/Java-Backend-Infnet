package br.edu.infnet.controller;

import br.edu.infnet.domain.Mensalista;
import br.edu.infnet.service.MensalistaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.Javalin;
import java.util.Map;

public class MensalistaController {
    private final MensalistaService service;
    private final ObjectMapper mapper = new ObjectMapper();
    public MensalistaController(MensalistaService service) { this.service = service; }

    public void registrar(Javalin app) {
        app.get("/mensalistas", ctx -> ctx.json(service.listar()));
        app.get("/mensalistas/{matricula}", ctx -> {
            try {
                long matricula = Long.parseLong(ctx.pathParam("matricula"));
                if (matricula <= 0) throw new NumberFormatException();
                service.buscar(matricula).ifPresentOrElse(
                    mensalista -> ctx.json(mensalista),
                    () -> { ctx.status(404).json(Map.of("erro", "Mensalista não encontrado.")); }
                );
            } catch (NumberFormatException e) {
                ctx.status(400).json(Map.of("erro", "Matrícula inválida."));
            }
        });
        app.post("/mensalistas", ctx -> {
            try {
                Mensalista entrada = mapper.readValue(ctx.body(), Mensalista.class);
                Mensalista criado = service.criar(entrada);
                ctx.status(201).header("Location", "/mensalistas/" + criado.getMatricula()).json(criado);
            } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
                ctx.status(400).json(Map.of("erro", "JSON inválido."));
            } catch (IllegalArgumentException e) {
                ctx.status(400).json(Map.of("erro", e.getMessage()));
            } catch (IllegalStateException e) {
                ctx.status(409).json(Map.of("erro", e.getMessage()));
            }
        });
    }
}