/* TP6 — Exercício 11
 * Enunciado: OPTIONS na coleção; imprimir cabeçalho Allow.
 */
package tp6.exercicio11;

import tp6.HttpClient;
import java.io.IOException;

public class ConsultarOptions {
    public static void main(String[] args) {
        try {
        var resposta = HttpClient.enviar("OPTIONS", HttpClient.ENTITIES, null);
        System.out.println("Allow: " + resposta.allow());
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
