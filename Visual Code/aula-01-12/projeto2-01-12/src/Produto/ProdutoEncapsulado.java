package Produto;

public class ProdutoEncapsulado {
    private String nome;
    private double preco;
    private int quantidade;

    double setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        }
        return preco;
    }

    //constructor
    public ProdutoEncapsulado(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    //constructor2
    public void quantidadeinicial(int quantidade) {
        this.quantidade = quantidade;
    }
    
    public void adicionarEstoque(int quantidade) {
        this.quantidade += quantidade;
    }

}
