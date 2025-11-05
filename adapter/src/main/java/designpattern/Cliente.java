
package designpattern;

import designpattern.aplicacaolegada.ApiPagamentoLegado;
import designpattern.aplicacaolegada.AdaptadorPagamentoLegado; 
import designpattern.aplicacaolegada.ServicoPagamento;
import designpattern.aplicacaomoderna.GatewayPagamentoModerno;
import designpattern.aplicacaomoderna.INovoGatewayPagamento;

public class Cliente {
    public static void main(String[] args) {
        ServicoPagamento servico = new ServicoPagamento();
        
        INovoGatewayPagamento gatewayModerno = new GatewayPagamentoModerno();
        
        System.out.println("--- Pagando com Gateway Moderno ---");
        servico.pagarPedido(gatewayModerno, 100.0, "1111...");


        ApiPagamentoLegado apiLegada = new ApiPagamentoLegado();
        String cvvDoPedidoLegado = "456";

        INovoGatewayPagamento gatewayAdaptado = new AdaptadorPagamentoLegado(apiLegada, cvvDoPedidoLegado);

        System.out.println("\n--- Pagando com Gateway Legado (via Adapter) ---");
        servico.pagarPedido(gatewayAdaptado, 200.0, "2222...");
    }
}