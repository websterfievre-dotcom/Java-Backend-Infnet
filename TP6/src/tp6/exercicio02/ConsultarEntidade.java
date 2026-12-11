/* TP6 — Exercício 2
 * Enunciado: GET de entidades específicas de ID 1 a 8; comparar respostas.
 */
package tp6.exercicio02;

import tp6.HttpClient;
import java.io.IOException;

public class ConsultarEntidade {
    public static void main(String[] args) {
        try {
        for (int id = 1; id <= 8; id++) HttpClient.enviar("GET", HttpClient.ENTITIES + "/" + id, null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
