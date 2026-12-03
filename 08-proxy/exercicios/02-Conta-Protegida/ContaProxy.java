public class ContaProxy implements ServicoConta {
    private final String titular;
    private final ServicoConta contaReal;

    public ContaProxy(String titular, ServicoConta contaReal) {
        this.titular = titular;
        this.contaReal = contaReal;
    }

    @Override
    public double consultarSaldo(String usuario) {
        if (!titular.equals(usuario)) {
            throw new SecurityException("Acesso negado para " + usuario);
        }
        return contaReal.consultarSaldo(usuario);
    }
}
