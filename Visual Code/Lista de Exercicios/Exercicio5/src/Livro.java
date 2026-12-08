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
        exibirautor(livro);
        System.out.println();
        livroCustamMaisDeCinquenta(livro);
    }
    public static void exibirautor(Livro[] livros) {
        System.out.println("Autores dos livros:");
        System.out.println();
        for (Livro livro : livros) {
            System.out.println("- " + livro.autor);
        }
    }
    public static void livroCustamMaisDeCinquenta(Livro[] livros) {
        System.out.println("Livros que custam mais de R$ 50,00:");
        System.out.println();
        for (Livro livro : livros) {
            if (livro.preco > 50.0) {
                System.out.println("- " + livro.titulo + " por R$ " + String.format("%.2f", livro.preco));
            }
        }
    }
}
