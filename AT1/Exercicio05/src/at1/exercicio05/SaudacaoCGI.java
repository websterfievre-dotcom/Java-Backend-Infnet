/* AT1 — Exercício 5
 * Enunciado: Simule CGI imprimindo Content-Type: text/html, linha em branco e HTML com Olá, Terráqueos!
 */
package at1.exercicio05;

public class SaudacaoCGI {
    public static void main(String[] args) {
        System.out.println("Content-Type: text/html");
        System.out.println();
        System.out.println("<html><head><title>Saudação CGI</title></head><body><h1>Olá, Terráqueos!</h1></body></html>");
    }
}
