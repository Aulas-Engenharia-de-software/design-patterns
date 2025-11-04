package designpattern;

import designpattern.observer.UsuarioSubject;
import designpattern.observer.EmailObserver;
import designpattern.observer.LogObserver;
import designpattern.observer.MetricasObserver;

public class ClienteObserver {
    public static void main(String[] args) {
        UsuarioSubject usuario = new UsuarioSubject();

        usuario.attach(new EmailObserver());
        usuario.attach(new LogObserver());
        usuario.attach(new MetricasObserver());

        usuario.mudarEstado("CRIADO");
        usuario.mudarEstado("APROVADO");
        usuario.mudarEstado("ENVIADO");
    }
}
