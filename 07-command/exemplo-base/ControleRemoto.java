public class ControleRemoto {
    private Comando comando;

    public void configurarComando(Comando comando) {
        this.comando = comando;
    }

    public void pressionarBotao() {
        if (comando == null) {
            throw new IllegalStateException("Nenhum comando foi configurado");
        }
        comando.executar();
    }
}
