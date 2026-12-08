public class BuscaLinearAlunos {
    static class Aluno {
        String nome;
        int matricula;

        public Aluno(String nome, int matricula) {
            this.nome = nome;
            this.matricula = matricula;
        }
    }

    
    public static int buscarPorNome(Aluno[] alunos, String nome) {
        if (alunos == null || nome == null) {
            return -1;
        }

        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null && alunos[i].nome.equals(nome)) {
                return i; 
            }
        }

        return -1; 
    }

    public static void main(String[] args) {
        Aluno[] turma = {
            new Aluno("Carlos", 101),
            new Aluno("Severino", 102),
            new Aluno("Mariana", 103),
            new Aluno("João", 104)
        };

        int posSeverino = buscarPorNome(turma, "Severino");
        if (posSeverino != -1) {
            System.out.println("Severino encontrado na posição (índice): " + posSeverino);
        } else {
            System.out.println("Severino não encontrado. Retorno: " + posSeverino);
        }

        int posFernanda = buscarPorNome(turma, "Fernanda");
        if (posFernanda != -1) {
            System.out.println("Fernanda encontrada na posição (índice): " + posFernanda);
        } else {
            System.out.println("Fernanda não encontrada. Retorno: " + posFernanda);
        }
    }
}
