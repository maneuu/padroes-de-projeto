public class Main {
    public static void main(String[] args) {
        ConexaoTCP conexao = new ConexaoTCP();

        conexao.ouvir();
        conexao.conectar();
        conexao.fechar();
    }
}
