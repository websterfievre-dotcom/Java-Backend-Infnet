package br.edu.infnet.ui;

import br.edu.infnet.modelo.ContaCorrente;
import br.edu.infnet.modelo.DispensadorDeNotas;

import java.util.Scanner;

public class CaixaEletronico {
    private ContaCorrente conta;
    private DispensadorDeNotas dispensadorDeNotas;
    private Scanner entrada;

    public CaixaEletronico(ContaCorrente conta, DispensadorDeNotas dispensadorDeNotas) {
        this.conta = conta;
        this.dispensadorDeNotas = dispensadorDeNotas;
        this.entrada = new Scanner(System.in);
    }

    public void iniciar() {
        Scanner entrada = new Scanner(System.in);
        String opcao = "";
        while(!opcao.equals("99")) {
            mostrarMenu();
            opcao = entrada.nextLine();
            switch (opcao) {
                case "1":
                    depositar();
                    break;
                case "2":
                    sacar();
                    break;
                case "3":
                    System.out.println(conta.consultarSaldo());
                    break;
                case "99":
                    break;
                default:
                    System.out.println("Opção Inválida");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("-----------------");
        System.out.println("---Banco Money---");
        System.out.println("-----------------");
        System.out.println("1. Depositar");
        System.out.println("2. Sacar");
        System.out.println("3. Consultar Saldo");
        System.out.print("Sua opção (99 para sair) : ");
    }

    private void depositar() {
        System.out.print("Digite o valor: ");
        String sValor = entrada.nextLine();
        if(!sValor.isBlank()) {
            conta.depositar(Double.parseDouble(sValor));
        }
    }

    private void sacar() {
        System.out.print("Digite o valor: ");
        String sValor = entrada.nextLine();
        if(!sValor.isBlank()) {
            double valor = Double.parseDouble(sValor);
            if(valor <= conta.getSaldo()) {
                String mensagem = dispensadorDeNotas.dispensar(valor);
                if(mensagem != null && !mensagem.startsWith("ERRO")) {
                    conta.sacar(valor);
                }
                System.out.println(mensagem);
            }
        }
    }
}
