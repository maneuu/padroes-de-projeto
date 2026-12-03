public class PedidoPratoComando implements Comando {
    private final Cozinha cozinha;
    private final String prato;

    public PedidoPratoComando(Cozinha cozinha, String prato) {
        this.cozinha = cozinha;
        this.prato = prato;
    }

    @Override
    public void executar() {
        cozinha.preparar(prato);
    }
}
