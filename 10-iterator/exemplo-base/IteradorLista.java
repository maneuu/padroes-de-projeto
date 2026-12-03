import java.util.List;
import java.util.NoSuchElementException;

public class IteradorLista<T> implements Iterador<T> {
    private final List<T> elementos;
    private int posicao;

    public IteradorLista(List<T> elementos) {
        this.elementos = elementos;
    }

    @Override
    public boolean temProximo() {
        return posicao < elementos.size();
    }

    @Override
    public T proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Nao ha mais elementos");
        }
        return elementos.get(posicao++);
    }
}
