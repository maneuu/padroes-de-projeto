import java.util.ArrayDeque;
import java.util.Deque;

public class Historico {
    private final Deque<Comando> comandos = new ArrayDeque<>();

    public void executar(Comando comando) {
        comando.executar();
        comandos.push(comando);
    }

    public void desfazer() {
        if (comandos.isEmpty()) {
            throw new IllegalStateException("Nao ha comandos para desfazer");
        }
        comandos.pop().desfazer();
    }
}
