package designpattern;

public class Pedido {
    private EstadoPedido estadoAtual;

    public Pedido() {
        this.estadoAtual = new RascunhoState();
        System.out.println("Pedido criado no estado: Rascunho");
    }

    public void setEstado(EstadoPedido novoEstado) {
        this.estadoAtual = novoEstado;
    }

    public void submeterPedido() {
        estadoAtual.submeter(this);
    }

    public void aprovarPagamento() {
        estadoAtual.aprovarPagamento(this);
    }

    public void enviarPedido() {
        estadoAtual.enviar(this);
    }

    public void cancelarPedido() {
        estadoAtual.cancelar(this);
    }
}
