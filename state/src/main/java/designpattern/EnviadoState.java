package designpattern;

public class EnviadoState implements EstadoPedido {
    @Override
    public void submeter(Pedido pedido) {
        System.out.println("Pedido já foi enviado.");
    }

    @Override
    public void aprovarPagamento(Pedido pedido) {
        System.out.println("Pagamento já foi aprovado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido já foi enviado anteriormente.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Não é possível cancelar, pedido já foi enviado.");
    }
}
