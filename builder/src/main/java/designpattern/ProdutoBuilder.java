package designpattern.builder;

public class ProdutoBuilder {
    private String nome;
    private String categoria;
    private double preco;
    private boolean disponivel;

    public ProdutoBuilder setNome(String nome) {
        this.nome = nome;
        return this;
    }

    public ProdutoBuilder setCategoria(String categoria) {
        this.categoria = categoria;
        return this;
    }

    public ProdutoBuilder setPreco(double preco) {
        this.preco = preco;
        return this;
    }

    public ProdutoBuilder setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
        return this;
    }

    public Produto build() {
        return new Produto(nome, categoria, preco, disponivel);
    }
}
