public class Main {
    public static void main(String[] args) {
        ReprodutorMultimidia reprodutor =
                new VideoAdapter(new PlayerLegadoVideo());
        reprodutor.reproduzir("aula.mp4");
    }
}
