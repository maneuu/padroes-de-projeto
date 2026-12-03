public class VideoAdapter implements ReprodutorMultimidia {
    private final PlayerLegadoVideo player;

    public VideoAdapter(PlayerLegadoVideo player) {
        this.player = player;
    }

    @Override
    public void reproduzir(String arquivo) {
        player.reproduzirVideo(arquivo);
    }
}
