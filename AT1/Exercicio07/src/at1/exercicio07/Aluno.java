/* AT1 — Exercício 7
 * Enunciado: Crie Aluno com nome, matrícula e três notas; calcularMedia e verificarAprovacao (média >= 7). Solicite dados no main.
 */
package at1.exercicio07;

import java.util.Scanner;
public class Aluno {
    private String nome, matricula;
    private double nota1, nota2, nota3;
    public Aluno(String nome, String matricula, double nota1, double nota2, double nota3) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }
    public double calcularMedia() {
        return (nota1 + nota2 + nota3) / 3;
    }
    public void verificarAprovacao() {
        System.out.printf("%s (%s): média %.2f - %s%n", nome, matricula, calcularMedia(), calcularMedia() >= 7 ? "Aprovado" : "Reprovado");
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Matrícula: ");
            String matricula = sc.nextLine();
            System.out.print("Digite as três notas: ");
            Aluno aluno = new Aluno(nome, matricula, sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
            aluno.verificarAprovacao();
        }
    }
}
