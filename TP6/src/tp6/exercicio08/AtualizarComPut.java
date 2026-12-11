/* TP6 — Exercício 8
 * Enunciado: PUT na entidade 10 com name atualizado; comparar com POST.
 */
package tp6.exercicio08;

import tp6.HttpClient;
import java.io.IOException;

public class AtualizarComPut {
    public static void main(String[] args) {
        try {
        HttpClient.enviar("PUT", HttpClient.ENTITIES + "/10", "{\"name\":\"atualizado\"}");
        HttpClient.enviar("GET", HttpClient.ENTITIES + "/10", null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
