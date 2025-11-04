package designpattern.factory;

import designpattern.notificacao.INotificacao;
import designpattern.notificacao.NotificacaoPush;

public class PushFactory extends NotificacaoFactory {
    @Override
    protected INotificacao criarNotificacao() {
        return new NotificacaoPush();
    }
}
