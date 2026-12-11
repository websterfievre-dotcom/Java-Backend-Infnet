import java.util.Scanner;
import java.time.LocalDate;
import java.time.DateTimeException;
import java.time.temporal.ChronoUnit;

public class CalculadoraIdadeDias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Dia de nascimento: ");
        int dia = scanner.nextInt();
        System.out.print("Mês de nascimento: ");
        int mes = scanner.nextInt();
        System.out.print("Ano de nascimento: ");
        int ano = scanner.nextInt();

        try {
            LocalDate nascimento = LocalDate.of(ano, mes, dia);
            LocalDate hoje = LocalDate.now();

            if (nascimento.isAfter(hoje)) {
                System.out.println("A data de nascimento não pode ser futura.");
            } else {
                long idadeDias = ChronoUnit.DAYS.between(nascimento, hoje);
                System.out.println("Idade total em dias: " + idadeDias);
            }
        } catch (DateTimeException e) {
            System.out.println("Data de nascimento inválida.");
        }

        scanner.close();
    }
}
