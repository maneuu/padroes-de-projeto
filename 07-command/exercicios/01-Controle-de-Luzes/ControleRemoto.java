public class ControleRemoto {
    private Comando ultimoComando;

    public void pressionar(Comando comando) {
        comando.executar();
        ultimoComando = comando;
    }

    public void desfazer() {
        if (ultimoComando == null) {
            throw new IllegalStateException("Nenhum comando para desfazer");
        }
        ultimoComando.desfazer();
        ultimoComando = null;
    }
}
