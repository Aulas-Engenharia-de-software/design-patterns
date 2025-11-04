package designpattern.notificacao;

public class NotificacaoEmail implements INotificacao {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[EMAIL] Para: " + destinatario + " | Msg: " + mensagem);
    }
}
