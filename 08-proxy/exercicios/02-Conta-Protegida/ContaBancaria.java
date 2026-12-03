public class ContaBancaria implements ServicoConta {
    private final double saldo;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public double consultarSaldo(String usuario) {
        System.out.println("Consultando saldo da conta");
        return saldo;
    }
}
