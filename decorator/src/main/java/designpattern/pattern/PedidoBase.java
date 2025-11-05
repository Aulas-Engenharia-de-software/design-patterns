package designpattern.pattern;

public class PedidoBase implements PedidoInterface {

    private final double precoBase;

    public PedidoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    @Override
    public double calcularCustoTotal() {
        return precoBase;

    }
}
