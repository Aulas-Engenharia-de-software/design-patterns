package designpattern.builder;

// Classe responsável por construir objetos padronizados
public class Diretor {
    public Produto construirProdutoSimples() {
        return new ProdutoBuilder()
                .setNome("Produto Genérico")
                .setCategoria("Padrão")
                .setPreco(9.99)
                .setDisponivel(true)
                .build();
    }

    public Produto construirProdutoPremium() {
        return new ProdutoBuilder()
                .setNome("Produto Premium")
                .setCategoria("Luxo")
                .setPreco(199.90)
                .setDisponivel(true)
                .build();
    }
}
