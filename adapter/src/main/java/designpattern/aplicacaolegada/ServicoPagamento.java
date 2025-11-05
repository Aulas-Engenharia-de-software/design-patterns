
package designpattern.aplicacaolegada;

import designpattern.aplicacaomoderna.INovoGatewayPagamento;

public class ServicoPagamento {
    public void pagarPedido(INovoGatewayPagamento gateway, double valor, String cartao) {

        System.out.println("Serviço: Iniciando processamento de pagamento...");
    
        boolean sucesso = gateway.processarPagamento(cartao, valor);
        
        System.out.println("Serviço: Pagamento finalizado: " + sucesso);
    }
}