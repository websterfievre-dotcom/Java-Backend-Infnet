package br.edu.infnet.console;

import java.util.Scanner;

public class Teste3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String opcao;
        do {
            System.out.println("---Restaurante da Mama---");
            System.out.println("Escolha a opção ou 9 para sair");
            System.out.println("1 - Pizza");
            System.out.println("2 - Hamburguer");
            System.out.println("3 - Salada");
            System.out.println("4 - Sushi");
            opcao = entrada.nextLine();
            switch (opcao) {
                case "1":
                    System.out.println("A Pizza custa 15.00");
                    break;
                case "2":
                    System.out.println("A Hamburger custa 25.00");
                    break;
                case "3":
                    System.out.println("A Salada custa 10.00");
                    break;
                case "4":
                    System.out.println("A Sushi custa 30.00");
                    break;
                case "9":
                    break;
                default:
                    System.out.println("Opção Inválida");
            }
        } while(!opcao.equals("9"));
    }
}
