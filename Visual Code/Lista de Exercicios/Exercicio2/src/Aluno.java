public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;

    public Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    public static void main(String[] args) throws Exception {
        Aluno[] aluno = new Aluno[4];
        aluno[0] = new Aluno("Luiz", 8.0, 9.0);
        aluno[1] = new Aluno("Patrícia", 5.0, 6.0);
        aluno[2] = new Aluno("Severino", 7.0, 7.5);
        aluno[3] = new Aluno("Jackson", 9.5, 8.5);
        exibirMedia(aluno);
        double numAprovados = exibirAprovados(aluno);
        System.out.println("Número de alunos aprovados: " + numAprovados);
    }
    public static void exibirMedia(Aluno[] alunos) {
        for (Aluno aluno : alunos) {
            double media = (aluno.nota1 + aluno.nota2) / 2;
            System.out.println("Aluno: " + aluno.nome + ", Média: " + media);
        }
    }
    public static double exibirAprovados(Aluno[] alunos) {
        double aprovados = 0;
        System.out.println("Alunos aprovados:");
        for (Aluno aluno : alunos) {
            double media = (aluno.nota1 + aluno.nota2) / 2;
            if (media >= 7.0) {
                System.out.println(aluno.nome);
                aprovados++;
            }
        }
        return aprovados;
    }
}
