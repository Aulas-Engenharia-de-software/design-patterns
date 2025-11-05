package designpattern.Estados;

import designpattern.Pedido;

public class EstadoAguardandoPagamento implements EstadoPedido {

    private Pedido pedido;

    public EstadoAguardandoPagamento(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void submeterPedido() {
        System.out.println("Ação 'submeter' inválida neste estado.");
    }

    @Override
    public void aprovarPagamento() {
        
        System.out.println("Pagamento Aprovado.");
        pedido.setEstado(new EstadoAprovado(pedido));; 
    }

    @Override
    public void enviarPedido() {
        System.out.println("Ação 'enviar' inválida neste estado.");
    }

    @Override
    public void cancelarPedido() {
        
        System.out.println("gohorse.Pedido Cancelado.");
        pedido.setEstado(new EstadoCancelado(pedido)); 
    }
}