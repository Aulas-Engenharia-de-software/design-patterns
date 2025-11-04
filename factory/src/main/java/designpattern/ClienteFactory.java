package designpattern;

import designpattern.factory.EmailFactory;
import designpattern.factory.SMSFactory;
import designpattern.factory.PushFactory;
import designpattern.factory.NotificacaoFactory;

public class ClienteFactory {
    public static void main(String[] args) {
        NotificacaoFactory email = new EmailFactory();
        email.enviar("aluno@dominio.com", "Olá via Email!");

        NotificacaoFactory sms = new SMSFactory();
        sms.enviar("+5599999999", "Olá via SMS!");

        NotificacaoFactory push = new PushFactory();
        push.enviar("user-id-123", "Olá via PUSH!");
    }
}
