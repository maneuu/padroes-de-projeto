public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("PED-100");
        Cliente cliente = new Cliente("Lucas");
        SistemaLogistica logistica = new SistemaLogistica();

        pedido.registrar(cliente);
        pedido.registrar(logistica);

        pedido.alterarStatus("Preparando");
        pedido.alterarStatus("Em transporte");

        pedido.remover(logistica);
        pedido.alterarStatus("Entregue");
    }
}
