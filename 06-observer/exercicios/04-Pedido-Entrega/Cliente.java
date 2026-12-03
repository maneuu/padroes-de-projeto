public class Cliente implements ObservadorPedido {
    private final String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    @Override
    public void pedidoAtualizado(String codigo, String status) {
        System.out.println(nome + ": pedido " + codigo + " agora esta " + status);
    }
}
