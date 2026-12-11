/* TP6 — Exercício 1
 * Enunciado: GET de todas as entidades; imprimir status e JSON.
 */
package tp6.exercicio01;

import tp6.HttpClient;
import java.io.IOException;

public class ListarEntidades {
    public static void main(String[] args) {
        try {
        HttpClient.enviar("GET", HttpClient.ENTITIES, null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
