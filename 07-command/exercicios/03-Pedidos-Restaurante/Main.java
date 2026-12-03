public class Main {
    public static void main(String[] args) {
        Cozinha cozinha = new Cozinha();
        Garcom garcom = new Garcom();

        garcom.adicionarPedido(new PedidoPratoComando(cozinha, "Pizza"));
        garcom.adicionarPedido(new PedidoPratoComando(cozinha, "Hamburguer"));
        garcom.enviarPedidosParaCozinha();
    }
}
