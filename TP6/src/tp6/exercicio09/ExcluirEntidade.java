/* TP6 — Exercício 9
 * Enunciado: DELETE da entidade 9; consultar novamente para verificar status.
 */
package tp6.exercicio09;

import tp6.HttpClient;
import java.io.IOException;

public class ExcluirEntidade {
    public static void main(String[] args) {
        try {
        HttpClient.enviar("DELETE", HttpClient.ENTITIES + "/9", null);
        HttpClient.enviar("GET", HttpClient.ENTITIES + "/9", null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
