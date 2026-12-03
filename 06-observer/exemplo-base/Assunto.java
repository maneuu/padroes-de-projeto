import java.util.ArrayList;
import java.util.List;

public class Assunto {
    private final List<Observador> observadores = new ArrayList<>();

    public void registrar(Observador observador) {
        observadores.add(observador);
    }

    public void remover(Observador observador) {
        observadores.remove(observador);
    }

    public void notificar(String mensagem) {
        for (Observador observador : observadores) {
            observador.atualizar(mensagem);
        }
    }
}
