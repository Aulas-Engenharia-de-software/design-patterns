package designpattern.builder;

public class Produto {
    private String nome;
    private String categoria;
    private double preco;
    private boolean disponivel;

    public Produto(String nome, String categoria, double preco, boolean disponivel) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", categoria='" + categoria + '\'' +
                ", preco=" + preco +
                ", disponivel=" + disponivel +
                '}';
    }
}
