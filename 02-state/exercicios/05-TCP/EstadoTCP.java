public interface EstadoTCP {
    void ouvir(ConexaoTCP conexao);

    void conectar(ConexaoTCP conexao);

    void fechar(ConexaoTCP conexao);

    void exibirStatus();
}
