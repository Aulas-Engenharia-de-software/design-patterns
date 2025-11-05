package designpattern;

public class RascunhoState implements EstadoPedido {
    @Override
    public void submeter(Pedido pedido) {
        System.out.println("Pedido submetido. Aguardando pagamento.");
        pedido.setEstado(new AguardandoPagamentoState());
    }

    @Override
    public void aprovarPagamento(Pedido pedido) {
        System.out.println("Não é possível aprovar pagamento em Rascunho.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Não é possível enviar enquanto está em Rascunho.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado.");
        pedido.setEstado(new CanceladoState());
    }
}
