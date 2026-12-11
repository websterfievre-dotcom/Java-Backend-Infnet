package br.edu.infnet;

import br.edu.infnet.app.ApiFactory;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.Javalin;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import static org.junit.jupiter.api.Assertions.*;

class ApiTest {
    private Javalin app;
    private String base;
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    @BeforeEach void iniciar() {
        app = ApiFactory.criar().start(0);
        base = "http://localhost:" + app.port();
    }
    @AfterEach void encerrar() { app.stop(); }

    private HttpResponse<String> get(String path) throws Exception {
        return client.send(HttpRequest.newBuilder(URI.create(base + path)).GET().build(),
                           HttpResponse.BodyHandlers.ofString());
    }
    private HttpResponse<String> post(String path, String json) throws Exception {
        return client.send(HttpRequest.newBuilder(URI.create(base + path))
              .header("Content-Type", "application/json; charset=UTF-8")
              .POST(HttpRequest.BodyPublishers.ofString(json)).build(),
              HttpResponse.BodyHandlers.ofString());
    }

    // Rubrica 2, item 1
    @Test void helloRetorna200ETextoCorreto() throws Exception {
        var response = get("/hello");
        assertEquals(200, response.statusCode());
        assertEquals("Hello, Javalin!", response.body());
    }
    // Rubrica 2, item 2
    @Test void postMensalistaRetorna201() throws Exception {
        var response = post("/mensalistas",
            "{\"matricula\":101,\"nome\":\"Ana\",\"cargo\":\"Analista\",\"salario\":4200}");
        assertEquals(201, response.statusCode());
        assertEquals(101L, mapper.readTree(response.body()).get("matricula").asLong());
    }
    // Rubrica 2, item 3
    @Test void getBuscaMensalistaRecemCriado() throws Exception {
        assertEquals(201, post("/mensalistas",
            "{\"matricula\":102,\"nome\":\"Bruno\",\"cargo\":\"Gerente\",\"salario\":6800}").statusCode());
        var response = get("/mensalistas/102");
        assertEquals(200, response.statusCode());
        assertEquals("Bruno", mapper.readTree(response.body()).get("nome").asText());
    }
    // Rubrica 2, item 4
    @Test void getListaMensalistasNaoVazia() throws Exception {
        assertEquals(201, post("/mensalistas",
            "{\"matricula\":103,\"nome\":\"Carla\",\"cargo\":\"Coordenadora\",\"salario\":5100}").statusCode());
        var response = get("/mensalistas");
        assertEquals(200, response.statusCode());
        JsonNode lista = mapper.readTree(response.body());
        assertTrue(lista.isArray());
        assertFalse(lista.isEmpty());
    }
    @Test void statusTemTimestampIso8601() throws Exception {
        var response = get("/status");
        assertEquals(200, response.statusCode());
        JsonNode body = mapper.readTree(response.body());
        assertEquals("ok", body.get("status").asText());
        assertDoesNotThrow(() -> OffsetDateTime.parse(body.get("timestamp").asText()));
    }
    @Test void echoDevolveMensagem() throws Exception {
        var response = post("/echo", "{\"mensagem\":\"Teste HTTP\"}");
        assertEquals(200, response.statusCode());
        assertEquals("Teste HTTP", mapper.readTree(response.body()).get("mensagem").asText());
    }
    @Test void saudacaoPersonalizada() throws Exception {
        var response = get("/saudacao/Webster");
        assertEquals(200, response.statusCode());
        assertEquals("Olá, Webster!", mapper.readTree(response.body()).get("mensagem").asText());
    }
    @Test void rejeitaSalarioNegativo() throws Exception {
        var response = post("/mensalistas",
            "{\"matricula\":104,\"nome\":\"Davi\",\"cargo\":\"Técnico\",\"salario\":-1}");
        assertEquals(400, response.statusCode());
    }
    @Test void rejeitaMatriculaDuplicada() throws Exception {
        String body = "{\"matricula\":105,\"nome\":\"Eva\",\"cargo\":\"RH\",\"salario\":3000}";
        assertEquals(201, post("/mensalistas", body).statusCode());
        assertEquals(409, post("/mensalistas", body).statusCode());
    }
    @Test void matriculaInexistenteRetorna404() throws Exception {
        assertEquals(404, get("/mensalistas/9999").statusCode());
    }
}