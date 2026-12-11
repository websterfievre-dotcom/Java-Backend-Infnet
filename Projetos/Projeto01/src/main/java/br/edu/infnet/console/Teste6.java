package br.edu.infnet.console;

import java.util.Scanner;

public class Teste6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um frase: ");
        String frase = scanner.nextLine();
        System.out.println(inverter(frase));
        System.out.println(criptografar(frase));
    }

    private static String inverter(String frase) {
        String retorno = "";
        if(frase == null || frase.isBlank() || frase.length() < 2) {
            return retorno;
        }
        for(int i = frase.length() - 1; i >= 0; i--) {
            retorno += frase.charAt(i);
        }
        return retorno;
    }

    private static String criptografar(String frase) {
        String retorno = "";
        if(frase == null || frase.isBlank() || frase.length() < 2) {
            return retorno;
        }
        for(int i = 0; i < frase.length(); i++) {
            char c = (char)(frase.charAt(i) + 7);
            retorno += c;
        }
        return retorno;
    }
}
