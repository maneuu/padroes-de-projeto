public class Main {
    public static void main(String[] args) {
        CatalogoLivros catalogo = new CatalogoLivros();
        catalogo.adicionar(new Livro("Aventura"));
        catalogo.adicionar(new Livro("Historia"));
        catalogo.adicionar(new Livro("Ciencia"));

        Iterador<Livro> iterador = catalogo.criarIteradorReverso();
        while (iterador.temProximo()) {
            System.out.println(iterador.proximo().getTitulo());
        }
    }
}
