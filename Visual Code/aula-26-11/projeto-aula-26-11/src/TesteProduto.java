import java.util.Scanner;

public class TesteProduto {
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Digite o nome do produto:");
        String nome = sc.nextLine();
        System.out.print("Digite o preço do produto:");
        double preco = sc.nextDouble();
        System.out.print("Digite a quantidade em estoque:");
        int quantidade = sc.nextInt();

        sc.close();
        
        Produto produto = new Produto(nome, preco, quantidade);
        

        produto.exibir();
        produto.adicionarEstoque(quantidade: 10);
        produto.exibir();
        produto.removerEstoque(quantidade: 3);
        produto.exibir();
        produto.removerEstoque(quantidade: 20);
        produto.exibir();
        produto.removerEstoque(quantidade: 0);
        produto.exibir();

        double total = produto.calcularValorTotal();
        System.out.printf("Valor total em estoque: %.2f\n", total);
    }
}
