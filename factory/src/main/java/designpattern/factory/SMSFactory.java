package designpattern.factory;

import designpattern.notificacao.INotificacao;
import designpattern.notificacao.NotificacaoSMS;

public class SMSFactory extends NotificacaoFactory {
    @Override
    protected INotificacao criarNotificacao() {
        return new NotificacaoSMS();
    }
}
