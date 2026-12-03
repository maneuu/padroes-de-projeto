import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private final List<Musica> musicas = new ArrayList<>();

    public void adicionar(Musica musica) {
        musicas.add(musica);
    }

    public Iterador<Musica> criarIterador() {
        return new IteradorPlaylist(musicas);
    }
}
