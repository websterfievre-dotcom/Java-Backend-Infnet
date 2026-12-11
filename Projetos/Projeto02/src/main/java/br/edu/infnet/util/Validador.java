package br.edu.infnet.util;

public class Validador {

    public static boolean validarInteiro(String string) {
        return string != null && !string.isBlank() && string.matches("[0-9]*");
    }

    public static boolean validarReal(String string) {
        return string != null && !string.isBlank() && string.matches("[0-9]*\\.[0-9]*");
    }

    public static boolean validarCpf(String string) {
        return true;
    }

    public static boolean validarCnpj(String string) {
        return true;
    }
}
