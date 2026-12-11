package br.edu.infnet.console;

import javax.swing.*;

public class Teste4 {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Digite seu nome completo");
        if(nome != null
                && !nome.isBlank()
                && nome.length() >= 3
                && nome.split(" ").length >= 2) {
            String saida = "";
            for (int i = 1; i <= 10 ; i++) {
                saida += i + " - " + nome + "\n";
            }
            JOptionPane.showMessageDialog(null, saida);
        } else {
            JOptionPane.showMessageDialog(null, "Nome Inválido");
        }
    }
}
