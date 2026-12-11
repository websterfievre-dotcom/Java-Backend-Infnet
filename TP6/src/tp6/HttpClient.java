package tp6;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class HttpClient {
    public static final String ENTITIES = "https://apichallenges.eviltester.com/sim/entities";
    public static final String SIMPLE = "https://apichallenges.eviltester.com/simpleapi";

    public record Resposta(int status, String corpo, String allow) {
        public boolean sucesso() { return status >= 200 && status < 300; }
    }

    public static Resposta enviar(String metodo, String url, String json) throws IOException {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(url).toURL().openConnection();
        try {
            conexao.setRequestMethod(metodo);
            conexao.setConnectTimeout(10000);
            conexao.setReadTimeout(15000);
            conexao.setRequestProperty("Accept", "application/json");
            if (json != null) {
                conexao.setDoOutput(true);
                conexao.setRequestProperty("Content-Type", "application/json");
                try (DataOutputStream out = new DataOutputStream(conexao.getOutputStream())) {
                    out.write(json.getBytes(StandardCharsets.UTF_8));
                }
            }
            int status = conexao.getResponseCode();
            InputStream fluxo = status >= 400 ? conexao.getErrorStream() : conexao.getInputStream();
            StringBuilder corpo = new StringBuilder();
            if (fluxo != null) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(fluxo, StandardCharsets.UTF_8))) {
                    String linha;
                    while ((linha = reader.readLine()) != null) corpo.append(linha).append("\n");
                }
            }
            String allow = conexao.getHeaderField("Allow");
            System.out.println(metodo + " " + url);
            System.out.println("Status HTTP: " + status);
            System.out.println("Resposta: " + corpo);
            return new Resposta(status, corpo.toString(), allow);
        } finally {
            conexao.disconnect();
        }
    }
}
