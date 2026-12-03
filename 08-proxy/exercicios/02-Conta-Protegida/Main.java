public class Main {
    public static void main(String[] args) {
        ServicoConta conta = new ContaProxy("Ana", new ContaBancaria(1250.75));

        try {
            conta.consultarSaldo("Carlos");
        } catch (SecurityException e) {
            System.out.println(e.getMessage());
        }

        double saldo = conta.consultarSaldo("Ana");
        System.out.printf("Saldo de Ana: R$ %.2f%n", saldo);
    }
}
