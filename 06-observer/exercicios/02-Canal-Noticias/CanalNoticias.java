import java.util.ArrayList;
import java.util.List;

public class CanalNoticias {
    private final List<Observador> observadores = new ArrayList<>();

    public void inscrever(Observador observador) {
        observadores.add(observador);
    }

    public void cancelar(Observador observador) {
        observadores.remove(observador);
    }

    public void publicar(String tema, String noticia) {
        for (Observador observador : observadores) {
            observador.receberNoticia(tema, noticia);
        }
    }
}
