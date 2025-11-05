package designpattern.pattern;

public class FreteExpressoDecorator extends PedidoDecorator {

    public FreteExpressoDecorator(PedidoInterface pedidoDecorado) {
        super(pedidoDecorado);
    }

    @Override
    public double calcularCustoTotal() {
        return super.calcularCustoTotal() + 15.00;
    }
}
