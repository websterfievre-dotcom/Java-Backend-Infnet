/* TP6 — Exercício 3
 * Enunciado: GET da entidade 13; capturar status 404.
 */
package tp6.exercicio03;

import tp6.HttpClient;
import java.io.IOException;

public class EntidadeInexistente {
    public static void main(String[] args) {
        try {
        var resposta = HttpClient.enviar("GET", HttpClient.ENTITIES + "/13", null);
        if (resposta.status() == 404) System.out.println("Entidade não encontrada.");
        } catch (IOException e) {
            System.err.println("Erro HTTP: " + e.getMessage());
        }
    }
}
