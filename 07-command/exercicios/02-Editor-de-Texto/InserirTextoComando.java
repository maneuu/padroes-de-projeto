public class InserirTextoComando implements Comando {
    private final EditorTexto editor;
    private final String texto;

    public InserirTextoComando(EditorTexto editor, String texto) {
        this.editor = editor;
        this.texto = texto;
    }

    @Override
    public void executar() {
        editor.inserir(texto);
    }

    @Override
    public void desfazer() {
        editor.removerDoFinal(texto.length());
    }
}
