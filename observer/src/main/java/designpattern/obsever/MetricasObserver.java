package designpattern.observer;

public class MetricasObserver implements Observer {
    @Override
    public void update(String novoEstado) {
        System.out.println("[Métricas] Incrementando métrica para estado: " + novoEstado);
    }
}
