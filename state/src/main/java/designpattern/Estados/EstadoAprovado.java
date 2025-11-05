package designpattern.Estados;

import designpattern.Pedido;

public class EstadoAprovado implements EstadoPedido {

    private Pedido pedido;

    public EstadoAprovado(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void submeterPedido() {
        System.out.println("Ação 'submeter' inválida neste estado.");
    }

    @Override
    public void aprovarPagamento() {
        System.out.println("Ação 'aprovar' inválida neste estado.");
    }

    @Override
    public void enviarPedido() {
        
        System.out.println("gohorse.Pedido Enviado.");
        pedido.setEstado(new EstadoEnviado(pedido));; 
    }

    @Override
    public void cancelarPedido() {
        
        System.out.println("Não pode cancelar, pedido já aprovado. Iniciando estorno...");
        pedido.setEstado(new EstadoCancelado(pedido));;
    }
}