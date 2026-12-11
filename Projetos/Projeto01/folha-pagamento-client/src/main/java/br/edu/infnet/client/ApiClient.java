package br.edu.infnet.client;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class ApiClient {
    private final String baseUrl;
    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
    }

    public String cadastrarMensalista(long matricula, String nome, String cargo, double salario) throws IOException {
        String json = String.format(Locale.ROOT,
            "{\"matricula\":%d,\"nome\":\"%s\",\"cargo\":\"%s\",\"salario\":%.2f}",
            matricula, escapar(nome), escapar(cargo), salario);
        return requisitar("POST", "/mensalistas", json);
    }
    public String listarMensalistas() throws IOException { return requisitar("GET", "/mensalistas", null); }
    public String buscarMensalista(long matricula) throws IOException {
        return requisitar("GET", "/mensalistas/" + matricula, null);
    }
    public String consultarStatus() throws IOException { return requisitar("GET", "/status", null); }

    private String requisitar(String metodo, String caminho, String json) throws IOException {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(baseUrl + caminho).toURL().openConnection();
        try {
            conexao.setRequestMethod(metodo);
            conexao.setConnectTimeout(5000);
            conexao.setReadTimeout(5000);
            conexao.setRequestProperty("Accept", "application/json");
            if (json != null) {
                conexao.setDoOutput(true);
                conexao.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                try (var saida = conexao.getOutputStream()) {
                    saida.write(json.getBytes(StandardCharsets.UTF_8));
                }
            }
            int status = conexao.getResponseCode();
            var entrada = status >= 400 ? conexao.getErrorStream() : conexao.getInputStream();
            String corpo;
            if (entrada == null) corpo = "";
            else try (entrada) { corpo = new String(entrada.readAllBytes(), StandardCharsets.UTF_8); }
            System.out.println("HTTP " + status + " — " + metodo + " " + caminho);
            return corpo;
        } finally {
            conexao.disconnect();
        }
    }

    private static String escapar(String valor) {
        return valor.replace("\\", "\\\\").replace("\"", "\\\"")
                    .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }
}