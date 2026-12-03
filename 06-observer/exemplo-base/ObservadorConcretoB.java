public class ObservadorConcretoB implements Observador {
    @Override
    public void atualizar(String mensagem) {
        System.out.println("Observador B recebeu: " + mensagem);
    }
}
