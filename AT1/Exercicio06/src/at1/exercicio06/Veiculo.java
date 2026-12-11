/* AT1 — Exercício 6
 * Enunciado: Crie Veiculo com placa, modelo, ano e quilometragem; exibirDetalhes e registrarViagem; teste dois veículos.
 */
package at1.exercicio06;

public class Veiculo {
    private String placa, modelo;
    private int anoFabricacao;
    private double quilometragem;
    public Veiculo(String placa, String modelo, int anoFabricacao, double quilometragem) {
        this.placa = placa;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.quilometragem = quilometragem;
    }
    public void exibirDetalhes() {
        System.out.printf("%s | %s | %d | %.2f km%n", placa, modelo, anoFabricacao, quilometragem);
    }
    public void registrarViagem(double km) {
        if (km > 0) quilometragem += km;
        else System.out.println("Quilometragem inválida.");
    }
    public static void main(String[] args) {
        Veiculo a = new Veiculo("ABC1234", "Toyota", 2020, 10000);
        Veiculo b = new Veiculo("DEF5678", "Honda", 2022, 5000);
        a.registrarViagem(120);
        b.registrarViagem(80);
        a.exibirDetalhes();
        b.exibirDetalhes();
    }
}
