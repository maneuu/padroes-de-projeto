import java.util.List;
import java.util.NoSuchElementException;

public class IteradorPlaylist implements Iterador<Musica> {
    private final List<Musica> musicas;
    private int indice;

    public IteradorPlaylist(List<Musica> musicas) {
        this.musicas = musicas;
    }

    @Override
    public boolean temProximo() {
        return indice < musicas.size();
    }

    @Override
    public Musica proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Fim da playlist");
        }
        return musicas.get(indice++);
    }
}
