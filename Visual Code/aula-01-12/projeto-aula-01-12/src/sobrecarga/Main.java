package sobrecarga;

public class Main {
    public static void main(String[] args) throws Exception {
        
        Pessoa pessoa1 = new Pessoa("João");
        Pessoa pessoa2 = new Pessoa("João", 25);
        Pessoa pessoa3 = new Pessoa("João", 25, "joao@email.com");

        pessoa1.exbir();
        pessoa2.exbir();
        pessoa3.exbir();
    }
}
