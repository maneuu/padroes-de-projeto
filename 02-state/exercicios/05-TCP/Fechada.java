public class Fechada implements EstadoTCP {
    @Override
    public void ouvir(ConexaoTCP conexao) {
        System.out.println("Servidor TCP iniciou a escuta.");
        conexao.definirEstado(new Ouvindo());
    }

    @Override
    public void conectar(ConexaoTCP conexao) {
        System.out.println("Cliente TCP iniciou a conexao.");
        conexao.definirEstado(new Estabelecida());
    }

    @Override
    public void fechar(ConexaoTCP conexao) {
        System.out.println("A conexao ja esta fechada.");
    }

    @Override
    public void exibirStatus() {
        System.out.println("Estado atual: Fechada");
    }
}
