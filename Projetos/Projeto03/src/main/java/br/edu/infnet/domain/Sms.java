package br.edu.infnet.domain;

public class Sms implements Notificavel {

    private String fone;

    public Sms(String fone) {
        this.fone = fone;
    }

    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando um SMS para o fone " + this.fone);
    }
}
