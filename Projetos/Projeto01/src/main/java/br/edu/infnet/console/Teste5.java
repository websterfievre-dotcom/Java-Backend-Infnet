package br.edu.infnet.console;

public class Teste5 {
    public static void main(String[] args) {
        //Exercício 6
        System.out.println("-----Exercício 6-----");
        for (int i = 1; i <= 100 ; i++) {
            if(i > 50 && i % 13 == 0) {
                System.out.println("O número é " + i);
                break;
            }
        }
        //Exercício 7
        System.out.println("-----Exercício 7-----");
        for (int i = 1; i <= 20 ; i++) {
            if(i % 3 == 0) continue;
            else           System.out.print(i + ",");
        }
    }
}
