package br.edu.infnet.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpUtil {
    public static HttpURLConnection obterConexao(String path, String metodo) throws Exception {
        if(path == null || path.isBlank() || metodo == null || metodo.isBlank()) {
            return null;
        }
        URL url = new URL(path);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(10_000);//millissegundos
        connection.setRequestMethod(metodo);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);
        return connection;
    }

    public static String lerDadosConexao(HttpURLConnection connection) throws Exception {
        if(connection == null) {
            return null;
        }
        BufferedReader in = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
        );
        String line;
        StringBuilder texto = new StringBuilder();
        while((line = in.readLine()) != null) {
            texto.append(line).append("\n");
        }
        in.close();
        return texto.toString();
    }
}
