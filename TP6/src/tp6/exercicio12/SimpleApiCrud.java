/* TP6 — Exercício 12
 * Enunciado: GET itens, gerar ISBN, POST livro, PUT atualização e DELETE pelo ISBN.
 */
package tp6.exercicio12;

import tp6.HttpClient;
import java.io.IOException;

public class SimpleApiCrud {
    public static void main(String[] args) {
        try {
        String url = HttpClient.SIMPLE + "/items";
        HttpClient.enviar("GET", url, null);
        var gerado = HttpClient.enviar("GET", HttpClient.SIMPLE + "/randomisbn", null);
        if (!gerado.sucesso()) return;
        var matcher = java.util.regex.Pattern.compile("(?<![0-9])[0-9]{13}(?![0-9])").matcher(gerado.corpo());
        if (!matcher.find()) {
            System.out.println("ISBN não identificado; verifique a resposta.");
            return;
        }
        String isbn = matcher.group();
        String item = "{\"type\":\"book\",\"isbn13\":\"" + isbn + "\",\"price\":5.99,\"numberinstock\":5}";
        var criado = HttpClient.enviar("POST", url, item);
        if (!criado.sucesso()) return;
        String atualizado = "{\"type\":\"book\",\"isbn13\":\"" + isbn + "\",\"price\":7.99,\"numberinstock\":10}";
        try {
            HttpClient.enviar("PUT", url, atualizado);
        } finally {
            HttpClient.enviar("DELETE", url + "/" + isbn, null);
        }
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
