package designpattern;

public class PagamentoAprovadoState implements EstadoPedido {
    @Override
    public void submeter(Pedido pedido) {
        System.out.println("Pedido já foi aprovado, não pode submeter novamente.");
    }

    @Override
    public void aprovarPagamento(Pedido pedido) {
        System.out.println("Pagamento já está aprovado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido enviado ao cliente.");
        pedido.setEstado(new EnviadoState());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado após aprovação. Iniciando estorno...");
        pedido.setEstado(new CanceladoState());
    }
}
