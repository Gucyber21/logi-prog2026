public class OperacoesContasBancarias {

    static class ContaBancaria {
        private String titular;
        private double saldo;

        public ContaBancaria(String titular, double saldo) {
            this.titular = titular;
            this.saldo = saldo;
        }

        public String getTitular() {
            return titular;
        }

        public double getSaldo() {
            return saldo;
        }

        public void depositar(double valor) {
            if (valor > 0) {
                saldo += valor;
            }
        }
    }

    public static void main(String[] args) {
        ContaBancaria[] contas = {
            new ContaBancaria("Lucas", 350.0),
            new ContaBancaria("Beatriz", 1200.0),
            new ContaBancaria("Rafael", 499.9),
            new ContaBancaria("Sofia", 800.0)
        };

        // Deposita 100.0 nas contas com saldo menor que 500.0
        for (int i = 0; i < contas.length; i++) {
            ContaBancaria conta = contas[i];
            if (conta != null && conta.getSaldo() < 500.0) {
                conta.depositar(100.0);
            }
        }

        // Exibe titular e saldo de todas as contas
        System.out.println("=== Resumo das Contas ===");
        for (int i = 0; i < contas.length; i++) {
            ContaBancaria conta = contas[i];
            if (conta != null) {
                System.out.printf("Titular: %s | Saldo: R$ %.2f%n", conta.getTitular(), conta.getSaldo());
            }
        }
    }
}