public class ObservadorConcretoA implements Observador {
    @Override
    public void atualizar(String mensagem) {
        System.out.println("Observador A recebeu: " + mensagem);
    }
}
