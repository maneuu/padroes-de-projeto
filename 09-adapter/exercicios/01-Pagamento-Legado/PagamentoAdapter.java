public class PagamentoAdapter implements ProcessadorPagamento {
    private final SistemaPagamentoLegado sistemaLegado;

    public PagamentoAdapter(SistemaPagamentoLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public void pagar(double valorEmReais) {
        long valorEmCentavos = Math.round(valorEmReais * 100);
        sistemaLegado.processarPagamentoEmCentavos(valorEmCentavos);
    }
}
