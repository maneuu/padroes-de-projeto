public class Main {
    public static void main(String[] args) {
        Assunto assunto = new Assunto();
        Observador observadorA = new ObservadorConcretoA();
        Observador observadorB = new ObservadorConcretoB();

        assunto.registrar(observadorA);
        assunto.registrar(observadorB);
        assunto.notificar("Nova atualizacao");

        assunto.remover(observadorA);
        assunto.notificar("Atualizacao seguinte");
    }
}
