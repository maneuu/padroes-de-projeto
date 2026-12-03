public class Main {
    public static void main(String[] args) {
        EstacaoMeteorologica estacao = new EstacaoMeteorologica();
        Painel painel = new Painel();
        Aplicativo aplicativo = new Aplicativo();

        estacao.registrar(painel);
        estacao.registrar(aplicativo);
        estacao.alterarMedidas(27.5f, 68.0f);

        estacao.remover(aplicativo);
        estacao.alterarMedidas(25.0f, 72.0f);
    }
}
