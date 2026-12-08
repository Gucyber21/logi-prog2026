public class Produto {
    
    public String nome;
    public double preco;
    public int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    public int adicionarEstoque(int quantidade) {
        this.quantidade += quantidade;
        return this.quantidade;
    }
    public int removerEstoque(int quantidade) {
        if (quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
            return this.quantidade;
        } else {
            System.out.println("Quantidade insuficiente em estoque.");
            return this.quantidade;
        }
    }
    public double calcularValorTotal() {
        return this.preco * this.quantidade;
    }
    public void exibirInformacoes() {
       System.out.printf("Nome: %s\n", nome);
       System.out.printf("Preço: %.2f\n", preco);
        System.out.printf("Quantidade em estoque: %d\n", quantidade);
    }
    public void aplicaDesconto(double percentual) {
        if (percentual > 0 && percentual <= 50) {
            this.preco -= this.preco * (percentual / 50);
        } else {
            System.out.println("Percentual de desconto inválido.");
        }
    }
    public void adicionarEstoque(Object quantidade2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'adicionarEstoque'");
    }
    public void exibir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exibir'");
    }
    public void removerEstoque(Object quantidade2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removerEstoque'");
    }
}
