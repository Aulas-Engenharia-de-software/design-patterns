package designpattern.pattern;

public class EmbalagemPresenteDecorator extends PedidoDecorator {

    public EmbalagemPresenteDecorator(PedidoInterface pedidoDecorado) {
        super(pedidoDecorado);
    }

    @Override
    public double calcularCustoTotal() {
        return super.calcularCustoTotal() + 5.00;
    }
}