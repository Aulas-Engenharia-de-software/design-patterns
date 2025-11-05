package designpattern;

public class AguardandoPagamentoState implements EstadoPedido {
    @Override
    public void submeter(Pedido pedido) {
        System.out.println("Pedido já foi submetido. Aguardando pagamento.");
    }

    @Override
    public void aprovarPagamento(Pedido pedido) {
        System.out.println("Pagamento aprovado!");
        pedido.setEstado(new PagamentoAprovadoState());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Não pode enviar antes de aprovar pagamento.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado antes do pagamento.");
        pedido.setEstado(new CanceladoState());
    }
}
