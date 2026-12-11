/* AT1 — Exercício 10
 * Enunciado: Cadastre três compras com produto, quantidade e preço unitário; grave compras.txt e leia o arquivo.
 */
package at1.exercicio10;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Scanner;
public class RegistroCompras {
    public static void main(String[] args) {
        Path arquivo = Path.of("compras.txt");
        try (Scanner sc = new Scanner(System.in);
             BufferedWriter writer = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
            for (int i = 0; i < 3; i++) {
                System.out.print("Produto: ");
                String produto = sc.nextLine();
                System.out.print("Quantidade: ");
                int quantidade = sc.nextInt();
                System.out.print("Preço unitário: ");
                double preco = sc.nextDouble();
                sc.nextLine();
                writer.write(String.format("%s | %d | R$ %.2f", produto, quantidade, preco));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao gravar: " + e.getMessage());
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) System.out.println(linha);
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }
    }
}
