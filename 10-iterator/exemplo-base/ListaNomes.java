import java.util.ArrayList;
import java.util.List;

public class ListaNomes implements Colecao<String> {
    private final List<String> nomes = new ArrayList<>();

    public void adicionar(String nome) {
        nomes.add(nome);
    }

    @Override
    public Iterador<String> criarIterador() {
        return new IteradorLista<>(nomes);
    }
}
