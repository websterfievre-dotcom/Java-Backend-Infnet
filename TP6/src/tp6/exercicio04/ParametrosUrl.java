/* TP6 — Exercício 4
 * Enunciado: GET com categoria=teste e limite=5; imprimir URL e status.
 */
package tp6.exercicio04;

import tp6.HttpClient;
import java.io.IOException;

public class ParametrosUrl {
    public static void main(String[] args) {
        try {
        HttpClient.enviar("GET", HttpClient.ENTITIES + "?categoria=teste&limite=5", null);
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
