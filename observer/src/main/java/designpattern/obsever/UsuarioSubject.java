package designpattern.observer;

import java.util.ArrayList;
import java.util.List;

public class UsuarioSubject implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private String estado; // e.g., CRIADO, APROVADO, ENVIADO

    @Override
    public void attach(Observer o) { observers.add(o); }

    @Override
    public void detach(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(estado);
        }
    }

    public void mudarEstado(String novoEstado) {
        this.estado = novoEstado;
        notifyObservers();
    }

    public String getEstado() {
        return estado;
    }
}
