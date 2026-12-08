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
        System.out.println("Lista de livros cadastrados:");
        System.out.println();
        exibrautor(livro);
        livroCaroBarato(livro);
    }
    

    public static void exibrautor(Livro[] livros) {
        for (int i = 0; i < livros.length; i++) {
            System.out.println("Livro: " + livros[i].titulo + " - Autor: " + livros[i].autor);
        }
    }

    public static void livroCaroBarato(Livro[] livros) {
        Livro caro = livros[0];
        Livro barato = livros[0];
        for (int i = 1; i < livros.length; i++) {
            if (livros[i].preco > caro.preco) {
                caro = livros[i];
            }
            if (livros[i].preco < barato.preco) {
                barato = livros[i];
            }
        }
        System.out.println();
        System.out.println("Livro mais caro: " + caro.titulo + " - R$ " + caro.preco);
        System.out.println("Livro mais barato: " + barato.titulo + " - R$ " + barato.preco);
    }
}
