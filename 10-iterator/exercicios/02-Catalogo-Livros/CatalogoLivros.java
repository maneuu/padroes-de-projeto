import java.util.ArrayList;
import java.util.List;

public class CatalogoLivros {
    private final List<Livro> livros = new ArrayList<>();

    public void adicionar(Livro livro) {
        livros.add(livro);
    }

    public Iterador<Livro> criarIteradorReverso() {
        return new IteradorReversoLivros(livros);
    }
}
