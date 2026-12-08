package ContaBancaria;
public class ContaBancaria {

    //atributos
    private String titular;
    private int numeroAgencia;
    private int numeroConta;
    private double saldo;
    
    //construtor
    public ContaBancaria(String titular, int numeroAgencia, int numeroConta) {
        
        this.titular = titular;
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }
    //metodos
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        saldo += valor;

    }
    public double consultarSaldo() {
        return saldo;
    }
    public void sacar(double valor) {
        if(valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque.");
            return;
        }
        saldo -= valor;
    }

}
