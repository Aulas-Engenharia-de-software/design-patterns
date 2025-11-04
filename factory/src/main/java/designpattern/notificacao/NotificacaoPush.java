package designpattern.notificacao;

public class NotificacaoPush implements INotificacao {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[PUSH] Para: " + destinatario + " | Msg: " + mensagem);
    }
}
