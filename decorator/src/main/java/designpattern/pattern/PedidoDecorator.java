package designpattern.pattern;

public abstract class PedidoDecorator implements PedidoInterface {

    protected PedidoInterface pedidoDecorado;

    public PedidoDecorator(PedidoInterface pedidoDecorado) {
        this.pedidoDecorado = pedidoDecorado;
    }

    @Override
    public double calcularCustoTotal() {
        return pedidoDecorado.calcularCustoTotal();
    }
}