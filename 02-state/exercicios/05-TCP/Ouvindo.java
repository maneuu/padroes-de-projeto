public class Ouvindo implements EstadoTCP {
    @Override
    public void ouvir(ConexaoTCP conexao) {
        System.out.println("A conexao ja esta ouvindo.");
    }

    @Override
    public void conectar(ConexaoTCP conexao) {
        System.out.println("Conexao TCP aceita.");
        conexao.definirEstado(new Estabelecida());
    }

    @Override
    public void fechar(ConexaoTCP conexao) {
        System.out.println("Servidor TCP encerrou a escuta.");
        conexao.definirEstado(new Fechada());
    }

    @Override
    public void exibirStatus() {
        System.out.println("Estado atual: Ouvindo");
    }
}
