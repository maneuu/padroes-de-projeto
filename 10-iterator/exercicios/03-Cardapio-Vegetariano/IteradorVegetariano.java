import java.util.List;
import java.util.NoSuchElementException;

public class IteradorVegetariano implements Iterador<Prato> {
    private final List<Prato> pratos;
    private int indice;
    private Prato proximo;

    public IteradorVegetariano(List<Prato> pratos) {
        this.pratos = pratos;
        this.indice = 0;
        avancarParaProximoVegetariano();
    }

    @Override
    public boolean temProximo() {
        return proximo != null;
    }

    @Override
    public Prato proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Nao ha mais pratos vegetarianos");
        }

        Prato atual = proximo;
        avancarParaProximoVegetariano();
        return atual;
    }

    private void avancarParaProximoVegetariano() {
        proximo = null;
        while (indice < pratos.size()) {
            Prato candidato = pratos.get(indice++);
            if (candidato.isVegetariano()) {
                proximo = candidato;
                return;
            }
        }
    }
}
