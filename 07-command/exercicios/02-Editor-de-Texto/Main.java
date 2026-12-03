public class Main {
    public static void main(String[] args) {
        EditorTexto editor = new EditorTexto();
        Historico historico = new Historico();

        historico.executar(new InserirTextoComando(editor, "Ola "));
        historico.executar(new InserirTextoComando(editor, "mundo!"));
        System.out.println("Texto: " + editor.getConteudo());

        historico.desfazer();
        System.out.println("Apos desfazer: " + editor.getConteudo());
    }
}
