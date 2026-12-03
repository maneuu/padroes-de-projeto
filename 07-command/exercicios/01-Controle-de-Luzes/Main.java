public class Main {
    public static void main(String[] args) {
        Luz sala = new Luz("sala");
        ControleRemoto controle = new ControleRemoto();
        Comando ligar = new LigarLuzComando(sala);

        controle.pressionar(ligar);
        controle.desfazer();
    }
}
