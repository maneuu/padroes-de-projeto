import java.util.List;
import java.util.NoSuchElementException;

public class IteradorReversoLivros implements Iterador<Livro> {
    private final List<Livro> livros;
    private int indice;

    public IteradorReversoLivros(List<Livro> livros) {
        this.livros = livros;
        this.indice = livros.size() - 1;
    }

    @Override
    public boolean temProximo() {
        return indice >= 0;
    }

    @Override
    public Livro proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Fim do catalogo");
        }
        return livros.get(indice--);
    }
}
