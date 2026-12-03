public class EditorTexto {
    private final StringBuilder conteudo = new StringBuilder();

    public void inserir(String texto) {
        conteudo.append(texto);
    }

    public void removerDoFinal(int quantidade) {
        conteudo.setLength(conteudo.length() - quantidade);
    }

    public String getConteudo() {
        return conteudo.toString();
    }
}
