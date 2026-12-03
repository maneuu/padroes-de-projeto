import java.util.ArrayList;
import java.util.List;

public class EstacaoMeteorologica {
    private final List<Observador> observadores = new ArrayList<>();
    private float temperatura;
    private float umidade;

    public void registrar(Observador observador) {
        observadores.add(observador);
    }

    public void remover(Observador observador) {
        observadores.remove(observador);
    }

    public void alterarMedidas(float temperatura, float umidade) {
        this.temperatura = temperatura;
        this.umidade = umidade;

        for (Observador observador : observadores) {
            observador.atualizar(temperatura, umidade);
        }
    }

    public float getTemperatura() {
        return temperatura;
    }

    public float getUmidade() {
        return umidade;
    }
}
