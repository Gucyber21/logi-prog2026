package Produto;
public class Main {
    public static void main(String[] args) throws Exception {
        ProdutoEncapsulado produto = new ProdutoEncapsulado("Notebook", 3500.00);
        produto.quantidadeinicial(10);
        produto.adicionarEstoque(5);
    }

    
}
