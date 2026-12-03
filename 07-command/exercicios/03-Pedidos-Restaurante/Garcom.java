import java.util.ArrayList;
import java.util.List;

public class Garcom {
    private final List<Comando> pedidos = new ArrayList<>();

    public void adicionarPedido(Comando pedido) {
        pedidos.add(pedido);
    }

    public void enviarPedidosParaCozinha() {
        for (Comando pedido : pedidos) {
            pedido.executar();
        }
        pedidos.clear();
    }
}
