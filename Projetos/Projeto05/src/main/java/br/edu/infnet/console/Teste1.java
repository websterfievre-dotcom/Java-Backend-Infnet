package br.edu.infnet.console;

import br.edu.infnet.domain.Post;
import br.edu.infnet.domain.PostMapper;
import br.edu.infnet.util.HttpUtil;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class Teste1 {
    public static void main(String[] args) throws Exception {
        //----------------------------------------------------------------------
        //Abertura de conexão com parametrização
        /*
        String path = "https://jsonplaceholder.typicode.com/posts";
        URL url = new URL(path);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(10_000);//millissegundos
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);
         */
        HttpURLConnection connection = HttpUtil.obterConexao(
                "https://jsonplaceholder.typicode.com/posts",
                "GET");
        //----------------------------------------------------------------------
        //Receber a resposta
        /*
        BufferedReader in = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
        );
        String line;
        StringBuilder texto = new StringBuilder();
        while((line = in.readLine()) != null) {
            texto.append(line).append("\n");
        }
        in.close();
         */
        String texto = HttpUtil.lerDadosConexao(connection);
        //----------------------------------------------------------------------
        JSONParser parser = new JSONParser();
        JSONArray rootArray = (JSONArray) parser.parse(texto);
        ArrayList<Post> posts = new ArrayList<>();
        for(Object object : rootArray) {
            JSONObject jsonObject = (JSONObject) object;
            posts.add(PostMapper.jsonToPost(jsonObject));
        }
        System.out.println(posts.get(0));
    }
}
