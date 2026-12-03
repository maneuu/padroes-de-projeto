public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.adicionar(new Musica("Primeira musica"));
        playlist.adicionar(new Musica("Segunda musica"));
        playlist.adicionar(new Musica("Terceira musica"));

        Iterador<Musica> iterador = playlist.criarIterador();
        while (iterador.temProximo()) {
            System.out.println("Tocando: " + iterador.proximo().getTitulo());
        }
    }
}
