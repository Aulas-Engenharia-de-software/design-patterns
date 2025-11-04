package designpattern.factory;

import designpattern.notificacao.INotificacao;

public abstract class NotificacaoFactory {
    // Factory Method
    protected abstract INotificacao criarNotificacao();

    public void enviar(String destinatario, String mensagem) {
        INotificacao notificacao = criarNotificacao();
        notificacao.enviar(destinatario, mensagem);
    }
}
