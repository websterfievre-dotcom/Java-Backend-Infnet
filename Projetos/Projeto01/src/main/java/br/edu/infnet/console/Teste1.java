package br.edu.infnet.console;

import java.util.Scanner;

public class Teste1 {
    public static void main(String[] args) {
        //----------------------------------------
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite um número: ");
        String sNumero1 = entrada.nextLine();
        System.out.print("Digite outro número: ");
        String sNumero2 = entrada.nextLine();
        //----------------------------------------
        if(!sNumero1.isBlank()
                && sNumero1.matches("[0-9]\\.[0-9]*")
                && !sNumero2.isBlank()
                && sNumero2.matches("[0-9]\\.[0-9]*")) {
            double numero1 = Double.parseDouble(sNumero1);
            double numero2 = Double.parseDouble(sNumero2);
            System.out.println("Soma: " + (numero1 + numero2));
            System.out.println("Subtração: " + (numero1 - numero2));
            System.out.println("Multiplicação: " + (numero1 * numero2));
            if(numero2 != 0) {
                System.out.println("Divisão: " + (numero1 / numero2));
            } else {
                System.out.println("Divisão inválida");
            }
        } else {
            System.out.println("Os números são inválidos");
        }
    }
}
