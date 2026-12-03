public class Main {
    public static void main(String[] args) {
        Acao acao = new Acao("PETR4", 38.50);
        Investidor maria = new Investidor("Maria");
        Investidor joao = new Investidor("Joao");

        acao.registrar(maria);
        acao.registrar(joao);
        acao.alterarValor(40.20);

        acao.remover(maria);
        acao.alterarValor(39.75);
    }
}
