public class ContagemLivrosPorAutor {

    // Classe interna para representar o Livro (ajuste se já existir no seu projeto)
    static class Livro {
        private String titulo;
        private String autor;

        public Livro(String titulo, String autor) {
            this.titulo = titulo;
            this.autor = autor;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getAutor() {
            return autor;
        }
    }

    // Método exigido: percorre todo o vetor e conta ocorrências do autor
    public static int contarPorAutor(Livro[] livros, String autor) {
        if (livros == null || autor == null) {
            return 0;
        }

        int contador = 0;
        for (int i = 0; i < livros.length; i++) {
            Livro livroAtual = livros[i];
            if (livroAtual != null && livroAtual.getAutor() != null && livroAtual.getAutor().equals(autor)) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        // Exemplo de vetor de livros (substitua pelos dados exatos do seu Exercício 3, se necessário)
        Livro[] acervo = {
            new Livro("Dom Casmurro", "Machado de Assis"),
            new Livro("A Hora da Estrela", "Clarice Lispector"),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis"),
            new Livro("Capitães da Areia", "Jorge Amado"),
            new Livro("Quincas Borba", "Machado de Assis")
        };

        // Teste 1: "Machado de Assis"
        int qtdMachado = contarPorAutor(acervo, "Machado de Assis");
        System.out.println("Quantidade de livros de Machado de Assis: " + qtdMachado);

        // Teste 2: "Clarice Lispector"
        int qtdClarice = contarPorAutor(acervo, "Clarice Lispector");
        System.out.println("Quantidade de livros de Clarice Lispector: " + qtdClarice);
    }
}
