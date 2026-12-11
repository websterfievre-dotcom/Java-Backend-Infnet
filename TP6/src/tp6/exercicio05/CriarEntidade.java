/* TP6 — Exercício 5
 * Enunciado: POST com name aluno; identificar ID retornado.
 */
package tp6.exercicio05;

import tp6.HttpClient;
import java.io.IOException;

public class CriarEntidade {
    public static void main(String[] args) {
        try {
        var resposta = HttpClient.enviar("POST", HttpClient.ENTITIES, "{\"name\":\"aluno\"}");
        var matcher = java.util.regex.Pattern.compile("\"id\"\\s*:\\s*\"?(\\d+)").matcher(resposta.corpo());
        if (matcher.find()) System.out.println("ID gerado: " + matcher.group(1));
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
