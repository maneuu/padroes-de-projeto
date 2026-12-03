public class Main {
    public static void main(String[] args) {
        ProcessadorPagamento pagamento =
                new PagamentoAdapter(new SistemaPagamentoLegado());
        pagamento.pagar(42.50);
    }
}
