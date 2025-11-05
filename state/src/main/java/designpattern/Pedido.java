package designpattern;

import designpattern.Estados.EstadoPedido;
import designpattern.Estados.EstadoRascunho;

public class Pedido {
    private EstadoPedido estadoAtual; 

    public Pedido() {
        
        this.estadoAtual = new EstadoRascunho(this);;
        System.out.println("Pedido criado em Rascunho.");
    }

 
    public void setEstado(EstadoPedido novoEstado) {
        this.estadoAtual = novoEstado;;
    }
    
    public void submeterPedido() {
        estadoAtual.submeterPedido();
    }

    public void aprovarPagamento() {
        estadoAtual.aprovarPagamento();
    }

    public void enviarPedido() {
        estadoAtual.enviarPedido();
    }

    public void cancelarPedido() {
        estadoAtual.cancelarPedido();
    }
}