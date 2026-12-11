package br.edu.infnet.app;

import br.edu.infnet.controller.MensalistaController;
import br.edu.infnet.repository.MensalistaRepository;
import br.edu.infnet.service.MensalistaService;
import io.javalin.Javalin;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public final class ApiFactory {
    private ApiFactory() {}

    public static Javalin criar() {
        Javalin app = Javalin.create();
        ObjectMapper mapper = new ObjectMapper();
        app.get("/hello", ctx -> ctx.result("Hello, Javalin!"));
        app.get("/status", ctx -> ctx.json(Map.of(
            "status", "ok", "timestamp", OffsetDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME))));
        app.post("/echo", ctx -> {
            try {
                JsonNode json = mapper.readTree(ctx.body());
                if (json == null || !json.isObject() || !json.has("mensagem")) {
                    ctx.status(400).json(Map.of("erro", "O campo mensagem é obrigatório."));
                    return;
                }
                ctx.contentType("application/json").result(mapper.writeValueAsString(json));
            } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
                ctx.status(400).json(Map.of("erro", "JSON inválido."));
            }
        });
        app.get("/saudacao/{nome}", ctx -> ctx.json(Map.of(
            "mensagem", "Olá, " + ctx.pathParam("nome") + "!")));
        new MensalistaController(new MensalistaService(new MensalistaRepository())).registrar(app);
        return app;
    }
}