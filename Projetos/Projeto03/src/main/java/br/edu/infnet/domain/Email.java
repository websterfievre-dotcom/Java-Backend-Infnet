package br.edu.infnet.domain;

public class Email implements Notificavel {

    private String email;

    public Email(String email) {
        this.email = email;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando um email para " + this.email);
    }
}
