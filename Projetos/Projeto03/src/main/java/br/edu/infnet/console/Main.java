package br.edu.infnet.console;

import br.edu.infnet.domain.Email;
import br.edu.infnet.domain.Notificavel;
import br.edu.infnet.domain.Sms;

public class Main {
    public static void main(String[] args) {
        Notificavel [] notificaveis = {
                new Email("machado@abl.org.br"),
                new Sms("21991592233")
        };

        for (int i = 0; i < notificaveis.length; i++) {
            notificaveis[i].enviarNotificacao("Teste de Mensagem");
        }
     }
}
