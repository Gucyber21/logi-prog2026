public class App {
    public static void main(String[] args) throws Exception {
        ContaBancaria conta = new ContaBancaria("João", "1234", "5678");
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Agência: " + conta.getNumeroagencia());
        System.out.println("Conta: " + conta.getNumeroconta());
        System.out.println("Saldo: " + conta.getSaldo());

    }
}
