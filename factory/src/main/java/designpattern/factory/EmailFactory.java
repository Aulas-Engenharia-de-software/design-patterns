package designpattern.factory;

import designpattern.notificacao.INotificacao;
import designpattern.notificacao.NotificacaoEmail;

public class EmailFactory extends NotificacaoFactory {
    @Override
    protected INotificacao criarNotificacao() {
        return new NotificacaoEmail();
    }
}
