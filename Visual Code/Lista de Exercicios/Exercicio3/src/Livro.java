public class Livro {
    private String titulo;
    private String autor;
    private double preco;

    public Livro(String titulo, String autor, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
    }

    public static void main(String[] args) throws Exception {
        Livro[] livro = new Livro[5];
        livro[0] = new Livro("Dom Casmurro", "Machado de Assis", 35.90);
        livro[1] = new Livro("Java: Como Programar", "Paul Deitel", 289.00);
        livro[2] = new Livro("O Cortiço", "Aluísio Azevedo", 29.90);
        livro[3] = new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50);
        livro[4] = new Livro("Lógica de Programação", "Forbellone", 89.90);
        exibirtitulo(livro);
        exibirautor(livro);
        exibirprecostotal(livro);
        mediaPreco(livro);
    }
    public static void exibirprecostotal(Livro[] livro) {
        double total = 0;
        for (int i = 0; i < livro.length; i++) {
            total += livro[i].preco;
        }
        System.out.printf("O preço total dos livros é: R$ %.2f\n", total);
    }
    public static void exibirtitulo(Livro[] livro) {
        for (int i = 0; i < livro.length; i++) {
            System.out.printf("Título: %s\n", livro[i].titulo);
        }
    }
    public static void exibirautor(Livro[] livro) {
        for (int i = 0; i < livro.length; i++) {
            System.out.printf("Autor: %s\n", livro[i].autor);
        }
    }
    public static void mediaPreco(Livro[] livro) {
        double total = 0;
        for (int i = 0; i < livro.length; i++) {
            total += livro[i].preco;
        }
        double media = total / livro.length;
        System.out.printf("A média de preço dos livros é: R$ %.2f\n", media);
    }
}
