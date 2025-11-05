package designpattern.Estados;

public interface EstadoPedido {

    void submeterPedido();
    void aprovarPagamento();
    void enviarPedido();
    void cancelarPedido();
    
}