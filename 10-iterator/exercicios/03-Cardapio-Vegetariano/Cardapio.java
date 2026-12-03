import java.util.ArrayList;
import java.util.List;

public class Cardapio {
    private final List<Prato> pratos = new ArrayList<>();

    public void adicionar(Prato prato) {
        pratos.add(prato);
    }

    public Iterador<Prato> criarIteradorVegetariano() {
        return new IteradorVegetariano(pratos);
    }
}
