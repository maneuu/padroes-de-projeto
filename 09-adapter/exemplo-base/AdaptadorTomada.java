public class AdaptadorTomada implements TomadaBrasileira {
    private final CarregadorEuropeu carregador;

    public AdaptadorTomada(CarregadorEuropeu carregador) {
        this.carregador = carregador;
    }

    @Override
    public void conectar() {
        System.out.println("Adaptando tomada brasileira para europeia");
        carregador.conectarPinoRedondo();
    }
}
