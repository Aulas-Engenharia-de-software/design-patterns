package designpattern.aplicacaolegada;

import designpattern.aplicacaomoderna.INovoGatewayPagamento;

public class AdaptadorPagamentoLegado implements INovoGatewayPagamento {

    private final ApiPagamentoLegado apiLegada;
    private final String cvv; 
    public AdaptadorPagamentoLegado(ApiPagamentoLegado apiLegada, String cvv) {
        this.apiLegada = apiLegada;
        this.cvv = cvv;
    }
    @Override
    public boolean processarPagamento(String cartaoCredito, double valorTotal) {
        System.out.println("Adaptador: Traduzindo chamada moderna para a API legada...");
    
        apiLegada.realizarCobranca(valorTotal, cartaoCredito, this.cvv);
        return true;
    }
}