/* TP6 — Exercício 10
 * Enunciado: DELETE da entidade 2; observar status 403 ou 405.
 */
package tp6.exercicio10;

import tp6.HttpClient;
import java.io.IOException;

public class ExclusaoInvalida {
    public static void main(String[] args) {
        try {
        HttpClient.enviar("DELETE", HttpClient.ENTITIES + "/2", null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
