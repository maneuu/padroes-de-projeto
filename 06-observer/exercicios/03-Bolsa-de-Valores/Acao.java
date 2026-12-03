import java.util.ArrayList;
import java.util.List;

public class Acao {
    private final String codigo;
    private final List<Observador> investidores = new ArrayList<>();
    private double valor;

    public Acao(String codigo, double valorInicial) {
        this.codigo = codigo;
        this.valor = valorInicial;
    }

    public void registrar(Observador observador) {
        investidores.add(observador);
    }

    public void remover(Observador observador) {
        investidores.remove(observador);
    }

    public void alterarValor(double novoValor) {
        valor = novoValor;

        for (Observador investidor : investidores) {
            investidor.atualizar(codigo, valor);
        }
    }
}
