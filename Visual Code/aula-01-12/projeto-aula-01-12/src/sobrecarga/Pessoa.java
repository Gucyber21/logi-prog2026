package sobrecarga;

public class Pessoa {

    // Atributos
    private String nome;
    private int idade;
    private String email;

    
    // Construtor
    // Construtor 1 - todos os atributos
    public Pessoa(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }




    // Construtor 2 - apenas nome e idade
    
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.email = "Não informado";
    }

    // Construtor 3 - apenas nome
    
    public Pessoa(String nome) {
        this.nome = nome;
        this.idade = 0;
        this.email = "Não informado";
    }

    public void exbir(){
        
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Email: " + this.email);
    }

    static void apresentar(String nome){
        System.out.println("Olá, meu nome é " + nome);
    }


    static void apresentar(String nome, int idade){
        System.out.println("Olá, meu nome é " + nome + " . " + "Tenho " + idade + " anos.");
        System.out.println("Meu email para contato é: " + "Não informado");
    }
}
