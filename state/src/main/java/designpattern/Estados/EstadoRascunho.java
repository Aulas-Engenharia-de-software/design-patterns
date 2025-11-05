package designpattern.Estados;

import designpattern.Pedido;

public class EstadoRascunho implements EstadoPedido {

    private Pedido pedido; 

    public EstadoRascunho(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void submeterPedido() {
        System.out.println("Pedido submetido. Aguardando Pagamento.");
        pedido.setEstado(new EstadoAguardandoPagamento(pedido));;
    }

    @Override
    public void aprovarPagamento() {
        System.out.println("Ação 'aprovar' inválida neste estado.");
    }

    @Override
    public void enviarPedido() {
        System.out.println("Ação 'enviar' inválida neste estado.");
    }

    @Override
    public void cancelarPedido() {
        System.out.println("Pedido Cancelado.");
        pedido.setEstado(new EstadoCancelado(pedido)); 
    }
}