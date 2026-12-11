package br.edu.infnet.console;

import br.edu.infnet.domain.Post;
import br.edu.infnet.domain.PostMapper;
import br.edu.infnet.util.HttpUtil;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.DataOutputStream;
import java.net.HttpURLConnection;

public class Teste2 {
    public static void main(String[] args) throws Exception {
        //------------------------------------------------------------------
        HttpURLConnection connection = HttpUtil.obterConexao(
                "https://jsonplaceholder.typicode.com/posts",
                "POST");
        //------------------------------------------------------------------
        DataOutputStream out = new DataOutputStream(connection.getOutputStream());
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("userId", 1);
        jsonObject.put("title", "Teste de Post do Infnet");
        jsonObject.put("body", "Esse é um teste de post que vai para a lista de 100 posts que já estão lá");
        out.writeBytes(jsonObject.toJSONString());
        out.flush();
        out.close();
        //------------------------------------------------------------------
        String texto = HttpUtil.lerDadosConexao(connection);
        JSONParser parser = new JSONParser();
        jsonObject = (JSONObject) parser.parse(texto);
        Post post = PostMapper.jsonToPost(jsonObject);
        System.out.println(post);
    }
}
