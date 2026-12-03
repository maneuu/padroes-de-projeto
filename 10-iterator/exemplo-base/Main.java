public class Main {
    public static void main(String[] args) {
        ListaNomes nomes = new ListaNomes();
        nomes.adicionar("Ana");
        nomes.adicionar("Bruno");
        nomes.adicionar("Carla");

        Iterador<String> iterador = nomes.criarIterador();
        while (iterador.temProximo()) {
            System.out.println(iterador.proximo());
        }
    }
}
