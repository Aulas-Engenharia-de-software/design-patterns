package designpattern.builder;

public class ClienteBuilder {
    public static void main(String[] args) {
        Diretor diretor = new Diretor();

        Produto simples = diretor.construirProdutoSimples();
        Produto premium = diretor.construirProdutoPremium();

        System.out.println(simples);
        System.out.println(premium);

        // Também dá pra construir manualmente
        Produto custom = new ProdutoBuilder()
                .setNome("Produto Custom")
                .setCategoria("Especial")
                .setPreco(49.99)
                .setDisponivel(false)
                .build();

        System.out.println(custom);
    }
}
