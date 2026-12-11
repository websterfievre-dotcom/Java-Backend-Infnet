package br.edu.infnet.infra;

import br.edu.infnet.domain.Endereco;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CepBroker {

    public Endereco obterEndereco(String cep) throws Exception {
        Endereco retorno = null;
        if(cep != null && cep.length() == 8 && cep.matches("[0-9]*")) {
            try {
                String path = "https://viacep.com.br/ws/" + cep + "/json/";
                HttpURLConnection connection = obterConexao(path);
                String json = lerDados(connection);
                retorno = jsonToEndereco(json);
            } catch (Exception e) {
                throw new Exception("Serviço Indisponível");
            }
        } else {
            throw new IllegalArgumentException("CEP Inválido");
        }
        return retorno;
    }

    private HttpURLConnection obterConexao(String path) throws IOException {
        URL url = new URL(path);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(10_000);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);
        connection.setRequestMethod("GET");
        return connection;
    }

    private String lerDados(HttpURLConnection connection) throws IOException {
        BufferedReader in = new BufferedReader(
          new InputStreamReader(connection.getInputStream())
        );
        String line;
        StringBuilder retorno = new StringBuilder();
        while ((line = in.readLine()) != null) {
            retorno.append(line).append("\n");
        }
        in.close();
        return retorno.toString();
    }

    private Endereco jsonToEndereco(String json) throws ParseException {
        JSONParser parser = new JSONParser();
        JSONObject jsonObject = (JSONObject) parser.parse(json);
        Endereco endereco = new Endereco();
        endereco.setBairro((String) jsonObject.get("bairro"));
        endereco.setCep((String) jsonObject.get("cep"));
        endereco.setComplemento((String) jsonObject.get("complemento"));
        endereco.setLogradouro((String) jsonObject.get("logradouro"));
        endereco.setUf((String) jsonObject.get("uf"));
        return endereco;
    }
}
