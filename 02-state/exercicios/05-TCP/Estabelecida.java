public class Estabelecida implements EstadoTCP {
    @Override
    public void ouvir(ConexaoTCP conexao) {
        System.out.println("A conexao ja esta estabelecida.");
    }

    @Override
    public void conectar(ConexaoTCP conexao) {
        System.out.println("A conexao ja esta estabelecida.");
    }

    @Override
    public void fechar(ConexaoTCP conexao) {
        System.out.println("Conexao TCP encerrada.");
        conexao.definirEstado(new Fechada());
    }

    @Override
    public void exibirStatus() {
        System.out.println("Estado atual: Estabelecida");
    }
}
