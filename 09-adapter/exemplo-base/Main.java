public class Main {
    public static void main(String[] args) {
        TomadaBrasileira tomada = new AdaptadorTomada(new CarregadorEuropeu());
        tomada.conectar();
    }
}
