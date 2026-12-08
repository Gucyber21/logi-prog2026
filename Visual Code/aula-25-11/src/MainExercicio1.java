public class MainExercicio1 {
    
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("Ana Silva", 101, 10011);

        System.out.println("Saldo atual: " + conta1.consultarSaldo());
        conta1.depositar(500.0);
        System.out.println("Saldo após depósito: " + conta1.consultarSaldo());
        conta1.sacar(200.0);
        System.out.println("Saldo após saque de R$200.0: " + conta1.consultarSaldo());
        conta1.sacar(1000.0); // Tentativa de saque maior que o saldo
        System.out.println("Saldo após saque de R$1000.0: " + conta1.consultarSaldo());
        conta1.depositar(-50.0); // Tentativa de depósito negativo
        System.out.println("Saldo atual após saque de R$-50.0: " + conta1.consultarSaldo());

    }
}