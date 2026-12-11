/* AT1 — Exercício 8
 * Enunciado: Crie Funcionario com nome e salário base; Gerente recebe bônus de 20%, Estagiario desconto de 10%; teste ambos.
 */
package at1.exercicio08;

public class Funcionario {
    private String nome;
    private double salarioBase;
    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }
    public double calcularSalario() { return salarioBase; }
    public String getNome() { return nome; }
    public static void main(String[] args) {
        Funcionario[] funcionarios = {new Gerente("Ana", 5000), new Estagiario("Pedro", 2000)};
        for (Funcionario f : funcionarios) {
            System.out.printf("%s: R$ %.2f%n", f.getNome(), f.calcularSalario());
        }
    }
}
class Gerente extends Funcionario {
    public Gerente(String nome, double salarioBase) { super(nome, salarioBase); }
    @Override public double calcularSalario() { return super.calcularSalario() * 1.20; }
}
class Estagiario extends Funcionario {
    public Estagiario(String nome, double salarioBase) { super(nome, salarioBase); }
    @Override public double calcularSalario() { return super.calcularSalario() * 0.90; }
}
