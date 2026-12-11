package br.edu.infnet.console;

import javax.swing.*;

public class Teste2 {
    public static void main(String[] args) {
        String sIdade = JOptionPane.showInputDialog("Digite a sua idade");
        if(!sIdade.isBlank() && sIdade.matches("[0-9]*")) {
            int idade = Integer.parseInt(sIdade);
            if(idade >= 18) System.out.println("É maior de idade");
            else            System.out.println("É menor de idade");
        } else {
            System.out.println("Idade inválida");
        }
    }
}
