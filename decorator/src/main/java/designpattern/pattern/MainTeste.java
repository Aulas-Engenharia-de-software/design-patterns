package designpattern.pattern;

public class MainTeste {
    public static void main(String[] args) {

        PedidoInterface pedido1 = new PedidoBase(100.0);
        pedido1 = new EmbalagemPresenteDecorator(pedido1);
        pedido1 = new FreteExpressoDecorator(pedido1);
        pedido1 = new IncluirSeguroDecorator(pedido1);

        System.out.println("Custo do Pedido 1: " + pedido1.calcularCustoTotal());

        PedidoInterface pedido2 = new PedidoBase(200.0);
        pedido2 = new IncluirSeguroDecorator(pedido2);
        pedido2 = new IncluirSeguroDecorator(pedido2);
        pedido2 = new IncluirSeguroDecorator(pedido2);

        System.out.println("Custo do Pedido 2: " + pedido2.calcularCustoTotal());
    }
}
