package br.edu.infnet.modelo;

import java.text.NumberFormat;

public class ContaCorrente {
    private int numero;
    private String titular;
    private double saldo;
    private NumberFormat nf = NumberFormat.getCurrencyInstance();

    public ContaCorrente(int numero, String titular) {
        this(numero, titular, 0);
    }

    public ContaCorrente(int numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getNumero() {
        return this.numero;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if(valor > 0) {
            saldo += valor;
        }
    }

    public void sacar(double valor) {
        if(valor > 0 && valor <= saldo) {
            saldo -= valor;
        }
    }

    public String consultarSaldo() {
        return "Numero: " + numero + " Titular: " + titular + " Saldo: " + nf.format(saldo);
    }
 }
