package designpattern.Estados;

import designpattern.Pedido;

/**
 * 2. Estado Concreto (Concrete State)
 * Implementa o comportamento específico para "Enviado".
 */
public class EstadoEnviado implements EstadoPedido {

    private Pedido pedido;

    public EstadoEnviado(Pedido pedido) {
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
        System.out.println("Ação 'enviar' inválida neste estado.");
    }

    @Override
    public void cancelarPedido() {
        
        System.out.println("Ação 'cancelar' inválida neste estado.");
    }
}