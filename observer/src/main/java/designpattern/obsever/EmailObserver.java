package designpattern.observer;

public class EmailObserver implements Observer {
    @Override
    public void update(String novoEstado) {
        System.out.println("[Email] Usuário mudou para: " + novoEstado);
    }
}
