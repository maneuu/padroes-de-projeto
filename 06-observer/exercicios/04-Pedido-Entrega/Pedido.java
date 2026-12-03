import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final String codigo;
    private final List<ObservadorPedido> observadores = new ArrayList<>();
    private String status;

    public Pedido(String codigo) {
        this.codigo = codigo;
        this.status = "Recebido";
    }

    public void registrar(ObservadorPedido observador) {
        observadores.add(observador);
    }

    public void remover(ObservadorPedido observador) {
        observadores.remove(observador);
    }

    public void alterarStatus(String novoStatus) {
        status = novoStatus;

        for (ObservadorPedido observador : observadores) {
            observador.pedidoAtualizado(codigo, status);
        }
    }
}
