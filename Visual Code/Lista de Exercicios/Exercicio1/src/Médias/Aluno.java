package Médias;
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
        exibindoMedia(aluno);
    }
    public static void exibindoMedia(Aluno[] alunos) {
        for (Aluno aluno : alunos) {
            double media = (aluno.nota1 + aluno.nota2) / 2;
            System.out.println("Nome: " + aluno.nome + ", Média: " + media);
        }
    }
}
