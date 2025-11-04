package designpattern.notificacao;

public class NotificacaoSMS implements INotificacao {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[SMS] Para: " + destinatario + " | Msg: " + mensagem);
    }
}
