/* TP6 — Exercício 7
 * Enunciado: POST na entidade 10 com name atualizado; verificar com GET.
 */
package tp6.exercicio07;

import tp6.HttpClient;
import java.io.IOException;

public class AtualizarComPost {
    public static void main(String[] args) {
        try {
        HttpClient.enviar("POST", HttpClient.ENTITIES + "/10", "{\"name\":\"atualizado\"}");
        HttpClient.enviar("GET", HttpClient.ENTITIES + "/10", null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
