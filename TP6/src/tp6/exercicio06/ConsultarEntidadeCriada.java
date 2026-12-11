/* TP6 — Exercício 6
 * Enunciado: GET da entidade 11; verificar conteúdo.
 */
package tp6.exercicio06;

import tp6.HttpClient;
import java.io.IOException;

public class ConsultarEntidadeCriada {
    public static void main(String[] args) {
        try {
        HttpClient.enviar("GET", HttpClient.ENTITIES + "/11", null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
