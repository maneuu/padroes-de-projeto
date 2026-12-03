public class Main {
    public static void main(String[] args) {
        Luz luz = new Luz();
        Comando comandoLigar = new LigarLuzComando(luz);
        ControleRemoto controle = new ControleRemoto();

        controle.configurarComando(comandoLigar);
        controle.pressionarBotao();
    }
}
