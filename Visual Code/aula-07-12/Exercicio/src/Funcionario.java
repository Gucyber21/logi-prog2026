public class Funcionario {
     
    protected String nome;
    protected String cpf;
    protected double salario;

    public Funcionario(String nome, String cpf, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
    }
    
    public void exibirDados() {
        System.out.println("Nome:" + nome + "| CPF:" + cpf );
        System.out.printf("Salário: R$ %.2f%n", salario);
    }

    public String getNome(){
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSalario() {
        return salario;
    }
}
