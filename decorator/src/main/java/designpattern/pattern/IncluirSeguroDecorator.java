package designpattern.pattern;

public class IncluirSeguroDecorator extends PedidoDecorator {

    public IncluirSeguroDecorator(PedidoInterface pedidoDecorado) {
        super(pedidoDecorado);
    }

    @Override
    public double calcularCustoTotal() {
        return super.calcularCustoTotal() + 15.00;
    }
}
