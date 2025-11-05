package designpattern;

public class CanceladoState implements EstadoPedido {
    @Override
    public void submeter(Pedido pedido) {
        System.out.println("Pedido cancelado não pode ser submetido.");
    }

    @Override
    public void aprovarPagamento(Pedido pedido) {
        System.out.println("Pedido cancelado não pode aprovar pagamento.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido cancelado não pode ser enviado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido já está cancelado.");
    }
}
