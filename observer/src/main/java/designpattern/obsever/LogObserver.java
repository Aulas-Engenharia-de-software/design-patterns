package designpattern.observer;

public class LogObserver implements Observer {
    @Override
    public void update(String novoEstado) {
        System.out.println("[Log] Estado atual do usuário: " + novoEstado);
    }
}
