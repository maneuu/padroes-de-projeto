public class SistemaLogistica implements ObservadorPedido {
    @Override
    public void pedidoAtualizado(String codigo, String status) {
        System.out.println("Logistica registrou " + codigo + " -> " + status);
    }
}
